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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class v41 {
    public final e a;
    public final FrameLayout b;
    public final ule c;

    public v41(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().w()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            tg8 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
        }
    }

    public static o41 A(e eVar, boolean z, ule uleVar) {
        return z(eVar, z ? 3 : 4, 0, uleVar);
    }

    public static o41 B(e eVar, boolean z, ww6 ww6Var, rn1 rn1Var, ule uleVar) {
        String str;
        int i;
        int i2;
        v31 v31Var = new v31(eVar.getParentActivity(), uleVar);
        v31Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = v31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748150;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748067;
        }
        textView.setText(fj6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            m41 m41Var = new m41(uleVar, eVar.getParentActivity(), true);
            m41Var.b = ww6Var;
            m41Var.c = rn1Var;
            v31Var.setButton(m41Var);
            i2 = 5000;
        }
        return o41.g(eVar, v31Var, i2);
    }

    public static o41 C(String str, e eVar) {
        v31 v31Var = new v31(eVar.getParentActivity(), eVar.getResourceProvider());
        v31Var.h(R.raw.ic_admin, "Shield");
        y69.q("UserSetAsAdminHint", null, 2131743095, new Object[]{str}, v31Var.b);
        return o41.g(eVar, v31Var, 1500);
    }

    public static o41 D(e eVar, k2d k2dVar, String str) {
        v31 v31Var = new v31(eVar.getParentActivity(), eVar.getResourceProvider());
        v31Var.h(R.raw.ic_ban, "Hand");
        y69.q("UserRemovedFromChatHint", null, 2131743146, new Object[]{k2dVar.deleted ? fj6.a0("HiddenName", null, 2131748970, new Object[0]) : k2dVar.first_name, str}, v31Var.b);
        return o41.g(eVar, v31Var, 1500);
    }

    public static o41 F(FrameLayout frameLayout, boolean z) {
        return new v41(frameLayout, null).m(z ? u41.h : u41.e, 1, -115203550, -1, null);
    }

    public static o41 S(int i, ule uleVar, e eVar) {
        String M0;
        v31 v31Var = new v31(eVar.getParentActivity(), uleVar);
        boolean z = true;
        if (i == 0) {
            M0 = fj6.M0(2131744768, null);
        } else {
            if (i != 1) {
                s98.d();
                return null;
            }
            M0 = fj6.M0(2131744770, null);
            z = false;
        }
        if (z) {
            v31Var.h(R.raw.sound_on, new String[0]);
        } else {
            v31Var.h(R.raw.sound_off, new String[0]);
        }
        v31Var.b.setText(M0);
        return o41.g(eVar, v31Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? fj6.M0(2131749615, null) : ("COLLECTIBLE_INVALID".equals(str) || "COLLECTIBLE_NOT_FOUND".equals(str)) ? fj6.M0(2131750437, null) : fj6.a0(null, null, 2131743293, str);
    }

    public static v41 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new v41(i31.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        return dialog instanceof dz0 ? new v41(((dz0) dialog).c, T.getResourceProvider()) : dialog instanceof xz ? new v41(((xz) dialog).b, T.getResourceProvider()) : b0(T);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static v41 a0(FrameLayout frameLayout, ule uleVar) {
        return new v41(frameLayout, uleVar);
    }

    public static v41 b0(e eVar) {
        return eVar == null ? Y() : new v41(eVar);
    }

    public static void c0(String str) {
        if (LaunchActivity.K1) {
            Y().t(W(str), null).j();
        }
    }

    public static o41 d(e eVar, boolean z) {
        String M0;
        v31 v31Var = new v31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            v31Var.h(R.raw.ic_ban, "Hand");
            M0 = fj6.M0(2131743176, null);
        } else {
            v31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = fj6.M0(2131743090, null);
        }
        v31Var.b.setText(nm.X2(M0));
        return o41.g(eVar, v31Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, ule uleVar) {
        if (LaunchActivity.K1) {
            if (frameLayout == null) {
                c0(str);
                return;
            }
            o41 t = new v41(frameLayout, uleVar).t(W(str), null);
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

    public static o41 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static o41 l(String str, e eVar, boolean z) {
        String M0;
        v31 v31Var = new v31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = fj6.a0(null, null, z ? 2131751335 : 2131751333, str);
        } else {
            M0 = fj6.M0(z ? 2131751336 : 2131751334, null);
        }
        v31Var.b.setText(nm.X2(M0));
        v31Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return o41.g(eVar, v31Var, 5000);
    }

    public static o41 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, og2 og2Var) {
        v31 v31Var;
        int i6;
        SpannableStringBuilder X2;
        o41 g;
        if (!t9f.h(t9f.w0).p() || eVar == null || i > 1 || j != t9f.h(t9f.w0).n || z) {
            v31Var = new v31(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            v31Var = new z31(i2, eVar);
        }
        v31 v31Var2 = v31Var;
        byte b = 0;
        boolean z2 = og2Var != null;
        a21 a21Var = og2Var != null ? new a21(new boolean[]{false}, og2Var, (byte) 3) : null;
        if (i > 1) {
            i6 = 2;
            X2 = i2 <= 1 ? nm.X2(fj6.G(i, "FwdMessageToManyChats", new Object[0])) : nm.X2(fj6.G(i, "FwdMessagesToManyChats", new Object[0]));
            v31Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == t9f.h(t9f.w0).n) {
            byte b2 = 15;
            if (i2 <= 1) {
                X2 = nm.S2(fj6.M0(2131750378, null), -1, 2, z ? new sd((byte) 16) : new sd(b2), null);
            } else {
                X2 = nm.S2(fj6.M0(2131750371, null), -1, 2, new sd(b2), null);
            }
            v31Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            og2 og2Var2 = new og2((Object) a21Var, (Object) eVar, j, (byte) 12);
            boolean y = gj3.y(j);
            int i7 = t9f.w0;
            if (y) {
                bxb O0 = mk7.w1(i7).O0(Long.valueOf(-j));
                X2 = i2 <= 1 ? eVar != null ? nm.S2(fj6.a0(null, null, 2131750382, O0.title), -1, 2, og2Var2, null) : nm.X2(fj6.a0(null, null, 2131750382, O0.title)) : eVar != null ? nm.S2(fj6.a0(null, null, 2131750375, O0.title), -1, 2, og2Var2, null) : nm.X2(fj6.a0(null, null, 2131750375, O0.title));
            } else {
                k2d b22 = mk7.w1(i7).b2(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750376 : 2131750377;
                    X2 = eVar != null ? nm.S2(fj6.a0(null, null, i8, faf.k(b22, true)), -1, 2, og2Var2, null) : nm.X2(fj6.a0(null, null, i8, faf.k(b22, true)));
                } else {
                    int i9 = z2 ? 2131750369 : 2131750370;
                    X2 = eVar != null ? nm.S2(fj6.a0(null, null, i9, faf.k(b22, true)), -1, 2, og2Var2, null) : nm.X2(fj6.a0(null, null, i9, faf.k(b22, true)));
                }
            }
            v31Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        v31Var2.b.setText(X2);
        if (z2) {
            m41 m41Var = new m41(eVar != null ? eVar.getResourceProvider() : null, v31Var2.getContext(), true, true);
            m41Var.b = null;
            m41Var.c = a21Var;
            v31Var2.setButton(m41Var);
        }
        v31Var2.postDelayed(new p41(v31Var2, b), 300L);
        if (frameLayout != null) {
            g = o41.f(frameLayout, v31Var2, i5);
        } else {
            if (eVar == null) {
                s98.d();
                return null;
            }
            g = o41.g(eVar, v31Var2, i5);
        }
        if (v31Var2 instanceof z31) {
            v31Var2.b.setSingleLine(false);
            v31Var2.b.setMaxLines(i6);
            ((z31) v31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o41 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder X2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        v31 v31Var = new v31(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            X2 = nm.X2(fj6.a0("InvLinkToChats", null, 2131748829, fj6.G(i, "Chats", new Object[0])));
            v31Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == t9f.h(t9f.w0).n) {
                spannableStringBuilder = nm.X2(fj6.M0(2131748827, null));
                v31Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                v31Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    v31Var.postDelayed(new p41(v31Var, b), i4);
                }
                return o41.f(frameLayout, v31Var, 1500);
            }
            boolean y = gj3.y(j);
            int i5 = t9f.w0;
            X2 = y ? nm.X2(fj6.a0("InvLinkToGroup", null, 2131748828, mk7.w1(i5).O0(Long.valueOf(-j)).title)) : nm.X2(fj6.a0("InvLinkToUser", null, 2131748826, faf.k(mk7.w1(i5).b2(Long.valueOf(j)), true)));
            v31Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = X2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        v31Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return o41.f(frameLayout, v31Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o41 z(e eVar, int i, int i2, ule uleVar) {
        String a0;
        boolean z;
        v31 v31Var = new v31(eVar.getParentActivity(), uleVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = fj6.a0("NotificationsMutedForHint", null, 2131747432, fj6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = fj6.a0("NotificationsMutedForHint", null, 2131747432, fj6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = fj6.a0("NotificationsMutedForHint", null, 2131747432, fj6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = fj6.M0(2131747387, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        s98.d();
                        return null;
                    }
                    a0 = fj6.a0("NotificationsMutedForHint", null, 2131747432, fj6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    v31Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    v31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    v31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                v31Var.b.setText(a0);
                return o41.g(eVar, v31Var, 1500);
            }
            a0 = fj6.M0(2131747431, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        v31Var.b.setText(a0);
        return o41.g(eVar, v31Var, 1500);
    }

    public final o41 E(ule uleVar) {
        v31 v31Var = new v31(X(), uleVar);
        v31Var.h(R.raw.chats_infotip, new String[0]);
        v31Var.b.setText(fj6.M0(2131745751, null));
        return b(v31Var, 1500);
    }

    public final o41 G(int i, int i2, CharSequence charSequence) {
        v31 v31Var = new v31(X(), this.c);
        v31Var.g(i, 36, 36, new String[0]);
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
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(i2);
        v31Var.b.setText(charSequence);
        return b(v31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final o41 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final o41 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        l41 l41Var = new l41(X(), this.c);
        l41Var.g(i, 36, 36, new String[0]);
        l41Var.b.setText(charSequence);
        l41Var.c.setText(charSequence2);
        return b(l41Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final o41 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        ule uleVar = this.c;
        v31 v31Var = new v31(X, uleVar);
        if (i != 0) {
            v31Var.g(i, 36, 36, new String[0]);
        } else {
            v31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) v31Var.b.getLayoutParams()).leftMargin = nm.M(16.0f);
        }
        v31Var.b.setTextSize(1, 14.0f);
        v31Var.b.setTextDirection(5);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(3);
        v31Var.b.setText(charSequence);
        m41 m41Var = new m41(uleVar, X(), true, z);
        m41Var.e(str);
        m41Var.b = runnable;
        v31Var.setButton(m41Var);
        return b(v31Var, i2);
    }

    public final o41 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final o41 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        ule uleVar = this.c;
        l41 l41Var = new l41(X, uleVar);
        l41Var.g(i, 36, 36, new String[0]);
        l41Var.b.setText(str);
        l41Var.c.setText(charSequence);
        m41 m41Var = new m41(uleVar, X(), true);
        m41Var.e(str2);
        m41Var.b = runnable;
        l41Var.setButton(m41Var);
        return b(l41Var, 5000);
    }

    public final o41 M(Drawable drawable, CharSequence charSequence) {
        v31 v31Var = new v31(X(), this.c);
        lc9 lc9Var = v31Var.a;
        lc9Var.setImageDrawable(drawable);
        if (drawable instanceof ge8) {
            ((ge8) drawable).e(lc9Var);
        }
        v31Var.b.setText(charSequence);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(2);
        return b(v31Var, 2750);
    }

    public final o41 N(String str, String str2) {
        l41 l41Var = new l41(X(), this.c);
        l41Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) l41Var.d.getLayoutParams()).setMarginStart(nm.M(10.0f));
        l41Var.b.setText(str);
        l41Var.c.setText(str2);
        return b(l41Var, 5000);
    }

    public final o41 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new m31();
        }
        k41 k41Var = new k41(X(), this.c);
        TLRPC.PhotoSize y = pg4.y(document.thumbs, nm.M(28.0f), true, null, false);
        au5 c = au5.c(pg4.y(document.thumbs, nm.M(28.0f), true, y, true), document);
        au5 c2 = au5.c(y, document);
        cg0 cg0Var = k41Var.a;
        cg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        cg0Var.getImageReceiver().o0(nm.M(5.0f));
        TextView textView = k41Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(nm.o());
        TextView textView2 = k41Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(k41Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final o41 P(int i, CharSequence charSequence) {
        v31 v31Var = new v31(X(), this.c);
        v31Var.g(i, 36, 36, new String[0]);
        v31Var.b.setText(charSequence);
        v31Var.b.setSingleLine(false);
        v31Var.b.setTextSize(1, 14.0f);
        v31Var.b.setMaxLines(4);
        return b(v31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final o41 Q(int i, int i2, CharSequence charSequence) {
        v31 v31Var = new v31(X(), this.c);
        v31Var.g(i, i2, i2, new String[0]);
        v31Var.b.setText(charSequence);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(2);
        return b(v31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final o41 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new m31();
        }
        k41 k41Var = new k41(X(), this.c);
        TLRPC.PhotoSize y = pg4.y(document.thumbs, nm.M(28.0f), true, null, false);
        au5 c = au5.c(pg4.y(document.thumbs, nm.M(28.0f), true, y, true), document);
        au5 c2 = au5.c(y, document);
        cg0 cg0Var = k41Var.a;
        cg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        cg0Var.getImageReceiver().o0(nm.M(5.0f));
        TextView textView = k41Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        k41Var.c.setVisibility(8);
        return b(k41Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final o41 T(String str) {
        v31 v31Var = new v31(X(), null);
        v31Var.h(R.raw.contact_check, new String[0]);
        v31Var.b.setText(str);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(2);
        return b(v31Var, 1500);
    }

    public final o41 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        ule uleVar = this.c;
        v31 v31Var = new v31(X, uleVar);
        v31Var.b.setText(str);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(2);
        v31Var.setTimer();
        m41 m41Var = new m41(uleVar, X(), true, z);
        m41Var.e(fj6.M0(2131743300, null));
        m41Var.b = runnable;
        m41Var.c = runnable2;
        v31Var.setButton(m41Var);
        return b(v31Var, 5000);
    }

    public final o41 V(List list, CharSequence charSequence, CharSequence charSequence2, c57 c57Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        ule uleVar = this.c;
        n41 n41Var = new n41(uleVar, X, z);
        ie0 ie0Var = n41Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    ie0Var.setCount(i4);
                    ie0Var.b(i, t9f.w0, tLObject);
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
        od6 od6Var = n41Var.b;
        if (charSequence2 != null) {
            od6Var.setSingleLine(true);
            od6Var.setMaxLines(1);
            od6Var.setText(charSequence);
            od6 od6Var2 = n41Var.c;
            od6Var2.setText(charSequence2);
            od6Var2.setSingleLine(false);
            od6Var2.setMaxLines(3);
            LinearLayout linearLayout = n41Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = nm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += nm.M(f);
                }
                if (fj6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            od6Var.setSingleLine(false);
            od6Var.setMaxLines(4);
            od6Var.setText(charSequence);
            if (od6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = nm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    od6Var.setTranslationY(-nm.M(1.0f));
                    M2 += nm.M(f);
                }
                if (fj6.a0) {
                    ((ViewGroup.MarginLayoutParams) od6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) od6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (c57Var != null) {
            m41 m41Var = new m41(uleVar, X(), true);
            m41Var.e(fj6.M0(2131743300, null));
            m41Var.b = (Runnable) c57Var.b;
            m41Var.c = (Runnable) c57Var.c;
            n41Var.setButton(m41Var);
        }
        return b(n41Var, 5000);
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

    public final o41 Z(TLRPC.TL_error tL_error) {
        return !LaunchActivity.K1 ? new m31() : tL_error == null ? t(fj6.a0(null, null, 2131743294, new Object[0]), null) : t(W(tL_error.text), null);
    }

    public final o41 b(t31 t31Var, int i) {
        e eVar = this.a;
        return eVar != null ? o41.g(eVar, t31Var, i) : o41.f(this.b, t31Var, i);
    }

    public final o41 c(CharSequence charSequence) {
        if (X() == null) {
            return new m31();
        }
        v31 v31Var = new v31(X(), this.c);
        v31Var.h(R.raw.ic_admin, "Shield");
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(3);
        v31Var.b.setText(charSequence);
        return b(v31Var, 2750);
    }

    public final o41 e(boolean z) {
        String M0;
        v31 v31Var = new v31(X(), this.c);
        if (z) {
            v31Var.h(R.raw.ic_ban, "Hand");
            M0 = fj6.M0(2131743176, null);
        } else {
            v31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = fj6.M0(2131743090, null);
        }
        v31Var.b.setText(nm.X2(M0));
        return b(v31Var, 1500);
    }

    public final o41 f(int i, Runnable runnable) {
        v31 v31Var = new v31(X(), null);
        v31Var.h(R.raw.caption_limit, new String[0]);
        String G = fj6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(nm.X2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new cm(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        v31Var.b.setText(valueOf);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(3);
        return b(v31Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (LaunchActivity.K1) {
            if (TextUtils.isEmpty(str)) {
                o41 t = t(fj6.a0(null, null, 2131743294, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                o41 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final o41 g(String str, ArrayList arrayList) {
        ie0 ie0Var;
        n41 n41Var = new n41(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            ie0Var = n41Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                ie0Var.setCount(i3);
                ie0Var.b(i2, t9f.w0, tLObject);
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
        od6 od6Var = n41Var.b;
        od6Var.setSingleLine(false);
        od6Var.setMaxLines(2);
        od6Var.setText(str);
        if (od6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = nm.M(74 - ((3 - i2) * 12));
            if (fj6.a0) {
                ((ViewGroup.MarginLayoutParams) od6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) od6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (fj6.a0) {
            ie0Var.setTranslationX(nm.M(32 - ((i2 - 1) * 12)));
        }
        return b(n41Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.K1) {
            if (tL_error == null) {
                o41 t = t(fj6.a0(null, null, 2131743294, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                o41 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final o41 h(TLRPC.Document document, final int i, final ubf ubfVar) {
        xh6 xh6Var;
        oac oacVar;
        TLRPC.StickerSet stickerSet;
        CharSequence X2;
        final oac n1 = dc7.n1(document);
        if (n1 == null) {
            return null;
        }
        final byte b = 1;
        TLRPC.TL_messages_stickerSet o0 = zz6.e0(t9f.w0).o0(n1, true);
        final byte b2 = 0;
        if (o0 != null && (stickerSet = o0.set) != null) {
            if (i == 1) {
                X2 = nm.X2(fj6.a0("TopicContainsEmojiPackSingle", null, 2131743439, stickerSet.title));
            } else {
                String str = stickerSet.title;
                X2 = i == 2 ? nm.X2(fj6.a0("StoryContainsEmojiPackSingle", null, 2131744115, str)) : nm.X2(fj6.a0("MessageContainsEmojiPackSingle", null, 2131748202, str));
            }
            return r(document, X2, fj6.M0(2131742974, null), new Runnable() { // from class: q41
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    oac oacVar2 = n1;
                    ubf ubfVar2 = ubfVar;
                    switch (b3) {
                        case 0:
                            ubfVar2.a(oacVar2);
                            break;
                        default:
                            ubfVar2.a(oacVar2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(nm.X2(fj6.a0("TopicContainsEmojiPackSingle", null, 2131743439, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(nm.X2(fj6.a0("StoryContainsEmojiPackSingle", null, 2131744115, "<{LOADING}>"))) : new SpannableStringBuilder(nm.X2(fj6.a0("MessageContainsEmojiPackSingle", null, 2131748202, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        ule uleVar = this.c;
        if (indexOf >= 0) {
            xh6Var = new xh6(null, nm.M(100.0f), nm.M(2.0f), uleVar);
            spannableStringBuilder.setSpan(xh6Var, indexOf, indexOf + 11, 33);
            int i2 = yle.qj;
            xh6Var.a(so2.p(yle.u0(i2, uleVar), 32), so2.p(yle.u0(i2, uleVar), 72));
        } else {
            xh6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = fj6.M0(2131742974, null);
        Runnable runnable = new Runnable() { // from class: q41
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                oac oacVar2 = n1;
                ubf ubfVar2 = ubfVar;
                switch (b3) {
                    case 0:
                        ubfVar2.a(oacVar2);
                        break;
                    default:
                        ubfVar2.a(oacVar2);
                        break;
                }
            }
        };
        Context X = X();
        u31 u31Var = new u31(X, uleVar);
        od6 od6Var = new od6(X, null);
        u31Var.d = od6Var;
        od6Var.setDisablePaddingsOffset(true);
        od6Var.setSingleLine();
        od6Var.setTypeface(Typeface.SANS_SERIF);
        od6Var.setTextSize(1, 15.0f);
        od6Var.setEllipsize(TextUtils.TruncateAt.END);
        od6Var.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        u31Var.b.setVisibility(8);
        u31Var.addView(od6Var, euh.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = yle.qj;
        u31Var.setTextColor(u31Var.getThemedColor(i3));
        if (dc7.P4(document)) {
            oacVar = n1;
            ane.s(u31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            oacVar = n1;
        }
        u31Var.i(document, new String[0]);
        u31Var.b.setTextSize(1, 14.0f);
        u31Var.b.setSingleLine(false);
        u31Var.b.setMaxLines(3);
        od6Var.setText(spannableStringBuilder);
        od6Var.setTextSize(1, 14.0f);
        od6Var.setSingleLine(false);
        od6Var.setMaxLines(3);
        m41 m41Var = new m41(uleVar, X(), true);
        m41Var.e(M0);
        m41Var.b = runnable;
        u31Var.setButton(m41Var);
        final o41 b3 = b(u31Var, 2750);
        if (xh6Var != null) {
            t31 t31Var = b3.e;
            if (t31Var instanceof u31) {
                xh6Var.b = ((u31) t31Var).d;
            }
        }
        zz6.e0(t9f.w0).n0(oacVar, null, false, false, new ubf() { // from class: r41
            @Override // ubf
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                byte b4 = 2;
                if (tL_messages_stickerSet == null || (stickerSet2 = tL_messages_stickerSet.set) == null) {
                    M02 = fj6.M0(2131754428, null);
                } else {
                    String str2 = stickerSet2.title;
                    byte b5 = i;
                    M02 = b5 == 1 ? nm.X2(fj6.a0("TopicContainsEmojiPackSingle", null, 2131743439, str2)) : b5 == 2 ? nm.X2(fj6.a0("StoryContainsEmojiPackSingle", null, 2131744115, str2)) : nm.X2(fj6.a0("MessageContainsEmojiPackSingle", null, 2131748202, str2));
                }
                nm.i3(new a21(b3, M02, b4), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (t9f.h(t9f.w0).p() && (eVar = this.a) != null) {
            z31 z31Var = new z31(i, eVar);
            if (j == t9f.h(t9f.w0).n) {
                byte b = 15;
                SpannableStringBuilder S2 = i <= 1 ? nm.S2(fj6.M0(2131750378, null), -1, 2, new sd(b), null) : nm.S2(fj6.M0(2131750371, null), -1, 2, new sd(b), null);
                z31Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                z31Var.b.setText(S2);
                z31Var.b.setSingleLine(false);
                z31Var.b.setMaxLines(2);
                o41 b2 = b(z31Var, 3500);
                z31Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final o41 i(String str) {
        if (!nm.H3()) {
            return new m31();
        }
        v31 v31Var = new v31(X(), null);
        v31Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        v31Var.b.setText(str);
        return b(v31Var, 1500);
    }

    public final o41 k(boolean z) {
        if (!nm.H3()) {
            return new m31();
        }
        ule uleVar = this.c;
        if (!z) {
            v31 v31Var = new v31(X(), uleVar);
            v31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            v31Var.b.setText(fj6.M0(2131748557, null));
            return b(v31Var, 1500);
        }
        l41 l41Var = new l41(X(), uleVar);
        l41Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        l41Var.b.setText(fj6.M0(2131748557, null));
        l41Var.c.setText(fj6.M0(2131748555, null));
        return b(l41Var, 2750);
    }

    public final o41 m(u41 u41Var, int i, int i2, int i3, ule uleVar) {
        v31 v31Var = (i2 == 0 || i3 == 0) ? new v31(X(), uleVar) : new v31(i2, i3, uleVar, X());
        t41 t41Var = u41Var.d;
        v31Var.h(t41Var.a, t41Var.b);
        TextView textView = v31Var.b;
        boolean z = u41Var.c;
        String str = u41Var.a;
        textView.setText(nm.S2(z ? fj6.G(i, str, new Object[0]) : fj6.M0(u41Var.b, str), -1, 0, new sd((byte) 14), null));
        byte b = u41Var.d.c;
        if (b != 0) {
            v31Var.setIconPaddingBottom(b);
        }
        return b(v31Var, 1500);
    }

    public final o41 n(u41 u41Var, int i, ule uleVar) {
        return m(u41Var, i, 0, 0, uleVar);
    }

    public final o41 o(u41 u41Var, ule uleVar) {
        return m(u41Var, 1, 0, 0, uleVar);
    }

    public final o41 p(long j, String str, String str2) {
        Context X = X();
        ule uleVar = this.c;
        j41 j41Var = new j41(X, uleVar);
        cn cnVar = new cn(1, t9f.w0, j);
        cg0 cg0Var = j41Var.a;
        cg0Var.setAnimatedEmojiDrawable(cnVar);
        cg0Var.setEmojiColorFilter(new PorterDuffColorFilter(yle.u0(yle.A6, uleVar), PorterDuff.Mode.SRC_IN));
        j41Var.b.setText(str);
        j41Var.c.setText(str2);
        return b(j41Var, 2750);
    }

    public final o41 q(TLRPC.Document document, CharSequence charSequence) {
        v31 v31Var = new v31(X(), this.c);
        if (dc7.P4(document)) {
            ane.s(v31Var.a, yle.qj, null, PorterDuff.Mode.SRC_IN);
        }
        v31Var.i(document, new String[0]);
        v31Var.b.setText(charSequence);
        v31Var.b.setTextSize(1, 14.0f);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(3);
        return b(v31Var, 2750);
    }

    public final o41 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        ule uleVar = this.c;
        v31 v31Var = new v31(X, uleVar);
        boolean P4 = dc7.P4(document);
        lc9 lc9Var = v31Var.a;
        if (P4) {
            ane.s(lc9Var, yle.qj, null, PorterDuff.Mode.SRC_IN);
        }
        v31Var.i(document, new String[0]);
        if (lc9Var.getImageReceiver() != null) {
            lc9Var.getImageReceiver().o0(nm.M(4.0f));
        }
        v31Var.b.setText(charSequence);
        v31Var.b.setTextSize(1, 14.0f);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(3);
        m41 m41Var = new m41(uleVar, X(), true);
        m41Var.e(str);
        m41Var.b = runnable;
        v31Var.setButton(m41Var);
        return b(v31Var, 2750);
    }

    public final o41 s(TLRPC.Document document, String str, CharSequence charSequence) {
        l41 l41Var = new l41(X(), this.c);
        boolean P4 = dc7.P4(document);
        lc9 lc9Var = l41Var.a;
        if (P4) {
            ane.s(lc9Var, yle.qj, null, PorterDuff.Mode.SRC_IN);
        }
        lc9Var.setAutoRepeat(true);
        lc9Var.g(36, 36, document);
        l41Var.b.setText(str);
        l41Var.c.setText(charSequence);
        return b(l41Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final o41 t(CharSequence charSequence, ule uleVar) {
        v31 v31Var = new v31(X(), uleVar);
        v31Var.h(R.raw.chats_infotip, new String[0]);
        v31Var.b.setText(charSequence);
        v31Var.b.setSingleLine(false);
        v31Var.b.setMaxLines(2);
        return b(v31Var, 1500);
    }

    public final o41 u(String str, String str2, ule uleVar) {
        l41 l41Var = new l41(X(), uleVar);
        l41Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        l41Var.b.setText(str);
        l41Var.c.setText(str2);
        return b(l41Var, 1500);
    }

    public final o41 w(int i, CharSequence charSequence) {
        Context X = X();
        ule uleVar = this.c;
        v31 v31Var = new v31(X, uleVar);
        v31Var.setBackground(yle.u0(yle.oj, uleVar), 12);
        v31Var.a.setImageResource(i);
        v31Var.b.setText(charSequence);
        v31Var.b.setSingleLine(false);
        v31Var.b.setLines(2);
        v31Var.b.setMaxLines(4);
        TextView textView = v31Var.b;
        textView.setMaxWidth(an5.a(textView.getText(), v31Var.b.getPaint()));
        v31Var.b.setLineSpacing(nm.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) v31Var.b.getLayoutParams()).rightMargin = nm.M(12.0f);
        v31Var.setWrapWidth();
        return b(v31Var, 5000);
    }

    public final o41 y(int i, TLRPC.Document document, mu muVar) {
        Context X = X();
        ule uleVar = this.c;
        v31 v31Var = new v31(X, uleVar);
        v31Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        v31Var.removeView(v31Var.b);
        mn mnVar = new mn(v31Var.getContext());
        v31Var.b = mnVar;
        mnVar.setTypeface(Typeface.SANS_SERIF);
        v31Var.b.setTextSize(1, 15.0f);
        v31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        v31Var.b.setPadding(0, 0, 0, nm.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(nm.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new nn(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        v31Var.b.setText(new SpannableStringBuilder(i > 1 ? fj6.G(i, "SavedTagMessagesTagged", new Object[0]) : fj6.M0(2131745407, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (muVar != null) {
            m41 m41Var = new m41(uleVar, X(), true);
            m41Var.e(fj6.M0(2131742974, null));
            m41Var.b = muVar;
            v31Var.setButton(m41Var);
        }
        v31Var.setTextColor(yle.u0(yle.qj, uleVar));
        v31Var.addView(v31Var.b, euh.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(v31Var, 2750);
    }

    public v41(FrameLayout frameLayout, ule uleVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = uleVar;
    }
}
