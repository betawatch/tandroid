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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b61 {
    public final e a;
    public final FrameLayout b;
    public final z6c c;

    public b61(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().x()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            jm8 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
        }
    }

    public static u51 A(e eVar, boolean z, z6c z6cVar) {
        return z(eVar, z ? 3 : 4, 0, z6cVar);
    }

    public static u51 B(e eVar, boolean z, g27 g27Var, fp1 fp1Var, z6c z6cVar) {
        String str;
        int i;
        int i2;
        b51 b51Var = new b51(eVar.getParentActivity(), z6cVar);
        b51Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = b51Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748183;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748100;
        }
        textView.setText(uo6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            s51 s51Var = new s51(z6cVar, eVar.getParentActivity(), true);
            s51Var.b = g27Var;
            s51Var.c = fp1Var;
            b51Var.setButton(s51Var);
            i2 = 5000;
        }
        return u51.g(eVar, b51Var, i2);
    }

    public static u51 C(String str, e eVar) {
        b51 b51Var = new b51(eVar.getParentActivity(), eVar.getResourceProvider());
        b51Var.h(R.raw.ic_admin, "Shield");
        hd9.q("UserSetAsAdminHint", null, 2131743129, new Object[]{str}, b51Var.b);
        return u51.g(eVar, b51Var, 1500);
    }

    public static u51 D(e eVar, TLRPC.User user, String str) {
        b51 b51Var = new b51(eVar.getParentActivity(), eVar.getResourceProvider());
        b51Var.h(R.raw.ic_ban, "Hand");
        hd9.q("UserRemovedFromChatHint", null, 2131743180, new Object[]{user.deleted ? uo6.a0("HiddenName", null, 2131748970, new Object[0]) : user.first_name, str}, b51Var.b);
        return u51.g(eVar, b51Var, 1500);
    }

    public static u51 F(FrameLayout frameLayout, boolean z) {
        return new b61(frameLayout, null).m(z ? a61.h : a61.e, 1, -115203550, -1, null);
    }

    public static u51 S(int i, z6c z6cVar, e eVar) {
        String M0;
        b51 b51Var = new b51(eVar.getParentActivity(), z6cVar);
        boolean z = true;
        if (i == 0) {
            M0 = uo6.M0(2131744801, null);
        } else {
            if (i != 1) {
                qe8.d();
                return null;
            }
            M0 = uo6.M0(2131744803, null);
            z = false;
        }
        if (z) {
            b51Var.h(R.raw.sound_on, new String[0]);
        } else {
            b51Var.h(R.raw.sound_off, new String[0]);
        }
        b51Var.b.setText(M0);
        return u51.g(eVar, b51Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? uo6.M0(2131749615, null) : ("COLLECTIBLE_INVALID".equals(str) || "COLLECTIBLE_NOT_FOUND".equals(str)) ? uo6.M0(2131750437, null) : uo6.a0(null, null, 2131743327, str);
    }

    public static b61 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new b61(n41.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        return dialog instanceof h01 ? new b61(((h01) dialog).c, T.getResourceProvider()) : dialog instanceof o00 ? new b61(((o00) dialog).b, T.getResourceProvider()) : b0(T);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static b61 a0(FrameLayout frameLayout, z6c z6cVar) {
        return new b61(frameLayout, z6cVar);
    }

    public static b61 b0(e eVar) {
        return eVar == null ? Y() : new b61(eVar);
    }

    public static void c0(String str) {
        if (LaunchActivity.K1) {
            Y().t(W(str), null).j();
        }
    }

    public static u51 d(e eVar, boolean z) {
        String M0;
        b51 b51Var = new b51(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            b51Var.h(R.raw.ic_ban, "Hand");
            M0 = uo6.M0(2131743210, null);
        } else {
            b51Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = uo6.M0(2131743124, null);
        }
        b51Var.b.setText(cn.W2(M0));
        return u51.g(eVar, b51Var, 1500);
    }

    public static void d0(String str, FrameLayout frameLayout, z6c z6cVar) {
        if (LaunchActivity.K1) {
            if (frameLayout == null) {
                c0(str);
                return;
            }
            u51 t = new b61(frameLayout, z6cVar).t(W(str), null);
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

    public static u51 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static u51 l(String str, e eVar, boolean z) {
        String M0;
        b51 b51Var = new b51(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = uo6.a0(null, null, z ? 2131751335 : 2131751333, str);
        } else {
            M0 = uo6.M0(z ? 2131751336 : 2131751334, null);
        }
        b51Var.b.setText(cn.W2(M0));
        b51Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return u51.g(eVar, b51Var, 5000);
    }

    public static u51 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, gj2 gj2Var) {
        b51 b51Var;
        int i6;
        SpannableStringBuilder W2;
        u51 g;
        if (!yuc.h(yuc.w0).p() || eVar == null || i > 1 || j != yuc.h(yuc.w0).n || z) {
            b51Var = new b51(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            b51Var = new f51(i2, eVar);
        }
        b51 b51Var2 = b51Var;
        byte b = 0;
        boolean z2 = gj2Var != null;
        f31 f31Var = gj2Var != null ? new f31(new boolean[]{false}, gj2Var, (byte) 3) : null;
        if (i > 1) {
            i6 = 2;
            W2 = i2 <= 1 ? cn.W2(uo6.G(i, "FwdMessageToManyChats", new Object[0])) : cn.W2(uo6.G(i, "FwdMessagesToManyChats", new Object[0]));
            b51Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == yuc.h(yuc.w0).n) {
            byte b2 = 15;
            if (i2 <= 1) {
                W2 = cn.R2(uo6.M0(2131750378, null), -1, 2, z ? new wd((byte) 16) : new wd(b2), null);
            } else {
                W2 = cn.R2(uo6.M0(2131750371, null), -1, 2, new wd(b2), null);
            }
            b51Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            gj2 gj2Var2 = new gj2((Object) f31Var, (Object) eVar, j, (byte) 12);
            boolean y = im3.y(j);
            int i7 = yuc.w0;
            if (y) {
                TLRPC.Chat O0 = cq7.w1(i7).O0(Long.valueOf(-j));
                W2 = i2 <= 1 ? eVar != null ? cn.R2(uo6.a0(null, null, 2131750382, O0.title), -1, 2, gj2Var2, null) : cn.W2(uo6.a0(null, null, 2131750382, O0.title)) : eVar != null ? cn.R2(uo6.a0(null, null, 2131750375, O0.title), -1, 2, gj2Var2, null) : cn.W2(uo6.a0(null, null, 2131750375, O0.title));
            } else {
                TLRPC.User b22 = cq7.w1(i7).b2(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750376 : 2131750377;
                    W2 = eVar != null ? cn.R2(uo6.a0(null, null, i8, lvc.k(b22, true)), -1, 2, gj2Var2, null) : cn.W2(uo6.a0(null, null, i8, lvc.k(b22, true)));
                } else {
                    int i9 = z2 ? 2131750369 : 2131750370;
                    W2 = eVar != null ? cn.R2(uo6.a0(null, null, i9, lvc.k(b22, true)), -1, 2, gj2Var2, null) : cn.W2(uo6.a0(null, null, i9, lvc.k(b22, true)));
                }
            }
            b51Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        b51Var2.b.setText(W2);
        if (z2) {
            s51 s51Var = new s51(eVar != null ? eVar.getResourceProvider() : null, b51Var2.getContext(), true, true);
            s51Var.b = null;
            s51Var.c = f31Var;
            b51Var2.setButton(s51Var);
        }
        b51Var2.postDelayed(new v51(b51Var2, b), 300L);
        if (frameLayout != null) {
            g = u51.f(frameLayout, b51Var2, i5);
        } else {
            if (eVar == null) {
                qe8.d();
                return null;
            }
            g = u51.g(eVar, b51Var2, i5);
        }
        if (b51Var2 instanceof f51) {
            b51Var2.b.setSingleLine(false);
            b51Var2.b.setMaxLines(i6);
            ((f51) b51Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static u51 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder W2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        b51 b51Var = new b51(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            W2 = cn.W2(uo6.a0("InvLinkToChats", null, 2131748829, uo6.G(i, "Chats", new Object[0])));
            b51Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == yuc.h(yuc.w0).n) {
                spannableStringBuilder = cn.W2(uo6.M0(2131748827, null));
                b51Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                b51Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    b51Var.postDelayed(new v51(b51Var, b), i4);
                }
                return u51.f(frameLayout, b51Var, 1500);
            }
            boolean y = im3.y(j);
            int i5 = yuc.w0;
            W2 = y ? cn.W2(uo6.a0("InvLinkToGroup", null, 2131748828, cq7.w1(i5).O0(Long.valueOf(-j)).title)) : cn.W2(uo6.a0("InvLinkToUser", null, 2131748826, lvc.k(cq7.w1(i5).b2(Long.valueOf(j)), true)));
            b51Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = W2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        b51Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return u51.f(frameLayout, b51Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static u51 z(e eVar, int i, int i2, z6c z6cVar) {
        String a0;
        boolean z;
        b51 b51Var = new b51(eVar.getParentActivity(), z6cVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = uo6.a0("NotificationsMutedForHint", null, 2131747465, uo6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = uo6.a0("NotificationsMutedForHint", null, 2131747465, uo6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = uo6.a0("NotificationsMutedForHint", null, 2131747465, uo6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = uo6.M0(2131747420, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        qe8.d();
                        return null;
                    }
                    a0 = uo6.a0("NotificationsMutedForHint", null, 2131747465, uo6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    b51Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    b51Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    b51Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                b51Var.b.setText(a0);
                return u51.g(eVar, b51Var, 1500);
            }
            a0 = uo6.M0(2131747464, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        b51Var.b.setText(a0);
        return u51.g(eVar, b51Var, 1500);
    }

    public final u51 E(z6c z6cVar) {
        b51 b51Var = new b51(X(), z6cVar);
        b51Var.h(R.raw.chats_infotip, new String[0]);
        b51Var.b.setText(uo6.M0(2131745784, null));
        return b(b51Var, 1500);
    }

    public final u51 G(int i, int i2, CharSequence charSequence) {
        b51 b51Var = new b51(X(), this.c);
        b51Var.g(i, 36, 36, new String[0]);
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
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(i2);
        b51Var.b.setText(charSequence);
        return b(b51Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final u51 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final u51 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        r51 r51Var = new r51(X(), this.c);
        r51Var.g(i, 36, 36, new String[0]);
        r51Var.b.setText(charSequence);
        r51Var.c.setText(charSequence2);
        return b(r51Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final u51 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        z6c z6cVar = this.c;
        b51 b51Var = new b51(X, z6cVar);
        if (i != 0) {
            b51Var.g(i, 36, 36, new String[0]);
        } else {
            b51Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) b51Var.b.getLayoutParams()).leftMargin = cn.M(16.0f);
        }
        b51Var.b.setTextSize(1, 14.0f);
        b51Var.b.setTextDirection(5);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        b51Var.b.setText(charSequence);
        s51 s51Var = new s51(z6cVar, X(), true, z);
        s51Var.e(str);
        s51Var.b = runnable;
        b51Var.setButton(s51Var);
        return b(b51Var, i2);
    }

    public final u51 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final u51 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        z6c z6cVar = this.c;
        r51 r51Var = new r51(X, z6cVar);
        r51Var.g(i, 36, 36, new String[0]);
        r51Var.b.setText(str);
        r51Var.c.setText(charSequence);
        s51 s51Var = new s51(z6cVar, X(), true);
        s51Var.e(str2);
        s51Var.b = runnable;
        r51Var.setButton(s51Var);
        return b(r51Var, 5000);
    }

    public final u51 M(Drawable drawable, CharSequence charSequence) {
        b51 b51Var = new b51(X(), this.c);
        yi9 yi9Var = b51Var.a;
        yi9Var.setImageDrawable(drawable);
        if (drawable instanceof wj8) {
            ((wj8) drawable).e(yi9Var);
        }
        b51Var.b.setText(charSequence);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(2);
        return b(b51Var, 2750);
    }

    public final u51 N(String str, String str2) {
        r51 r51Var = new r51(X(), this.c);
        r51Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) r51Var.d.getLayoutParams()).setMarginStart(cn.M(10.0f));
        r51Var.b.setText(str);
        r51Var.c.setText(str2);
        return b(r51Var, 5000);
    }

    public final u51 O(TLRPC.Document document, String str, String str2) {
        if (document == null) {
            return new r41();
        }
        q51 q51Var = new q51(X(), this.c);
        TLRPC.PhotoSize y = mk4.y(document.thumbs, cn.M(28.0f), true, null, false);
        tz5 c = tz5.c(mk4.y(document.thumbs, cn.M(28.0f), true, y, true), document);
        tz5 c2 = tz5.c(y, document);
        yg0 yg0Var = q51Var.a;
        yg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        yg0Var.getImageReceiver().p0(cn.M(5.0f));
        TextView textView = q51Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(cn.o());
        TextView textView2 = q51Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(q51Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final u51 P(int i, CharSequence charSequence) {
        b51 b51Var = new b51(X(), this.c);
        b51Var.g(i, 36, 36, new String[0]);
        b51Var.b.setText(charSequence);
        b51Var.b.setSingleLine(false);
        b51Var.b.setTextSize(1, 14.0f);
        b51Var.b.setMaxLines(4);
        return b(b51Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final u51 Q(int i, int i2, CharSequence charSequence) {
        b51 b51Var = new b51(X(), this.c);
        b51Var.g(i, i2, i2, new String[0]);
        b51Var.b.setText(charSequence);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(2);
        return b(b51Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final u51 R(TLRPC.Document document, SpannableStringBuilder spannableStringBuilder) {
        if (document == null) {
            return new r41();
        }
        q51 q51Var = new q51(X(), this.c);
        TLRPC.PhotoSize y = mk4.y(document.thumbs, cn.M(28.0f), true, null, false);
        tz5 c = tz5.c(mk4.y(document.thumbs, cn.M(28.0f), true, y, true), document);
        tz5 c2 = tz5.c(y, document);
        yg0 yg0Var = q51Var.a;
        yg0Var.h(0, 0L, c, c2, null, "28_28", "28_28", null);
        yg0Var.getImageReceiver().p0(cn.M(5.0f));
        TextView textView = q51Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        q51Var.c.setVisibility(8);
        return b(q51Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final u51 T(String str) {
        b51 b51Var = new b51(X(), null);
        b51Var.h(R.raw.contact_check, new String[0]);
        b51Var.b.setText(str);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(2);
        return b(b51Var, 1500);
    }

    public final u51 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        z6c z6cVar = this.c;
        b51 b51Var = new b51(X, z6cVar);
        b51Var.b.setText(str);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(2);
        b51Var.setTimer();
        s51 s51Var = new s51(z6cVar, X(), true, z);
        s51Var.e(uo6.M0(2131743334, null));
        s51Var.b = runnable;
        s51Var.c = runnable2;
        b51Var.setButton(s51Var);
        return b(b51Var, 5000);
    }

    public final u51 V(List list, CharSequence charSequence, CharSequence charSequence2, la7 la7Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        z6c z6cVar = this.c;
        t51 t51Var = new t51(z6cVar, X, z);
        df0 df0Var = t51Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    df0Var.setCount(i4);
                    df0Var.b(i, yuc.w0, tLObject);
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
        tj6 tj6Var = t51Var.b;
        if (charSequence2 != null) {
            tj6Var.setSingleLine(true);
            tj6Var.setMaxLines(1);
            tj6Var.setText(charSequence);
            tj6 tj6Var2 = t51Var.c;
            tj6Var2.setText(charSequence2);
            tj6Var2.setSingleLine(false);
            tj6Var2.setMaxLines(3);
            LinearLayout linearLayout = t51Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = cn.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += cn.M(f);
                }
                if (uo6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            tj6Var.setSingleLine(false);
            tj6Var.setMaxLines(4);
            tj6Var.setText(charSequence);
            if (tj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = cn.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    tj6Var.setTranslationY(-cn.M(1.0f));
                    M2 += cn.M(f);
                }
                if (uo6.a0) {
                    ((ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (la7Var != null) {
            s51 s51Var = new s51(z6cVar, X(), true);
            s51Var.e(uo6.M0(2131743334, null));
            s51Var.b = (Runnable) la7Var.b;
            s51Var.c = (Runnable) la7Var.c;
            t51Var.setButton(s51Var);
        }
        return b(t51Var, 5000);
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

    public final u51 Z(TLRPC.TL_error tL_error) {
        return !LaunchActivity.K1 ? new r41() : tL_error == null ? t(uo6.a0(null, null, 2131743328, new Object[0]), null) : t(W(tL_error.text), null);
    }

    public final u51 b(y41 y41Var, int i) {
        e eVar = this.a;
        return eVar != null ? u51.g(eVar, y41Var, i) : u51.f(this.b, y41Var, i);
    }

    public final u51 c(CharSequence charSequence) {
        if (X() == null) {
            return new r41();
        }
        b51 b51Var = new b51(X(), this.c);
        b51Var.h(R.raw.ic_admin, "Shield");
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        b51Var.b.setText(charSequence);
        return b(b51Var, 2750);
    }

    public final u51 e(boolean z) {
        String M0;
        b51 b51Var = new b51(X(), this.c);
        if (z) {
            b51Var.h(R.raw.ic_ban, "Hand");
            M0 = uo6.M0(2131743210, null);
        } else {
            b51Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = uo6.M0(2131743124, null);
        }
        b51Var.b.setText(cn.W2(M0));
        return b(b51Var, 1500);
    }

    public final u51 f(int i, Runnable runnable) {
        b51 b51Var = new b51(X(), null);
        b51Var.h(R.raw.caption_limit, new String[0]);
        String G = uo6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(cn.W2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new rm(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        b51Var.b.setText(valueOf);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        return b(b51Var, 5000);
    }

    public final void f0(String str, boolean z) {
        if (LaunchActivity.K1) {
            if (TextUtils.isEmpty(str)) {
                u51 t = t(uo6.a0(null, null, 2131743328, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                u51 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final u51 g(String str, ArrayList arrayList) {
        df0 df0Var;
        t51 t51Var = new t51(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            df0Var = t51Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                df0Var.setCount(i3);
                df0Var.b(i2, yuc.w0, tLObject);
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
        tj6 tj6Var = t51Var.b;
        tj6Var.setSingleLine(false);
        tj6Var.setMaxLines(2);
        tj6Var.setText(str);
        if (tj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = cn.M(74 - ((3 - i2) * 12));
            if (uo6.a0) {
                ((ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (uo6.a0) {
            df0Var.setTranslationX(cn.M(32 - ((i2 - 1) * 12)));
        }
        return b(t51Var, 5000);
    }

    public final void g0(TLRPC.TL_error tL_error, boolean z) {
        if (LaunchActivity.K1) {
            if (tL_error == null) {
                u51 t = t(uo6.a0(null, null, 2131743328, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (tL_error.code != 406) {
                u51 t2 = t(W(tL_error.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final u51 h(TLRPC.Document document, final int i, final cxc cxcVar) {
        do6 do6Var;
        TLRPC.InputStickerSet inputStickerSet;
        TLRPC.StickerSet stickerSet;
        CharSequence W2;
        final TLRPC.InputStickerSet m1 = qh7.m1(document);
        if (m1 == null) {
            return null;
        }
        final byte b = 1;
        TLRPC.TL_messages_stickerSet o0 = i57.e0(yuc.w0).o0(m1, true);
        final byte b2 = 0;
        if (o0 != null && (stickerSet = o0.set) != null) {
            if (i == 1) {
                W2 = cn.W2(uo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, stickerSet.title));
            } else {
                String str = stickerSet.title;
                W2 = i == 2 ? cn.W2(uo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str)) : cn.W2(uo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str));
            }
            return r(document, W2, uo6.M0(2131743009, null), new Runnable() { // from class: w51
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    TLRPC.InputStickerSet inputStickerSet2 = m1;
                    cxc cxcVar2 = cxcVar;
                    switch (b3) {
                        case 0:
                            cxcVar2.a(inputStickerSet2);
                            break;
                        default:
                            cxcVar2.a(inputStickerSet2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(cn.W2(uo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(cn.W2(uo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, "<{LOADING}>"))) : new SpannableStringBuilder(cn.W2(uo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        z6c z6cVar = this.c;
        if (indexOf >= 0) {
            do6Var = new do6(null, cn.M(100.0f), cn.M(2.0f), z6cVar);
            spannableStringBuilder.setSpan(do6Var, indexOf, indexOf + 11, 33);
            int i2 = d7c.qj;
            do6Var.a(mr2.p(d7c.u0(i2, z6cVar), 32), mr2.p(d7c.u0(i2, z6cVar), 72));
        } else {
            do6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = uo6.M0(2131743009, null);
        Runnable runnable = new Runnable() { // from class: w51
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                TLRPC.InputStickerSet inputStickerSet2 = m1;
                cxc cxcVar2 = cxcVar;
                switch (b3) {
                    case 0:
                        cxcVar2.a(inputStickerSet2);
                        break;
                    default:
                        cxcVar2.a(inputStickerSet2);
                        break;
                }
            }
        };
        Context X = X();
        z41 z41Var = new z41(X, z6cVar);
        tj6 tj6Var = new tj6(X, null);
        z41Var.d = tj6Var;
        tj6Var.setDisablePaddingsOffset(true);
        tj6Var.setSingleLine();
        tj6Var.setTypeface(Typeface.SANS_SERIF);
        tj6Var.setTextSize(1, 15.0f);
        tj6Var.setEllipsize(TextUtils.TruncateAt.END);
        tj6Var.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        z41Var.b.setVisibility(8);
        z41Var.addView(tj6Var, eff.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = d7c.qj;
        z41Var.setTextColor(z41Var.getThemedColor(i3));
        if (qh7.N4(document)) {
            inputStickerSet = m1;
            f8c.s(z41Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            inputStickerSet = m1;
        }
        z41Var.i(document, new String[0]);
        z41Var.b.setTextSize(1, 14.0f);
        z41Var.b.setSingleLine(false);
        z41Var.b.setMaxLines(3);
        tj6Var.setText(spannableStringBuilder);
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setSingleLine(false);
        tj6Var.setMaxLines(3);
        s51 s51Var = new s51(z6cVar, X(), true);
        s51Var.e(M0);
        s51Var.b = runnable;
        z41Var.setButton(s51Var);
        final u51 b3 = b(z41Var, 2750);
        if (do6Var != null) {
            y41 y41Var = b3.e;
            if (y41Var instanceof z41) {
                do6Var.b = ((z41) y41Var).d;
            }
        }
        i57.e0(yuc.w0).n0(inputStickerSet, null, false, false, new cxc() { // from class: x51
            @Override // cxc
            public final void a(Object obj) {
                Object M02;
                TLRPC.StickerSet stickerSet2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                byte b4 = 2;
                if (tL_messages_stickerSet == null || (stickerSet2 = tL_messages_stickerSet.set) == null) {
                    M02 = uo6.M0(2131754428, null);
                } else {
                    String str2 = stickerSet2.title;
                    byte b5 = i;
                    M02 = b5 == 1 ? cn.W2(uo6.a0("TopicContainsEmojiPackSingle", null, 2131743473, str2)) : b5 == 2 ? cn.W2(uo6.a0("StoryContainsEmojiPackSingle", null, 2131744149, str2)) : cn.W2(uo6.a0("MessageContainsEmojiPackSingle", null, 2131748235, str2));
                }
                cn.h3(new f31(b3, M02, b4), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (yuc.h(yuc.w0).p() && (eVar = this.a) != null) {
            f51 f51Var = new f51(i, eVar);
            if (j == yuc.h(yuc.w0).n) {
                byte b = 15;
                SpannableStringBuilder R2 = i <= 1 ? cn.R2(uo6.M0(2131750378, null), -1, 2, new wd(b), null) : cn.R2(uo6.M0(2131750371, null), -1, 2, new wd(b), null);
                f51Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                f51Var.b.setText(R2);
                f51Var.b.setSingleLine(false);
                f51Var.b.setMaxLines(2);
                u51 b2 = b(f51Var, 3500);
                f51Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final u51 i(String str) {
        if (!cn.G3()) {
            return new r41();
        }
        b51 b51Var = new b51(X(), null);
        b51Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        b51Var.b.setText(str);
        return b(b51Var, 1500);
    }

    public final u51 k(boolean z) {
        if (!cn.G3()) {
            return new r41();
        }
        z6c z6cVar = this.c;
        if (!z) {
            b51 b51Var = new b51(X(), z6cVar);
            b51Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            b51Var.b.setText(uo6.M0(2131748560, null));
            return b(b51Var, 1500);
        }
        r51 r51Var = new r51(X(), z6cVar);
        r51Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        r51Var.b.setText(uo6.M0(2131748560, null));
        r51Var.c.setText(uo6.M0(2131748558, null));
        return b(r51Var, 2750);
    }

    public final u51 m(a61 a61Var, int i, int i2, int i3, z6c z6cVar) {
        b51 b51Var = (i2 == 0 || i3 == 0) ? new b51(X(), z6cVar) : new b51(i2, i3, z6cVar, X());
        z51 z51Var = a61Var.d;
        b51Var.h(z51Var.a, z51Var.b);
        TextView textView = b51Var.b;
        boolean z = a61Var.c;
        String str = a61Var.a;
        textView.setText(cn.R2(z ? uo6.G(i, str, new Object[0]) : uo6.M0(a61Var.b, str), -1, 0, new wd((byte) 14), null));
        byte b = a61Var.d.c;
        if (b != 0) {
            b51Var.setIconPaddingBottom(b);
        }
        return b(b51Var, 1500);
    }

    public final u51 n(a61 a61Var, int i, z6c z6cVar) {
        return m(a61Var, i, 0, 0, z6cVar);
    }

    public final u51 o(a61 a61Var, z6c z6cVar) {
        return m(a61Var, 1, 0, 0, z6cVar);
    }

    public final u51 p(long j, String str, String str2) {
        Context X = X();
        z6c z6cVar = this.c;
        p51 p51Var = new p51(X, z6cVar);
        rn rnVar = new rn(1, yuc.w0, j);
        yg0 yg0Var = p51Var.a;
        yg0Var.setAnimatedEmojiDrawable(rnVar);
        yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.A6, z6cVar), PorterDuff.Mode.SRC_IN));
        p51Var.b.setText(str);
        p51Var.c.setText(str2);
        return b(p51Var, 2750);
    }

    public final u51 q(TLRPC.Document document, CharSequence charSequence) {
        b51 b51Var = new b51(X(), this.c);
        if (qh7.N4(document)) {
            f8c.s(b51Var.a, d7c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        b51Var.i(document, new String[0]);
        b51Var.b.setText(charSequence);
        b51Var.b.setTextSize(1, 14.0f);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        return b(b51Var, 2750);
    }

    public final u51 r(TLRPC.Document document, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        z6c z6cVar = this.c;
        b51 b51Var = new b51(X, z6cVar);
        boolean N4 = qh7.N4(document);
        yi9 yi9Var = b51Var.a;
        if (N4) {
            f8c.s(yi9Var, d7c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        b51Var.i(document, new String[0]);
        if (yi9Var.getImageReceiver() != null) {
            yi9Var.getImageReceiver().p0(cn.M(4.0f));
        }
        b51Var.b.setText(charSequence);
        b51Var.b.setTextSize(1, 14.0f);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(3);
        s51 s51Var = new s51(z6cVar, X(), true);
        s51Var.e(str);
        s51Var.b = runnable;
        b51Var.setButton(s51Var);
        return b(b51Var, 2750);
    }

    public final u51 s(TLRPC.Document document, String str, CharSequence charSequence) {
        r51 r51Var = new r51(X(), this.c);
        boolean N4 = qh7.N4(document);
        yi9 yi9Var = r51Var.a;
        if (N4) {
            f8c.s(yi9Var, d7c.qj, null, PorterDuff.Mode.SRC_IN);
        }
        yi9Var.setAutoRepeat(true);
        yi9Var.g(36, 36, document);
        r51Var.b.setText(str);
        r51Var.c.setText(charSequence);
        return b(r51Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final u51 t(CharSequence charSequence, z6c z6cVar) {
        b51 b51Var = new b51(X(), z6cVar);
        b51Var.h(R.raw.chats_infotip, new String[0]);
        b51Var.b.setText(charSequence);
        b51Var.b.setSingleLine(false);
        b51Var.b.setMaxLines(2);
        return b(b51Var, 1500);
    }

    public final u51 u(String str, String str2, z6c z6cVar) {
        r51 r51Var = new r51(X(), z6cVar);
        r51Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        r51Var.b.setText(str);
        r51Var.c.setText(str2);
        return b(r51Var, 1500);
    }

    public final u51 w(int i, CharSequence charSequence) {
        Context X = X();
        z6c z6cVar = this.c;
        b51 b51Var = new b51(X, z6cVar);
        b51Var.setBackground(d7c.u0(d7c.oj, z6cVar), 12);
        b51Var.a.setImageResource(i);
        b51Var.b.setText(charSequence);
        b51Var.b.setSingleLine(false);
        b51Var.b.setLines(2);
        b51Var.b.setMaxLines(4);
        TextView textView = b51Var.b;
        textView.setMaxWidth(ss5.a(textView.getText(), b51Var.b.getPaint()));
        b51Var.b.setLineSpacing(cn.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) b51Var.b.getLayoutParams()).rightMargin = cn.M(12.0f);
        b51Var.setWrapWidth();
        return b(b51Var, 5000);
    }

    public final u51 y(int i, TLRPC.Document document, cv cvVar) {
        Context X = X();
        z6c z6cVar = this.c;
        b51 b51Var = new b51(X, z6cVar);
        b51Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        b51Var.removeView(b51Var.b);
        bo boVar = new bo(b51Var.getContext());
        b51Var.b = boVar;
        boVar.setTypeface(Typeface.SANS_SERIF);
        b51Var.b.setTextSize(1, 15.0f);
        b51Var.b.setEllipsize(TextUtils.TruncateAt.END);
        b51Var.b.setPadding(0, 0, 0, cn.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(cn.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new co(document, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        b51Var.b.setText(new SpannableStringBuilder(i > 1 ? uo6.G(i, "SavedTagMessagesTagged", new Object[0]) : uo6.M0(2131745440, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (cvVar != null) {
            s51 s51Var = new s51(z6cVar, X(), true);
            s51Var.e(uo6.M0(2131743009, null));
            s51Var.b = cvVar;
            b51Var.setButton(s51Var);
        }
        b51Var.setTextColor(d7c.u0(d7c.qj, z6cVar));
        b51Var.addView(b51Var.b, eff.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(b51Var, 2750);
    }

    public b61(FrameLayout frameLayout, z6c z6cVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = z6cVar;
    }
}
