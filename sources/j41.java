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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class j41 {
    public final e a;
    public final FrameLayout b;
    public final wue c;

    public j41(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().w()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            xb8 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
        }
    }

    public static c41 A(e eVar, boolean z, wue wueVar) {
        return z(eVar, z ? 3 : 4, 0, wueVar);
    }

    public static c41 B(e eVar, boolean z, jt6 jt6Var, ym1 ym1Var, wue wueVar) {
        String str;
        int i;
        int i2;
        j31 j31Var = new j31(eVar.getParentActivity(), wueVar);
        j31Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = j31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748150;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748067;
        }
        textView.setText(rf6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            a41 a41Var = new a41(wueVar, eVar.getParentActivity(), true);
            a41Var.b = jt6Var;
            a41Var.c = ym1Var;
            j31Var.setButton(a41Var);
            i2 = 5000;
        }
        return c41.g(eVar, j31Var, i2);
    }

    public static c41 C(String str, e eVar) {
        j31 j31Var = new j31(eVar.getParentActivity(), eVar.getResourceProvider());
        j31Var.h(R.raw.ic_admin, "Shield");
        dd8.p("UserSetAsAdminHint", null, 2131743093, new Object[]{str}, j31Var.b);
        return c41.g(eVar, j31Var, 1500);
    }

    public static c41 D(e eVar, s8d s8dVar, String str) {
        j31 j31Var = new j31(eVar.getParentActivity(), eVar.getResourceProvider());
        j31Var.h(R.raw.ic_ban, "Hand");
        dd8.p("UserRemovedFromChatHint", null, 2131743144, new Object[]{s8dVar.deleted ? rf6.a0("HiddenName", null, 2131748970, new Object[0]) : s8dVar.first_name, str}, j31Var.b);
        return c41.g(eVar, j31Var, 1500);
    }

    public static c41 F(FrameLayout frameLayout, boolean z) {
        return new j41(frameLayout, null).m(z ? i41.h : i41.e, 1, -115203550, -1, null);
    }

    public static c41 S(int i, wue wueVar, e eVar) {
        String M0;
        j31 j31Var = new j31(eVar.getParentActivity(), wueVar);
        boolean z = true;
        if (i == 0) {
            M0 = rf6.M0(2131744766, null);
        } else {
            if (i != 1) {
                h58.d();
                return null;
            }
            M0 = rf6.M0(2131744768, null);
            z = false;
        }
        if (z) {
            j31Var.h(R.raw.sound_on, new String[0]);
        } else {
            j31Var.h(R.raw.sound_off, new String[0]);
        }
        j31Var.b.setText(M0);
        return c41.g(eVar, j31Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? rf6.M0(2131749615, null) : ("COLLECTIBLE_INVALID".equals(str) || "COLLECTIBLE_NOT_FOUND".equals(str)) ? rf6.M0(2131750437, null) : rf6.a0(null, null, 2131743291, str);
    }

    public static j41 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new j41(w21.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        return dialog instanceof sy0 ? new j41(((sy0) dialog).c, T.getResourceProvider()) : dialog instanceof tz ? new j41(((tz) dialog).b, T.getResourceProvider()) : b0(T);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static j41 a0(FrameLayout frameLayout, wue wueVar) {
        return new j41(frameLayout, wueVar);
    }

    public static j41 b0(e eVar) {
        return eVar == null ? Y() : new j41(eVar);
    }

    public static void c0(jxb jxbVar) {
        if (LaunchActivity.K1) {
            if (jxbVar == null || jxbVar.code != 406) {
                Y().t(W(jxbVar.text), null).j();
            }
        }
    }

    public static c41 d(e eVar, boolean z) {
        String M0;
        j31 j31Var = new j31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            j31Var.h(R.raw.ic_ban, "Hand");
            M0 = rf6.M0(2131743174, null);
        } else {
            j31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = rf6.M0(2131743088, null);
        }
        j31Var.b.setText(pm.X2(M0));
        return c41.g(eVar, j31Var, 1500);
    }

    public static void d0(String str) {
        if (LaunchActivity.K1) {
            Y().t(W(str), null).j();
        }
    }

    public static void e0(String str, FrameLayout frameLayout, wue wueVar) {
        if (LaunchActivity.K1) {
            if (frameLayout == null) {
                d0(str);
                return;
            }
            c41 t = new j41(frameLayout, wueVar).t(W(str), null);
            t.s = false;
            t.j();
        }
    }

    public static c41 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static c41 l(String str, e eVar, boolean z) {
        String M0;
        j31 j31Var = new j31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = rf6.a0(null, null, z ? 2131751335 : 2131751333, str);
        } else {
            M0 = rf6.M0(z ? 2131751336 : 2131751334, null);
        }
        j31Var.b.setText(pm.X2(M0));
        j31Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return c41.g(eVar, j31Var, 5000);
    }

    public static c41 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, bf2 bf2Var) {
        j31 j31Var;
        int i6;
        SpannableStringBuilder X2;
        c41 g;
        if (!zhf.h(zhf.w0).p() || eVar == null || i > 1 || j != zhf.h(zhf.w0).n || z) {
            j31Var = new j31(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            j31Var = new n31(i2, eVar);
        }
        j31 j31Var2 = j31Var;
        byte b = 0;
        boolean z2 = bf2Var != null;
        p11 p11Var = bf2Var != null ? new p11(new boolean[]{false}, bf2Var, (byte) 3) : null;
        if (i > 1) {
            i6 = 2;
            X2 = i2 <= 1 ? pm.X2(rf6.G(i, "FwdMessageToManyChats", new Object[0])) : pm.X2(rf6.G(i, "FwdMessagesToManyChats", new Object[0]));
            j31Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == zhf.h(zhf.w0).n) {
            byte b2 = 15;
            if (i2 <= 1) {
                X2 = pm.S2(rf6.M0(2131750378, null), -1, 2, z ? new ud((byte) 16) : new ud(b2), null);
            } else {
                X2 = pm.S2(rf6.M0(2131750371, null), -1, 2, new ud(b2), null);
            }
            j31Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            bf2 bf2Var2 = new bf2((Object) p11Var, (Object) eVar, j, (byte) 12);
            boolean y = nth.y(j);
            int i7 = zhf.w0;
            if (y) {
                iqb O0 = gg7.w1(i7).O0(Long.valueOf(-j));
                X2 = i2 <= 1 ? eVar != null ? pm.S2(rf6.a0(null, null, 2131750382, O0.title), -1, 2, bf2Var2, null) : pm.X2(rf6.a0(null, null, 2131750382, O0.title)) : eVar != null ? pm.S2(rf6.a0(null, null, 2131750375, O0.title), -1, 2, bf2Var2, null) : pm.X2(rf6.a0(null, null, 2131750375, O0.title));
            } else {
                s8d b22 = gg7.w1(i7).b2(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750376 : 2131750377;
                    X2 = eVar != null ? pm.S2(rf6.a0(null, null, i8, iif.k(b22, true)), -1, 2, bf2Var2, null) : pm.X2(rf6.a0(null, null, i8, iif.k(b22, true)));
                } else {
                    int i9 = z2 ? 2131750369 : 2131750370;
                    X2 = eVar != null ? pm.S2(rf6.a0(null, null, i9, iif.k(b22, true)), -1, 2, bf2Var2, null) : pm.X2(rf6.a0(null, null, i9, iif.k(b22, true)));
                }
            }
            j31Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        j31Var2.b.setText(X2);
        if (z2) {
            a41 a41Var = new a41(eVar != null ? eVar.getResourceProvider() : null, j31Var2.getContext(), true, true);
            a41Var.b = null;
            a41Var.c = p11Var;
            j31Var2.setButton(a41Var);
        }
        j31Var2.postDelayed(new d41(j31Var2, b), 300L);
        if (frameLayout != null) {
            g = c41.f(frameLayout, j31Var2, i5);
        } else {
            if (eVar == null) {
                h58.d();
                return null;
            }
            g = c41.g(eVar, j31Var2, i5);
        }
        if (j31Var2 instanceof n31) {
            j31Var2.b.setSingleLine(false);
            j31Var2.b.setMaxLines(i6);
            ((n31) j31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c41 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder X2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        j31 j31Var = new j31(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            X2 = pm.X2(rf6.a0("InvLinkToChats", null, 2131748829, rf6.G(i, "Chats", new Object[0])));
            j31Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == zhf.h(zhf.w0).n) {
                spannableStringBuilder = pm.X2(rf6.M0(2131748827, null));
                j31Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                j31Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    j31Var.postDelayed(new d41(j31Var, b), i4);
                }
                return c41.f(frameLayout, j31Var, 1500);
            }
            boolean y = nth.y(j);
            int i5 = zhf.w0;
            X2 = y ? pm.X2(rf6.a0("InvLinkToGroup", null, 2131748828, gg7.w1(i5).O0(Long.valueOf(-j)).title)) : pm.X2(rf6.a0("InvLinkToUser", null, 2131748826, iif.k(gg7.w1(i5).b2(Long.valueOf(j)), true)));
            j31Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = X2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        j31Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return c41.f(frameLayout, j31Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c41 z(e eVar, int i, int i2, wue wueVar) {
        String a0;
        boolean z;
        j31 j31Var = new j31(eVar.getParentActivity(), wueVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = rf6.a0("NotificationsMutedForHint", null, 2131747432, rf6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = rf6.a0("NotificationsMutedForHint", null, 2131747432, rf6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = rf6.a0("NotificationsMutedForHint", null, 2131747432, rf6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = rf6.M0(2131747387, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        h58.d();
                        return null;
                    }
                    a0 = rf6.a0("NotificationsMutedForHint", null, 2131747432, rf6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    j31Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    j31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    j31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                j31Var.b.setText(a0);
                return c41.g(eVar, j31Var, 1500);
            }
            a0 = rf6.M0(2131747431, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        j31Var.b.setText(a0);
        return c41.g(eVar, j31Var, 1500);
    }

    public final c41 E(wue wueVar) {
        j31 j31Var = new j31(X(), wueVar);
        j31Var.h(R.raw.chats_infotip, new String[0]);
        j31Var.b.setText(rf6.M0(2131745751, null));
        return b(j31Var, 1500);
    }

    public final c41 G(int i, int i2, CharSequence charSequence) {
        j31 j31Var = new j31(X(), this.c);
        j31Var.g(i, 36, 36, new String[0]);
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
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(i2);
        j31Var.b.setText(charSequence);
        return b(j31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final c41 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final c41 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        z31 z31Var = new z31(X(), this.c);
        z31Var.g(i, 36, 36, new String[0]);
        z31Var.b.setText(charSequence);
        z31Var.c.setText(charSequence2);
        return b(z31Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final c41 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        wue wueVar = this.c;
        j31 j31Var = new j31(X, wueVar);
        if (i != 0) {
            j31Var.g(i, 36, 36, new String[0]);
        } else {
            j31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) j31Var.b.getLayoutParams()).leftMargin = pm.M(16.0f);
        }
        j31Var.b.setTextSize(1, 14.0f);
        j31Var.b.setTextDirection(5);
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(3);
        j31Var.b.setText(charSequence);
        a41 a41Var = new a41(wueVar, X(), true, z);
        a41Var.e(str);
        a41Var.b = runnable;
        j31Var.setButton(a41Var);
        return b(j31Var, i2);
    }

    public final c41 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final c41 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        wue wueVar = this.c;
        z31 z31Var = new z31(X, wueVar);
        z31Var.g(i, 36, 36, new String[0]);
        z31Var.b.setText(str);
        z31Var.c.setText(charSequence);
        a41 a41Var = new a41(wueVar, X(), true);
        a41Var.e(str2);
        a41Var.b = runnable;
        z31Var.setButton(a41Var);
        return b(z31Var, 5000);
    }

    public final c41 M(Drawable drawable, CharSequence charSequence) {
        j31 j31Var = new j31(X(), this.c);
        d79 d79Var = j31Var.a;
        d79Var.setImageDrawable(drawable);
        if (drawable instanceof p98) {
            ((p98) drawable).e(d79Var);
        }
        j31Var.b.setText(charSequence);
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(2);
        return b(j31Var, 2750);
    }

    public final c41 N(String str, String str2) {
        z31 z31Var = new z31(X(), this.c);
        z31Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) z31Var.d.getLayoutParams()).setMarginStart(pm.M(10.0f));
        z31Var.b.setText(str);
        z31Var.c.setText(str2);
        return b(z31Var, 5000);
    }

    public final c41 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new a31();
        }
        y31 y31Var = new y31(X(), this.c);
        TLRPC.PhotoSize y = le4.y(document.thumbs, pm.M(28.0f), true, null, false);
        tq5 d = tq5.d(le4.y(document.thumbs, pm.M(28.0f), true, y, true), document);
        tq5 d2 = tq5.d(y, document);
        wf0 wf0Var = y31Var.a;
        wf0Var.h(0, 0L, d, d2, null, "28_28", "28_28", null);
        wf0Var.getImageReceiver().o0(pm.M(5.0f));
        TextView textView = y31Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(pm.o());
        TextView textView2 = y31Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(y31Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final c41 P(int i, CharSequence charSequence) {
        j31 j31Var = new j31(X(), this.c);
        j31Var.g(i, 36, 36, new String[0]);
        j31Var.b.setText(charSequence);
        j31Var.b.setSingleLine(false);
        j31Var.b.setTextSize(1, 14.0f);
        j31Var.b.setMaxLines(4);
        return b(j31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final c41 Q(int i, int i2, CharSequence charSequence) {
        j31 j31Var = new j31(X(), this.c);
        j31Var.g(i, i2, i2, new String[0]);
        j31Var.b.setText(charSequence);
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(2);
        return b(j31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final c41 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new a31();
        }
        y31 y31Var = new y31(X(), this.c);
        TLRPC.PhotoSize y = le4.y(document.thumbs, pm.M(28.0f), true, null, false);
        tq5 d = tq5.d(le4.y(document.thumbs, pm.M(28.0f), true, y, true), document);
        tq5 d2 = tq5.d(y, document);
        wf0 wf0Var = y31Var.a;
        wf0Var.h(0, 0L, d, d2, null, "28_28", "28_28", null);
        wf0Var.getImageReceiver().o0(pm.M(5.0f));
        TextView textView = y31Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        y31Var.c.setVisibility(8);
        return b(y31Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final c41 T(String str) {
        j31 j31Var = new j31(X(), null);
        j31Var.h(R.raw.contact_check, new String[0]);
        j31Var.b.setText(str);
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(2);
        return b(j31Var, 1500);
    }

    public final c41 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        wue wueVar = this.c;
        j31 j31Var = new j31(X, wueVar);
        j31Var.b.setText(str);
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(2);
        j31Var.setTimer();
        a41 a41Var = new a41(wueVar, X(), true, z);
        a41Var.e(rf6.M0(2131743298, null));
        a41Var.b = runnable;
        a41Var.c = runnable2;
        j31Var.setButton(a41Var);
        return b(j31Var, 5000);
    }

    public final c41 V(List list, CharSequence charSequence, CharSequence charSequence2, e17 e17Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        wue wueVar = this.c;
        b41 b41Var = new b41(wueVar, X, z);
        de0 de0Var = b41Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    de0Var.setCount(i4);
                    de0Var.b(i, zhf.w0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                de0Var.setTranslationX(pm.M(4.0f));
                de0Var.setScaleX(1.2f);
                de0Var.setScaleY(1.2f);
            } else {
                de0Var.setScaleX(1.0f);
                de0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        de0Var.a(false);
        aa6 aa6Var = b41Var.b;
        if (charSequence2 != null) {
            aa6Var.setSingleLine(true);
            aa6Var.setMaxLines(1);
            aa6Var.setText(charSequence);
            aa6 aa6Var2 = b41Var.c;
            aa6Var2.setText(charSequence2);
            aa6Var2.setSingleLine(false);
            aa6Var2.setMaxLines(3);
            LinearLayout linearLayout = b41Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = pm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += pm.M(f);
                }
                if (rf6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            aa6Var.setSingleLine(false);
            aa6Var.setMaxLines(4);
            aa6Var.setText(charSequence);
            if (aa6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = pm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    aa6Var.setTranslationY(-pm.M(1.0f));
                    M2 += pm.M(f);
                }
                if (rf6.a0) {
                    ((ViewGroup.MarginLayoutParams) aa6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) aa6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (e17Var != null) {
            a41 a41Var = new a41(wueVar, X(), true);
            a41Var.e(rf6.M0(2131743298, null));
            a41Var.b = (Runnable) e17Var.b;
            a41Var.c = (Runnable) e17Var.c;
            b41Var.setButton(a41Var);
        }
        return b(b41Var, 5000);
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

    public final c41 Z(jxb jxbVar) {
        return !LaunchActivity.K1 ? new a31() : jxbVar == null ? t(rf6.a0(null, null, 2131743292, new Object[0]), null) : t(W(jxbVar.text), null);
    }

    public final c41 b(h31 h31Var, int i) {
        e eVar = this.a;
        return eVar != null ? c41.g(eVar, h31Var, i) : c41.f(this.b, h31Var, i);
    }

    public final c41 c(CharSequence charSequence) {
        if (X() == null) {
            return new a31();
        }
        j31 j31Var = new j31(X(), this.c);
        j31Var.h(R.raw.ic_admin, "Shield");
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(3);
        j31Var.b.setText(charSequence);
        return b(j31Var, 2750);
    }

    public final c41 e(boolean z) {
        String M0;
        j31 j31Var = new j31(X(), this.c);
        if (z) {
            j31Var.h(R.raw.ic_ban, "Hand");
            M0 = rf6.M0(2131743174, null);
        } else {
            j31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = rf6.M0(2131743088, null);
        }
        j31Var.b.setText(pm.X2(M0));
        return b(j31Var, 1500);
    }

    public final c41 f(int i, Runnable runnable) {
        j31 j31Var = new j31(X(), null);
        j31Var.h(R.raw.caption_limit, new String[0]);
        String G = rf6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(pm.X2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new em(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        j31Var.b.setText(valueOf);
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(3);
        return b(j31Var, 5000);
    }

    public final void f0(jxb jxbVar, boolean z) {
        if (LaunchActivity.K1) {
            if (jxbVar == null) {
                c41 t = t(rf6.a0(null, null, 2131743292, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (jxbVar.code != 406) {
                c41 t2 = t(W(jxbVar.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final c41 g(String str, ArrayList arrayList) {
        de0 de0Var;
        b41 b41Var = new b41(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            de0Var = b41Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                de0Var.setCount(i3);
                de0Var.b(i2, zhf.w0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            de0Var.setTranslationX(pm.M(4.0f));
            de0Var.setScaleX(1.2f);
            de0Var.setScaleY(1.2f);
        } else {
            de0Var.setScaleX(1.0f);
            de0Var.setScaleY(1.0f);
        }
        de0Var.a(false);
        aa6 aa6Var = b41Var.b;
        aa6Var.setSingleLine(false);
        aa6Var.setMaxLines(2);
        aa6Var.setText(str);
        if (aa6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = pm.M(74 - ((3 - i2) * 12));
            if (rf6.a0) {
                ((ViewGroup.MarginLayoutParams) aa6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) aa6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (rf6.a0) {
            de0Var.setTranslationX(pm.M(32 - ((i2 - 1) * 12)));
        }
        return b(b41Var, 5000);
    }

    public final void g0(String str, boolean z) {
        if (LaunchActivity.K1) {
            if (TextUtils.isEmpty(str)) {
                c41 t = t(rf6.a0(null, null, 2131743292, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                c41 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final c41 h(TLRPC.Document document, final int i, final yjf yjfVar) {
        je6 je6Var;
        q6c q6cVar;
        rzc rzcVar;
        CharSequence X2;
        final q6c o1 = z77.o1(document);
        if (o1 == null) {
            return null;
        }
        final byte b = 1;
        dpd o0 = cw6.e0(zhf.w0).o0(o1, true);
        final byte b2 = 0;
        if (o0 != null && (rzcVar = o0.set) != null) {
            if (i == 1) {
                X2 = pm.X2(rf6.a0("TopicContainsEmojiPackSingle", null, 2131743437, rzcVar.title));
            } else {
                String str = rzcVar.title;
                X2 = i == 2 ? pm.X2(rf6.a0("StoryContainsEmojiPackSingle", null, 2131744113, str)) : pm.X2(rf6.a0("MessageContainsEmojiPackSingle", null, 2131748202, str));
            }
            return r(document, X2, rf6.M0(2131742972, null), new Runnable() { // from class: e41
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    q6c q6cVar2 = o1;
                    yjf yjfVar2 = yjfVar;
                    switch (b3) {
                        case 0:
                            yjfVar2.a(q6cVar2);
                            break;
                        default:
                            yjfVar2.a(q6cVar2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(pm.X2(rf6.a0("TopicContainsEmojiPackSingle", null, 2131743437, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(pm.X2(rf6.a0("StoryContainsEmojiPackSingle", null, 2131744113, "<{LOADING}>"))) : new SpannableStringBuilder(pm.X2(rf6.a0("MessageContainsEmojiPackSingle", null, 2131748202, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        wue wueVar = this.c;
        if (indexOf >= 0) {
            je6Var = new je6(null, pm.M(100.0f), pm.M(2.0f), wueVar);
            spannableStringBuilder.setSpan(je6Var, indexOf, indexOf + 11, 33);
            int i2 = ave.qj;
            je6Var.a(en2.p(ave.u0(i2, wueVar), 32), en2.p(ave.u0(i2, wueVar), 72));
        } else {
            je6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = rf6.M0(2131742972, null);
        Runnable runnable = new Runnable() { // from class: e41
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                q6c q6cVar2 = o1;
                yjf yjfVar2 = yjfVar;
                switch (b3) {
                    case 0:
                        yjfVar2.a(q6cVar2);
                        break;
                    default:
                        yjfVar2.a(q6cVar2);
                        break;
                }
            }
        };
        Context X = X();
        i31 i31Var = new i31(X, wueVar);
        aa6 aa6Var = new aa6(X, null);
        i31Var.d = aa6Var;
        aa6Var.setDisablePaddingsOffset(true);
        aa6Var.setSingleLine();
        aa6Var.setTypeface(Typeface.SANS_SERIF);
        aa6Var.setTextSize(1, 15.0f);
        aa6Var.setEllipsize(TextUtils.TruncateAt.END);
        aa6Var.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        i31Var.b.setVisibility(8);
        i31Var.addView(aa6Var, g2i.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = ave.qj;
        i31Var.setTextColor(i31Var.getThemedColor(i3));
        if (z77.P4(document)) {
            q6cVar = o1;
            bwe.s(i31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            q6cVar = o1;
        }
        i31Var.i(document, new String[0]);
        i31Var.b.setTextSize(1, 14.0f);
        i31Var.b.setSingleLine(false);
        i31Var.b.setMaxLines(3);
        aa6Var.setText(spannableStringBuilder);
        aa6Var.setTextSize(1, 14.0f);
        aa6Var.setSingleLine(false);
        aa6Var.setMaxLines(3);
        a41 a41Var = new a41(wueVar, X(), true);
        a41Var.e(M0);
        a41Var.b = runnable;
        i31Var.setButton(a41Var);
        final c41 b3 = b(i31Var, 2750);
        if (je6Var != null) {
            h31 h31Var = b3.e;
            if (h31Var instanceof i31) {
                je6Var.b = ((i31) h31Var).d;
            }
        }
        cw6.e0(zhf.w0).n0(q6cVar, null, false, false, new yjf() { // from class: f41
            @Override // yjf
            public final void a(Object obj) {
                Object M02;
                rzc rzcVar2;
                dpd dpdVar = (dpd) obj;
                byte b4 = 2;
                if (dpdVar == null || (rzcVar2 = dpdVar.set) == null) {
                    M02 = rf6.M0(2131754428, null);
                } else {
                    String str2 = rzcVar2.title;
                    byte b5 = i;
                    M02 = b5 == 1 ? pm.X2(rf6.a0("TopicContainsEmojiPackSingle", null, 2131743437, str2)) : b5 == 2 ? pm.X2(rf6.a0("StoryContainsEmojiPackSingle", null, 2131744113, str2)) : pm.X2(rf6.a0("MessageContainsEmojiPackSingle", null, 2131748202, str2));
                }
                pm.i3(new p11(b3, M02, b4), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (zhf.h(zhf.w0).p() && (eVar = this.a) != null) {
            n31 n31Var = new n31(i, eVar);
            if (j == zhf.h(zhf.w0).n) {
                byte b = 15;
                SpannableStringBuilder S2 = i <= 1 ? pm.S2(rf6.M0(2131750378, null), -1, 2, new ud(b), null) : pm.S2(rf6.M0(2131750371, null), -1, 2, new ud(b), null);
                n31Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                n31Var.b.setText(S2);
                n31Var.b.setSingleLine(false);
                n31Var.b.setMaxLines(2);
                c41 b2 = b(n31Var, 3500);
                n31Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final c41 i(String str) {
        if (!pm.H3()) {
            return new a31();
        }
        j31 j31Var = new j31(X(), null);
        j31Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        j31Var.b.setText(str);
        return b(j31Var, 1500);
    }

    public final c41 k(boolean z) {
        if (!pm.H3()) {
            return new a31();
        }
        wue wueVar = this.c;
        if (!z) {
            j31 j31Var = new j31(X(), wueVar);
            j31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            j31Var.b.setText(rf6.M0(2131748557, null));
            return b(j31Var, 1500);
        }
        z31 z31Var = new z31(X(), wueVar);
        z31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        z31Var.b.setText(rf6.M0(2131748557, null));
        z31Var.c.setText(rf6.M0(2131748555, null));
        return b(z31Var, 2750);
    }

    public final c41 m(i41 i41Var, int i, int i2, int i3, wue wueVar) {
        j31 j31Var = (i2 == 0 || i3 == 0) ? new j31(X(), wueVar) : new j31(i2, i3, wueVar, X());
        h41 h41Var = i41Var.d;
        j31Var.h(h41Var.a, h41Var.b);
        TextView textView = j31Var.b;
        boolean z = i41Var.c;
        String str = i41Var.a;
        textView.setText(pm.S2(z ? rf6.G(i, str, new Object[0]) : rf6.M0(i41Var.b, str), -1, 0, new ud((byte) 14), null));
        byte b = i41Var.d.c;
        if (b != 0) {
            j31Var.setIconPaddingBottom(b);
        }
        return b(j31Var, 1500);
    }

    public final c41 n(i41 i41Var, int i, wue wueVar) {
        return m(i41Var, i, 0, 0, wueVar);
    }

    public final c41 o(i41 i41Var, wue wueVar) {
        return m(i41Var, 1, 0, 0, wueVar);
    }

    public final c41 p(long j, String str, String str2) {
        Context X = X();
        wue wueVar = this.c;
        x31 x31Var = new x31(X, wueVar);
        en enVar = new en(1, zhf.w0, j);
        wf0 wf0Var = x31Var.a;
        wf0Var.setAnimatedEmojiDrawable(enVar);
        wf0Var.setEmojiColorFilter(new PorterDuffColorFilter(ave.u0(ave.A6, wueVar), PorterDuff.Mode.SRC_IN));
        x31Var.b.setText(str);
        x31Var.c.setText(str2);
        return b(x31Var, 2750);
    }

    public final c41 q(TLRPC.Document document, CharSequence charSequence) {
        j31 j31Var = new j31(X(), this.c);
        if (z77.P4(document)) {
            bwe.s(j31Var.a, ave.qj, null, PorterDuff.Mode.SRC_IN);
        }
        j31Var.i(document, new String[0]);
        j31Var.b.setText(charSequence);
        j31Var.b.setTextSize(1, 14.0f);
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(3);
        return b(j31Var, 2750);
    }

    public final c41 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        wue wueVar = this.c;
        j31 j31Var = new j31(X, wueVar);
        boolean P4 = z77.P4(document);
        d79 d79Var = j31Var.a;
        if (P4) {
            bwe.s(d79Var, ave.qj, null, PorterDuff.Mode.SRC_IN);
        }
        j31Var.i(document, new String[0]);
        if (d79Var.getImageReceiver() != null) {
            d79Var.getImageReceiver().o0(pm.M(4.0f));
        }
        j31Var.b.setText(charSequence);
        j31Var.b.setTextSize(1, 14.0f);
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(3);
        a41 a41Var = new a41(wueVar, X(), true);
        a41Var.e(str);
        a41Var.b = runnable;
        j31Var.setButton(a41Var);
        return b(j31Var, 2750);
    }

    public final c41 s(TLRPC.Document document, String str, CharSequence charSequence) {
        z31 z31Var = new z31(X(), this.c);
        boolean P4 = z77.P4(document);
        d79 d79Var = z31Var.a;
        if (P4) {
            bwe.s(d79Var, ave.qj, null, PorterDuff.Mode.SRC_IN);
        }
        d79Var.setAutoRepeat(true);
        d79Var.g(36, 36, document);
        z31Var.b.setText(str);
        z31Var.c.setText(charSequence);
        return b(z31Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final c41 t(CharSequence charSequence, wue wueVar) {
        j31 j31Var = new j31(X(), wueVar);
        j31Var.h(R.raw.chats_infotip, new String[0]);
        j31Var.b.setText(charSequence);
        j31Var.b.setSingleLine(false);
        j31Var.b.setMaxLines(2);
        return b(j31Var, 1500);
    }

    public final c41 u(String str, String str2, wue wueVar) {
        z31 z31Var = new z31(X(), wueVar);
        z31Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        z31Var.b.setText(str);
        z31Var.c.setText(str2);
        return b(z31Var, 1500);
    }

    public final c41 w(int i, CharSequence charSequence) {
        Context X = X();
        wue wueVar = this.c;
        j31 j31Var = new j31(X, wueVar);
        j31Var.setBackground(ave.u0(ave.oj, wueVar), 12);
        j31Var.a.setImageResource(i);
        j31Var.b.setText(charSequence);
        j31Var.b.setSingleLine(false);
        j31Var.b.setLines(2);
        j31Var.b.setMaxLines(4);
        TextView textView = j31Var.b;
        textView.setMaxWidth(wj5.a(textView.getText(), j31Var.b.getPaint()));
        j31Var.b.setLineSpacing(pm.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) j31Var.b.getLayoutParams()).rightMargin = pm.M(12.0f);
        j31Var.setWrapWidth();
        return b(j31Var, 5000);
    }

    public final c41 y(int i, TLRPC.Document document, nu nuVar) {
        Context X = X();
        wue wueVar = this.c;
        j31 j31Var = new j31(X, wueVar);
        j31Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        j31Var.removeView(j31Var.b);
        on onVar = new on(j31Var.getContext());
        j31Var.b = onVar;
        onVar.setTypeface(Typeface.SANS_SERIF);
        j31Var.b.setTextSize(1, 15.0f);
        j31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        j31Var.b.setPadding(0, 0, 0, pm.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(pm.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new pn(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        j31Var.b.setText(new SpannableStringBuilder(i > 1 ? rf6.G(i, "SavedTagMessagesTagged", new Object[0]) : rf6.M0(2131745407, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (nuVar != null) {
            a41 a41Var = new a41(wueVar, X(), true);
            a41Var.e(rf6.M0(2131742972, null));
            a41Var.b = nuVar;
            j31Var.setButton(a41Var);
        }
        j31Var.setTextColor(ave.u0(ave.qj, wueVar));
        j31Var.addView(j31Var.b, g2i.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(j31Var, 2750);
    }

    public j41(FrameLayout frameLayout, wue wueVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = wueVar;
    }
}
