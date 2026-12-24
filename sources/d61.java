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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d61 {
    public final e a;
    public final FrameLayout b;
    public final h8c c;

    public d61(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().x()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            jn8 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
        }
    }

    public static w51 A(e eVar, boolean z, h8c h8cVar) {
        return z(eVar, z ? 3 : 4, 0, h8cVar);
    }

    public static w51 B(e eVar, boolean z, u27 u27Var, hp1 hp1Var, h8c h8cVar) {
        String str;
        int i;
        int i2;
        d51 d51Var = new d51(eVar.getParentActivity(), h8cVar);
        d51Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = d51Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748180;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748097;
        }
        textView.setText(xo6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            u51 u51Var = new u51(h8cVar, eVar.getParentActivity(), true);
            u51Var.b = u27Var;
            u51Var.c = hp1Var;
            d51Var.setButton(u51Var);
            i2 = 5000;
        }
        return w51.g(eVar, d51Var, i2);
    }

    public static w51 C(String str, e eVar) {
        d51 d51Var = new d51(eVar.getParentActivity(), eVar.getResourceProvider());
        d51Var.h(R.raw.ic_admin, "Shield");
        dg9.r("UserSetAsAdminHint", null, 2131743126, new Object[]{str}, d51Var.b);
        return w51.g(eVar, d51Var, 1500);
    }

    public static w51 D(e eVar, TLRPC.User user, String str) {
        d51 d51Var = new d51(eVar.getParentActivity(), eVar.getResourceProvider());
        d51Var.h(R.raw.ic_ban, "Hand");
        dg9.r("UserRemovedFromChatHint", null, 2131743177, new Object[]{user.deleted ? xo6.a0("HiddenName", null, 2131748967, new Object[0]) : user.first_name, str}, d51Var.b);
        return w51.g(eVar, d51Var, 1500);
    }

    public static w51 F(FrameLayout frameLayout, boolean z) {
        return new d61(frameLayout, null).m(z ? c61.h : c61.e, 1, -115203550, -1, null);
    }

    public static w51 S(int i, h8c h8cVar, e eVar) {
        String M0;
        d51 d51Var = new d51(eVar.getParentActivity(), h8cVar);
        boolean z = true;
        if (i == 0) {
            M0 = xo6.M0(2131744798, null);
        } else {
            if (i != 1) {
                qf8.d();
                return null;
            }
            M0 = xo6.M0(2131744800, null);
            z = false;
        }
        if (z) {
            d51Var.h(R.raw.sound_on, new String[0]);
        } else {
            d51Var.h(R.raw.sound_off, new String[0]);
        }
        d51Var.b.setText(M0);
        return w51.g(eVar, d51Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? xo6.M0(2131749616, null) : ("COLLECTIBLE_INVALID".equals(str) || "COLLECTIBLE_NOT_FOUND".equals(str)) ? xo6.M0(2131750437, null) : xo6.a0(null, null, 2131743324, str);
    }

    public static d61 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new d61(p41.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        return dialog instanceof i01 ? new d61(((i01) dialog).c, T.getResourceProvider()) : dialog instanceof o00 ? new d61(((o00) dialog).b, T.getResourceProvider()) : b0(T);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static d61 a0(FrameLayout frameLayout, h8c h8cVar) {
        return new d61(frameLayout, h8cVar);
    }

    public static d61 b0(e eVar) {
        return eVar == null ? Y() : new d61(eVar);
    }

    public static void c0(String str) {
        if (LaunchActivity.L1) {
            Y().t(W(str), null).j();
        }
    }

    public static w51 d(e eVar, boolean z) {
        String M0;
        d51 d51Var = new d51(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            d51Var.h(R.raw.ic_ban, "Hand");
            M0 = xo6.M0(2131743207, null);
        } else {
            d51Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = xo6.M0(2131743121, null);
        }
        d51Var.b.setText(cn.W2(M0));
        return w51.g(eVar, d51Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, h8c h8cVar) {
        if (LaunchActivity.L1) {
            if (frameLayout == null) {
                c0(str);
                return;
            }
            w51 t = new d61(frameLayout, h8cVar).t(W(str), null);
            t.s = false;
            t.j();
        }
    }

    public static void e0(TLRPC.TL_error tL_error) {
        if (LaunchActivity.L1) {
            if (tL_error == null || tL_error.code != 406) {
                Y().t(W(tL_error.text), null).j();
            }
        }
    }

    public static w51 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static w51 l(String str, e eVar, boolean z) {
        String M0;
        d51 d51Var = new d51(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = xo6.a0(null, null, z ? 2131751335 : 2131751333, str);
        } else {
            M0 = xo6.M0(z ? 2131751336 : 2131751334, null);
        }
        d51Var.b.setText(cn.W2(M0));
        d51Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return w51.g(eVar, d51Var, 5000);
    }

    public static w51 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, ij2 ij2Var) {
        d51 d51Var;
        int i6;
        SpannableStringBuilder W2;
        w51 g;
        if (!hwc.h(hwc.w0).p() || eVar == null || i > 1 || j != hwc.h(hwc.w0).n || z) {
            d51Var = new d51(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            d51Var = new h51(i2, eVar);
        }
        d51 d51Var2 = d51Var;
        byte b = 0;
        boolean z2 = ij2Var != null;
        h31 h31Var = ij2Var != null ? new h31(new boolean[]{false}, ij2Var, (byte) 3) : null;
        if (i > 1) {
            i6 = 2;
            W2 = i2 <= 1 ? cn.W2(xo6.G(i, "FwdMessageToManyChats", new Object[0])) : cn.W2(xo6.G(i, "FwdMessagesToManyChats", new Object[0]));
            d51Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == hwc.h(hwc.w0).n) {
            byte b2 = 15;
            if (i2 <= 1) {
                W2 = cn.R2(xo6.M0(2131750379, null), -1, 2, z ? new wd((byte) 16) : new wd(b2), null);
            } else {
                W2 = cn.R2(xo6.M0(2131750372, null), -1, 2, new wd(b2), null);
            }
            d51Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            ij2 ij2Var2 = new ij2((Object) h31Var, (Object) eVar, j, (byte) 12);
            boolean y = km3.y(j);
            int i7 = hwc.w0;
            if (y) {
                TLRPC.Chat N0 = pq7.v1(i7).N0(Long.valueOf(-j));
                W2 = i2 <= 1 ? eVar != null ? cn.R2(xo6.a0(null, null, 2131750383, N0.title), -1, 2, ij2Var2, null) : cn.W2(xo6.a0(null, null, 2131750383, N0.title)) : eVar != null ? cn.R2(xo6.a0(null, null, 2131750376, N0.title), -1, 2, ij2Var2, null) : cn.W2(xo6.a0(null, null, 2131750376, N0.title));
            } else {
                TLRPC.User a2 = pq7.v1(i7).a2(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750377 : 2131750378;
                    W2 = eVar != null ? cn.R2(xo6.a0(null, null, i8, uwc.k(a2, true)), -1, 2, ij2Var2, null) : cn.W2(xo6.a0(null, null, i8, uwc.k(a2, true)));
                } else {
                    int i9 = z2 ? 2131750370 : 2131750371;
                    W2 = eVar != null ? cn.R2(xo6.a0(null, null, i9, uwc.k(a2, true)), -1, 2, ij2Var2, null) : cn.W2(xo6.a0(null, null, i9, uwc.k(a2, true)));
                }
            }
            d51Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        d51Var2.b.setText(W2);
        if (z2) {
            u51 u51Var = new u51(eVar != null ? eVar.getResourceProvider() : null, d51Var2.getContext(), true, true);
            u51Var.b = null;
            u51Var.c = h31Var;
            d51Var2.setButton(u51Var);
        }
        d51Var2.postDelayed(new x51(d51Var2, b), 300L);
        if (frameLayout != null) {
            g = w51.f(frameLayout, d51Var2, i5);
        } else {
            if (eVar == null) {
                qf8.d();
                return null;
            }
            g = w51.g(eVar, d51Var2, i5);
        }
        if (d51Var2 instanceof h51) {
            d51Var2.b.setSingleLine(false);
            d51Var2.b.setMaxLines(i6);
            ((h51) d51Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w51 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder W2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        d51 d51Var = new d51(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            W2 = cn.W2(xo6.a0("InvLinkToChats", null, 2131748826, xo6.G(i, "Chats", new Object[0])));
            d51Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == hwc.h(hwc.w0).n) {
                spannableStringBuilder = cn.W2(xo6.M0(2131748824, null));
                d51Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                d51Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    d51Var.postDelayed(new x51(d51Var, b), i4);
                }
                return w51.f(frameLayout, d51Var, 1500);
            }
            boolean y = km3.y(j);
            int i5 = hwc.w0;
            W2 = y ? cn.W2(xo6.a0("InvLinkToGroup", null, 2131748825, pq7.v1(i5).N0(Long.valueOf(-j)).title)) : cn.W2(xo6.a0("InvLinkToUser", null, 2131748823, uwc.k(pq7.v1(i5).a2(Long.valueOf(j)), true)));
            d51Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = W2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        d51Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return w51.f(frameLayout, d51Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w51 z(e eVar, int i, int i2, h8c h8cVar) {
        String a0;
        boolean z;
        d51 d51Var = new d51(eVar.getParentActivity(), h8cVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = xo6.a0("NotificationsMutedForHint", null, 2131747462, xo6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = xo6.a0("NotificationsMutedForHint", null, 2131747462, xo6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = xo6.a0("NotificationsMutedForHint", null, 2131747462, xo6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = xo6.M0(2131747417, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        qf8.d();
                        return null;
                    }
                    a0 = xo6.a0("NotificationsMutedForHint", null, 2131747462, xo6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    d51Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    d51Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    d51Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                d51Var.b.setText(a0);
                return w51.g(eVar, d51Var, 1500);
            }
            a0 = xo6.M0(2131747461, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        d51Var.b.setText(a0);
        return w51.g(eVar, d51Var, 1500);
    }

    public final w51 E(h8c h8cVar) {
        d51 d51Var = new d51(X(), h8cVar);
        d51Var.h(R.raw.chats_infotip, new String[0]);
        d51Var.b.setText(xo6.M0(2131745781, null));
        return b(d51Var, 1500);
    }

    public final w51 G(int i, int i2, CharSequence charSequence) {
        d51 d51Var = new d51(X(), this.c);
        d51Var.g(i, 36, 36, new String[0]);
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
        d51Var.b.setSingleLine(false);
        d51Var.b.setMaxLines(i2);
        d51Var.b.setText(charSequence);
        return b(d51Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final w51 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final w51 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        t51 t51Var = new t51(X(), this.c);
        t51Var.g(i, 36, 36, new String[0]);
        t51Var.b.setText(charSequence);
        t51Var.c.setText(charSequence2);
        return b(t51Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final w51 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        h8c h8cVar = this.c;
        d51 d51Var = new d51(X, h8cVar);
        if (i != 0) {
            d51Var.g(i, 36, 36, new String[0]);
        } else {
            d51Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) d51Var.b.getLayoutParams()).leftMargin = cn.M(16.0f);
        }
        d51Var.b.setTextSize(1, 14.0f);
        d51Var.b.setTextDirection(5);
        d51Var.b.setSingleLine(false);
        d51Var.b.setMaxLines(3);
        d51Var.b.setText(charSequence);
        u51 u51Var = new u51(h8cVar, X(), true, z);
        u51Var.e(str);
        u51Var.b = runnable;
        d51Var.setButton(u51Var);
        return b(d51Var, i2);
    }

    public final w51 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final w51 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        h8c h8cVar = this.c;
        t51 t51Var = new t51(X, h8cVar);
        t51Var.g(i, 36, 36, new String[0]);
        t51Var.b.setText(str);
        t51Var.c.setText(charSequence);
        u51 u51Var = new u51(h8cVar, X(), true);
        u51Var.e(str2);
        u51Var.b = runnable;
        t51Var.setButton(u51Var);
        return b(t51Var, 5000);
    }

    public final w51 M(Drawable drawable, CharSequence charSequence) {
        d51 d51Var = new d51(X(), this.c);
        yj9 yj9Var = d51Var.a;
        yj9Var.setImageDrawable(drawable);
        if (drawable instanceof xk8) {
            ((xk8) drawable).e(yj9Var);
        }
        d51Var.b.setText(charSequence);
        d51Var.b.setSingleLine(false);
        d51Var.b.setMaxLines(2);
        return b(d51Var, 2750);
    }

    public final w51 N(String str, String str2) {
        t51 t51Var = new t51(X(), this.c);
        t51Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) t51Var.d.getLayoutParams()).setMarginStart(cn.M(10.0f));
        t51Var.b.setText(str);
        t51Var.c.setText(str2);
        return b(t51Var, 5000);
    }

    public final w51 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new t41();
        }
        s51 s51Var = new s51(X(), this.c);
        TLRPC.PhotoSize y = ok4.y(document.thumbs, cn.M(28.0f), true, null, false);
        xz5 c = xz5.c(ok4.y(document.thumbs, cn.M(28.0f), true, y, true), document);
        xz5 c2 = xz5.c(y, document);
        yg0 yg0Var = s51Var.a;
        yg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        yg0Var.getImageReceiver().p0(cn.M(5.0f));
        TextView textView = s51Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(cn.o());
        TextView textView2 = s51Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(s51Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final w51 P(int i, CharSequence charSequence) {
        d51 d51Var = new d51(X(), this.c);
        d51Var.g(i, 36, 36, new String[0]);
        d51Var.b.setText(charSequence);
        d51Var.b.setSingleLine(false);
        d51Var.b.setTextSize(1, 14.0f);
        d51Var.b.setMaxLines(4);
        return b(d51Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final w51 Q(int i, int i2, CharSequence charSequence) {
        d51 d51Var = new d51(X(), this.c);
        d51Var.g(i, i2, i2, new String[0]);
        d51Var.b.setText(charSequence);
        d51Var.b.setSingleLine(false);
        d51Var.b.setMaxLines(2);
        return b(d51Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final w51 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new t41();
        }
        s51 s51Var = new s51(X(), this.c);
        TLRPC.PhotoSize y = ok4.y(document.thumbs, cn.M(28.0f), true, null, false);
        xz5 c = xz5.c(ok4.y(document.thumbs, cn.M(28.0f), true, y, true), document);
        xz5 c2 = xz5.c(y, document);
        yg0 yg0Var = s51Var.a;
        yg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        yg0Var.getImageReceiver().p0(cn.M(5.0f));
        TextView textView = s51Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        s51Var.c.setVisibility(8);
        return b(s51Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final w51 T(String str) {
        d51 d51Var = new d51(X(), null);
        d51Var.h(R.raw.contact_check, new String[0]);
        d51Var.b.setText(str);
        d51Var.b.setSingleLine(false);
        d51Var.b.setMaxLines(2);
        return b(d51Var, 1500);
    }

    public final w51 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        h8c h8cVar = this.c;
        d51 d51Var = new d51(X, h8cVar);
        d51Var.b.setText(str);
        d51Var.b.setSingleLine(false);
        d51Var.b.setMaxLines(2);
        d51Var.setTimer();
        u51 u51Var = new u51(h8cVar, X(), true, z);
        u51Var.e(xo6.M0(2131743331, null));
        u51Var.b = runnable;
        u51Var.c = runnable2;
        d51Var.setButton(u51Var);
        return b(d51Var, 5000);
    }

    public final w51 V(List list, CharSequence charSequence, CharSequence charSequence2, ab7 ab7Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        h8c h8cVar = this.c;
        v51 v51Var = new v51(h8cVar, X, z);
        df0 df0Var = v51Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    df0Var.setCount(i4);
                    df0Var.b(i, hwc.w0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                df0Var.setTranslationX(cn.M(4.0f));
                df0Var.setScaleX(1.2f);
                df0Var.setScaleY(1.2f);
            } else {
                df0Var.setScaleX(1.0f);
                df0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        df0Var.a(false);
        vj6 vj6Var = v51Var.b;
        if (charSequence2 != null) {
            vj6Var.setSingleLine(true);
            vj6Var.setMaxLines(1);
            vj6Var.setText(charSequence);
            vj6 vj6Var2 = v51Var.c;
            vj6Var2.setText(charSequence2);
            vj6Var2.setSingleLine(false);
            vj6Var2.setMaxLines(3);
            LinearLayout linearLayout = v51Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = cn.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += cn.M(f);
                }
                if (xo6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            vj6Var.setSingleLine(false);
            vj6Var.setMaxLines(4);
            vj6Var.setText(charSequence);
            if (vj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = cn.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    vj6Var.setTranslationY(-cn.M(1.0f));
                    M2 += cn.M(f);
                }
                if (xo6.a0) {
                    ((ViewGroup.MarginLayoutParams) vj6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) vj6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (ab7Var != null) {
            u51 u51Var = new u51(h8cVar, X(), true);
            u51Var.e(xo6.M0(2131743331, null));
            u51Var.b = (Runnable) ab7Var.b;
            u51Var.c = (Runnable) ab7Var.c;
            v51Var.setButton(u51Var);
        }
        return b(v51Var, 5000);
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

    public final w51 Z(TLRPC.TL_error tL_error) {
        return !LaunchActivity.L1 ? new t41() : tL_error == null ? t(xo6.a0(null, null, 2131743325, new Object[0]), null) : t(W(tL_error.text), null);
    }

    public final w51 b(a51 a51Var, int i) {
        e eVar = this.a;
        return eVar != null ? w51.g(eVar, a51Var, i) : w51.f(this.b, a51Var, i);
    }

    public final w51 c(CharSequence charSequence) {
        if (X() == null) {
            return new t41();
        }
        d51 d51Var = new d51(X(), this.c);
        d51Var.h(R.raw.ic_admin, "Shield");
        d51Var.b.setSingleLine(false);
        d51Var.b.setMaxLines(3);
        d51Var.b.setText(charSequence);
        return b(d51Var, 2750);
    }

    public final w51 e(boolean z) {
        String M0;
        d51 d51Var = new d51(X(), this.c);
        if (z) {
            d51Var.h(R.raw.ic_ban, "Hand");
            M0 = xo6.M0(2131743207, null);
        } else {
            d51Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = xo6.M0(2131743121, null);
        }
        d51Var.b.setText(cn.W2(M0));
        return b(d51Var, 1500);
    }

    public final w51 f(int i, Runnable runnable) {
        d51 d51Var = new d51(X(), null);
        d51Var.h(R.raw.caption_limit, new String[0]);
        String G = xo6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(cn.W2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new rm(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        d51Var.b.setText(valueOf);
        d51Var.b.setSingleLine(false);
        d51Var.b.setMaxLines(3);
        return b(d51Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (LaunchActivity.L1) {
            if (TextUtils.isEmpty(str)) {
                w51 t = t(xo6.a0(null, null, 2131743325, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                w51 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final w51 g(String str, ArrayList arrayList) {
        df0 df0Var;
        v51 v51Var = new v51(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            df0Var = v51Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                df0Var.setCount(i3);
                df0Var.b(i2, hwc.w0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            df0Var.setTranslationX(cn.M(4.0f));
            df0Var.setScaleX(1.2f);
            df0Var.setScaleY(1.2f);
        } else {
            df0Var.setScaleX(1.0f);
            df0Var.setScaleY(1.0f);
        }
        df0Var.a(false);
        vj6 vj6Var = v51Var.b;
        vj6Var.setSingleLine(false);
        vj6Var.setMaxLines(2);
        vj6Var.setText(str);
        if (vj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = cn.M(74 - ((3 - i2) * 12));
            if (xo6.a0) {
                ((ViewGroup.MarginLayoutParams) vj6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) vj6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (xo6.a0) {
            df0Var.setTranslationX(cn.M(32 - ((i2 - 1) * 12)));
        }
        return b(v51Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.L1) {
            if (tL_error == null) {
                w51 t = t(xo6.a0(null, null, 2131743325, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                w51 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final w51 h(TLRPC.Document document, final int i, final kyc kycVar) {
        go6 go6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        CharSequence W2;
        final TLRPC.InputStickerSet m1 = fi7.m1(document);
        if (m1 == null) {
            return null;
        }
        final byte b = 1;
        TLRPC.TL_messages_stickerSet o0 = x57.e0(hwc.w0).o0(m1, true);
        final byte b2 = 0;
        if (o0 != null && (stickerSet = o0.set) != null) {
            if (i == 1) {
                W2 = cn.W2(xo6.a0("TopicContainsEmojiPackSingle", null, 2131743470, stickerSet.title));
            } else {
                String str = stickerSet.title;
                W2 = i == 2 ? cn.W2(xo6.a0("StoryContainsEmojiPackSingle", null, 2131744146, str)) : cn.W2(xo6.a0("MessageContainsEmojiPackSingle", null, 2131748232, str));
            }
            return r(document, W2, xo6.M0(2131743006, null), new Runnable() { // from class: y51
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    TLRPC.InputStickerSet inputStickerSet2 = m1;
                    kyc kycVar2 = kycVar;
                    switch (b3) {
                        case 0:
                            kycVar2.a(inputStickerSet2);
                            break;
                        default:
                            kycVar2.a(inputStickerSet2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(cn.W2(xo6.a0("TopicContainsEmojiPackSingle", null, 2131743470, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(cn.W2(xo6.a0("StoryContainsEmojiPackSingle", null, 2131744146, "<{LOADING}>"))) : new SpannableStringBuilder(cn.W2(xo6.a0("MessageContainsEmojiPackSingle", null, 2131748232, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        h8c h8cVar = this.c;
        if (indexOf >= 0) {
            go6Var = new go6(null, cn.M(100.0f), cn.M(2.0f), h8cVar);
            spannableStringBuilder.setSpan(go6Var, indexOf, indexOf + 11, 33);
            int i2 = l8c.qj;
            go6Var.a(or2.p(l8c.u0(i2, h8cVar), 32), or2.p(l8c.u0(i2, h8cVar), 72));
        } else {
            go6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = xo6.M0(2131743006, null);
        Runnable runnable = new Runnable() { // from class: y51
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TLRPC.InputStickerSet inputStickerSet2 = m1;
                kyc kycVar2 = kycVar;
                switch (b3) {
                    case 0:
                        kycVar2.a(inputStickerSet2);
                        break;
                    default:
                        kycVar2.a(inputStickerSet2);
                        break;
                }
            }
        };
        Context X = X();
        b51 b51Var = new b51(X, h8cVar);
        vj6 vj6Var = new vj6(X, null);
        b51Var.d = vj6Var;
        vj6Var.setDisablePaddingsOffset(true);
        vj6Var.setSingleLine();
        vj6Var.setTypeface(Typeface.SANS_SERIF);
        vj6Var.setTextSize(1, 15.0f);
        vj6Var.setEllipsize(TextUtils.TruncateAt.END);
        vj6Var.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        b51Var.b.setVisibility(8);
        b51Var.addView(vj6Var, mgf.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = l8c.qj;
        b51Var.setTextColor(b51Var.getThemedColor(i3));
        if (fi7.N4(document)) {
            inputStickerSet = m1;
            n9c.s(b51Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = m1;
        }
        b51Var.i(document, new String[0]);
        b51Var.b.setTextSize(1, 14.0f);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        vj6Var.setText(spannableStringBuilder);
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setSingleLine(false);
        vj6Var.setMaxLines(3);
        u51 u51Var = new u51(h8cVar, X(), true);
        u51Var.e(M0);
        u51Var.b = runnable;
        b51Var.setButton(u51Var);
        final w51 b3 = b(b51Var, 2750);
        if (go6Var != null) {
            a51 a51Var = b3.e;
            if (a51Var instanceof b51) {
                go6Var.b = ((b51) a51Var).d;
            }
        }
        x57.e0(hwc.w0).n0(inputStickerSet, null, false, false, new kyc() { // from class: z51
            @Override // kyc
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                byte b4 = 2;
                if (tL_messages_stickerSet == null || (stickerSet2 = tL_messages_stickerSet.set) == null) {
                    M02 = xo6.M0(2131754428, null);
                } else {
                    String str2 = stickerSet2.title;
                    byte b5 = i;
                    M02 = b5 == 1 ? cn.W2(xo6.a0("TopicContainsEmojiPackSingle", null, 2131743470, str2)) : b5 == 2 ? cn.W2(xo6.a0("StoryContainsEmojiPackSingle", null, 2131744146, str2)) : cn.W2(xo6.a0("MessageContainsEmojiPackSingle", null, 2131748232, str2));
                }
                cn.h3(new h31(b3, M02, b4), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (hwc.h(hwc.w0).p() && (eVar = this.a) != null) {
            h51 h51Var = new h51(i, eVar);
            if (j == hwc.h(hwc.w0).n) {
                byte b = 15;
                SpannableStringBuilder R2 = i <= 1 ? cn.R2(xo6.M0(2131750379, null), -1, 2, new wd(b), null) : cn.R2(xo6.M0(2131750372, null), -1, 2, new wd(b), null);
                h51Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                h51Var.b.setText(R2);
                h51Var.b.setSingleLine(false);
                h51Var.b.setMaxLines(2);
                w51 b2 = b(h51Var, 3500);
                h51Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final w51 i(String str) {
        if (!cn.G3()) {
            return new t41();
        }
        d51 d51Var = new d51(X(), null);
        d51Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        d51Var.b.setText(str);
        return b(d51Var, 1500);
    }

    public final w51 k(boolean z) {
        if (!cn.G3()) {
            return new t41();
        }
        h8c h8cVar = this.c;
        if (!z) {
            d51 d51Var = new d51(X(), h8cVar);
            d51Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            d51Var.b.setText(xo6.M0(2131748557, null));
            return b(d51Var, 1500);
        }
        t51 t51Var = new t51(X(), h8cVar);
        t51Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        t51Var.b.setText(xo6.M0(2131748557, null));
        t51Var.c.setText(xo6.M0(2131748555, null));
        return b(t51Var, 2750);
    }

    public final w51 m(c61 c61Var, int i, int i2, int i3, h8c h8cVar) {
        d51 d51Var = (i2 == 0 || i3 == 0) ? new d51(X(), h8cVar) : new d51(i2, i3, h8cVar, X());
        b61 b61Var = c61Var.d;
        d51Var.h(b61Var.a, b61Var.b);
        TextView textView = d51Var.b;
        boolean z = c61Var.c;
        String str = c61Var.a;
        textView.setText(cn.R2(z ? xo6.G(i, str, new Object[0]) : xo6.M0(c61Var.b, str), -1, 0, new wd((byte) 14), null));
        byte b = c61Var.d.c;
        if (b != 0) {
            d51Var.setIconPaddingBottom(b);
        }
        return b(d51Var, 1500);
    }

    public final w51 n(c61 c61Var, int i, h8c h8cVar) {
        return m(c61Var, i, 0, 0, h8cVar);
    }

    public final w51 o(c61 c61Var, h8c h8cVar) {
        return m(c61Var, 1, 0, 0, h8cVar);
    }

    public final w51 p(long j, String str, String str2) {
        Context X = X();
        h8c h8cVar = this.c;
        r51 r51Var = new r51(X, h8cVar);
        rn rnVar = new rn(1, hwc.w0, j);
        yg0 yg0Var = r51Var.a;
        yg0Var.setAnimatedEmojiDrawable(rnVar);
        yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.A6, h8cVar), PorterDuff.Mode.SRC_IN));
        r51Var.b.setText(str);
        r51Var.c.setText(str2);
        return b(r51Var, 2750);
    }

    public final w51 q(TLRPC.Document document, CharSequence charSequence) {
        d51 d51Var = new d51(X(), this.c);
        if (fi7.N4(document)) {
            n9c.s(d51Var.a, l8c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        d51Var.i(document, new String[0]);
        d51Var.b.setText(charSequence);
        d51Var.b.setTextSize(1, 14.0f);
        d51Var.b.setSingleLine(false);
        d51Var.b.setMaxLines(3);
        return b(d51Var, 2750);
    }

    public final w51 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        h8c h8cVar = this.c;
        d51 d51Var = new d51(X, h8cVar);
        boolean N4 = fi7.N4(document);
        yj9 yj9Var = d51Var.a;
        if (N4) {
            n9c.s(yj9Var, l8c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        d51Var.i(document, new String[0]);
        if (yj9Var.getImageReceiver() != null) {
            yj9Var.getImageReceiver().p0(cn.M(4.0f));
        }
        d51Var.b.setText(charSequence);
        d51Var.b.setTextSize(1, 14.0f);
        d51Var.b.setSingleLine(false);
        d51Var.b.setMaxLines(3);
        u51 u51Var = new u51(h8cVar, X(), true);
        u51Var.e(str);
        u51Var.b = runnable;
        d51Var.setButton(u51Var);
        return b(d51Var, 2750);
    }

    public final w51 s(TLRPC.Document document, String str, CharSequence charSequence) {
        t51 t51Var = new t51(X(), this.c);
        boolean N4 = fi7.N4(document);
        yj9 yj9Var = t51Var.a;
        if (N4) {
            n9c.s(yj9Var, l8c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        yj9Var.setAutoRepeat(true);
        yj9Var.g(36, 36, document);
        t51Var.b.setText(str);
        t51Var.c.setText(charSequence);
        return b(t51Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final w51 t(CharSequence charSequence, h8c h8cVar) {
        d51 d51Var = new d51(X(), h8cVar);
        d51Var.h(R.raw.chats_infotip, new String[0]);
        d51Var.b.setText(charSequence);
        d51Var.b.setSingleLine(false);
        d51Var.b.setMaxLines(2);
        return b(d51Var, 1500);
    }

    public final w51 u(String str, String str2, h8c h8cVar) {
        t51 t51Var = new t51(X(), h8cVar);
        t51Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        t51Var.b.setText(str);
        t51Var.c.setText(str2);
        return b(t51Var, 1500);
    }

    public final w51 w(int i, CharSequence charSequence) {
        Context X = X();
        h8c h8cVar = this.c;
        d51 d51Var = new d51(X, h8cVar);
        d51Var.setBackground(l8c.u0(l8c.oj, h8cVar), 12);
        d51Var.a.setImageResource(i);
        d51Var.b.setText(charSequence);
        d51Var.b.setSingleLine(false);
        d51Var.b.setLines(2);
        d51Var.b.setMaxLines(4);
        TextView textView = d51Var.b;
        textView.setMaxWidth(ws5.a(textView.getText(), d51Var.b.getPaint()));
        d51Var.b.setLineSpacing(cn.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) d51Var.b.getLayoutParams()).rightMargin = cn.M(12.0f);
        d51Var.setWrapWidth();
        return b(d51Var, 5000);
    }

    public final w51 y(int i, TLRPC.Document document, cv cvVar) {
        Context X = X();
        h8c h8cVar = this.c;
        d51 d51Var = new d51(X, h8cVar);
        d51Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        d51Var.removeView(d51Var.b);
        bo boVar = new bo(d51Var.getContext());
        d51Var.b = boVar;
        boVar.setTypeface(Typeface.SANS_SERIF);
        d51Var.b.setTextSize(1, 15.0f);
        d51Var.b.setEllipsize(TextUtils.TruncateAt.END);
        d51Var.b.setPadding(0, 0, 0, cn.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(cn.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new co(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        d51Var.b.setText(new SpannableStringBuilder(i > 1 ? xo6.G(i, "SavedTagMessagesTagged", new Object[0]) : xo6.M0(2131745437, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (cvVar != null) {
            u51 u51Var = new u51(h8cVar, X(), true);
            u51Var.e(xo6.M0(2131743006, null));
            u51Var.b = cvVar;
            d51Var.setButton(u51Var);
        }
        d51Var.setTextColor(l8c.u0(l8c.qj, h8cVar));
        d51Var.addView(d51Var.b, mgf.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(d51Var, 2750);
    }

    public d61(FrameLayout frameLayout, h8c h8cVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = h8cVar;
    }
}
