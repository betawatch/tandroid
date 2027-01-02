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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d41 {
    public final e a;
    public final FrameLayout b;
    public final ave c;

    public d41(e eVar) {
        if (eVar == null || eVar.getLastStoryViewer() == null || !eVar.getLastStoryViewer().w()) {
            this.a = eVar;
            this.b = null;
            this.c = eVar != null ? eVar.getResourceProvider() : null;
        } else {
            this.a = null;
            f98 currentPeerView = eVar.getLastStoryViewer().r0.getCurrentPeerView();
            this.b = currentPeerView != null ? currentPeerView.G0 : null;
            this.c = eVar.getLastStoryViewer().H;
        }
    }

    public static w31 A(e eVar, boolean z, ave aveVar) {
        return z(eVar, z ? 3 : 4, 0, aveVar);
    }

    public static w31 B(e eVar, boolean z, er6 er6Var, rm1 rm1Var, ave aveVar) {
        String str;
        int i;
        int i2;
        e31 e31Var = new e31(eVar.getParentActivity(), aveVar);
        e31Var.g(z ? R.raw.ic_pin : R.raw.ic_unpin, 28, 28, "Pin", "Line");
        TextView textView = e31Var.b;
        if (z) {
            str = "MessagePinnedHint";
            i = 2131748150;
        } else {
            str = "MessageUnpinnedHint";
            i = 2131748067;
        }
        textView.setText(md6.M0(i, str));
        if (z) {
            i2 = 1500;
        } else {
            u31 u31Var = new u31(aveVar, eVar.getParentActivity(), true);
            u31Var.b = er6Var;
            u31Var.c = rm1Var;
            e31Var.setButton(u31Var);
            i2 = 5000;
        }
        return w31.g(eVar, e31Var, i2);
    }

    public static w31 C(String str, e eVar) {
        e31 e31Var = new e31(eVar.getParentActivity(), eVar.getResourceProvider());
        e31Var.h(R.raw.ic_admin, "Shield");
        s98.p("UserSetAsAdminHint", null, 2131743031, new Object[]{str}, e31Var.b);
        return w31.g(eVar, e31Var, 1500);
    }

    public static w31 D(e eVar, w8d w8dVar, String str) {
        e31 e31Var = new e31(eVar.getParentActivity(), eVar.getResourceProvider());
        e31Var.h(R.raw.ic_ban, "Hand");
        s98.p("UserRemovedFromChatHint", null, 2131743082, new Object[]{w8dVar.deleted ? md6.a0("HiddenName", null, 2131748970, new Object[0]) : w8dVar.first_name, str}, e31Var.b);
        return w31.g(eVar, e31Var, 1500);
    }

    public static w31 F(FrameLayout frameLayout, boolean z) {
        return new d41(frameLayout, null).m(z ? c41.h : c41.e, 1, -115203550, -1, null);
    }

    public static w31 S(int i, ave aveVar, e eVar) {
        String M0;
        e31 e31Var = new e31(eVar.getParentActivity(), aveVar);
        boolean z = true;
        if (i == 0) {
            M0 = md6.M0(2131744765, null);
        } else {
            if (i != 1) {
                r28.d();
                return null;
            }
            M0 = md6.M0(2131744767, null);
            z = false;
        }
        if (z) {
            e31Var.h(R.raw.sound_on, new String[0]);
        } else {
            e31Var.h(R.raw.sound_off, new String[0]);
        }
        e31Var.b.setText(M0);
        return w31.g(eVar, e31Var, 1500);
    }

    public static String W(String str) {
        return "STARGIFT_ALREADY_TRANSFERRED".equals(str) ? md6.M0(2131749615, null) : ("COLLECTIBLE_INVALID".equals(str) || "COLLECTIBLE_NOT_FOUND".equals(str)) ? md6.M0(2131750437, null) : md6.a0(null, null, 2131743229, str);
    }

    public static d41 Y() {
        e T = LaunchActivity.T();
        if (T == null) {
            return new d41(r21.a(a.b), null);
        }
        Dialog dialog = T.visibleDialog;
        return dialog instanceof ny0 ? new d41(((ny0) dialog).c, T.getResourceProvider()) : dialog instanceof sz ? new d41(((sz) dialog).b, T.getResourceProvider()) : b0(T);
    }

    public static boolean a(e eVar) {
        return (eVar == null || eVar.getParentActivity() == null || eVar.getLayoutContainer() == null) ? false : true;
    }

    public static d41 a0(FrameLayout frameLayout, ave aveVar) {
        return new d41(frameLayout, aveVar);
    }

    public static d41 b0(e eVar) {
        return eVar == null ? Y() : new d41(eVar);
    }

    public static void c0(bvb bvbVar) {
        if (LaunchActivity.K1) {
            if (bvbVar == null || bvbVar.code != 406) {
                Y().t(W(bvbVar.text), null).j();
            }
        }
    }

    public static w31 d(e eVar, boolean z) {
        String M0;
        e31 e31Var = new e31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (z) {
            e31Var.h(R.raw.ic_ban, "Hand");
            M0 = md6.M0(2131743112, null);
        } else {
            e31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = md6.M0(2131743026, null);
        }
        e31Var.b.setText(pm.X2(M0));
        return w31.g(eVar, e31Var, 1500);
    }

    public static void d0(String str) {
        if (LaunchActivity.K1) {
            Y().t(W(str), null).j();
        }
    }

    public static void e0(String str, FrameLayout frameLayout, ave aveVar) {
        if (LaunchActivity.K1) {
            if (frameLayout == null) {
                d0(str);
                return;
            }
            w31 t = new d41(frameLayout, aveVar).t(W(str), null);
            t.s = false;
            t.j();
        }
    }

    public static w31 j(e eVar) {
        return b0(eVar).k(false);
    }

    public static w31 l(String str, e eVar, boolean z) {
        String M0;
        e31 e31Var = new e31(eVar.getParentActivity(), eVar.getResourceProvider());
        if (str != null) {
            M0 = md6.a0(null, null, z ? 2131751335 : 2131751333, str);
        } else {
            M0 = md6.M0(z ? 2131751336 : 2131751334, null);
        }
        e31Var.b.setText(pm.X2(M0));
        e31Var.h((z || str != null) ? R.raw.e_hand_2 : R.raw.contact_check, new String[0]);
        return w31.g(eVar, e31Var, 5000);
    }

    public static w31 v(Context context, e eVar, FrameLayout frameLayout, int i, long j, int i2, int i3, int i4, int i5, boolean z, ge2 ge2Var) {
        e31 e31Var;
        int i6;
        SpannableStringBuilder X2;
        w31 g;
        if (!yhf.h(yhf.w0).p() || eVar == null || i > 1 || j != yhf.h(yhf.w0).n || z) {
            e31Var = new e31(i3, i4, eVar != null ? eVar.getResourceProvider() : null, context);
        } else {
            e31Var = new h31(i2, eVar);
        }
        e31 e31Var2 = e31Var;
        byte b = 0;
        boolean z2 = ge2Var != null;
        k11 k11Var = ge2Var != null ? new k11(new boolean[]{false}, ge2Var, (byte) 3) : null;
        if (i > 1) {
            i6 = 2;
            X2 = i2 <= 1 ? pm.X2(md6.G(i, "FwdMessageToManyChats", new Object[0])) : pm.X2(md6.G(i, "FwdMessagesToManyChats", new Object[0]));
            e31Var2.g(R.raw.forward, 30, 30, new String[0]);
        } else if (j == yhf.h(yhf.w0).n) {
            byte b2 = 15;
            if (i2 <= 1) {
                X2 = pm.S2(md6.M0(2131750378, null), -1, 2, z ? new ud((byte) 16) : new ud(b2), null);
            } else {
                X2 = pm.S2(md6.M0(2131750371, null), -1, 2, new ud(b2), null);
            }
            e31Var2.g(R.raw.saved_messages, 30, 30, new String[0]);
            i6 = 2;
        } else {
            i6 = 2;
            ge2 ge2Var2 = new ge2((Object) k11Var, (Object) eVar, j, (byte) 12);
            boolean y = pth.y(j);
            int i7 = yhf.w0;
            if (y) {
                jlb O0 = rd7.w1(i7).O0(Long.valueOf(-j));
                X2 = i2 <= 1 ? eVar != null ? pm.S2(md6.a0(null, null, 2131750382, O0.title), -1, 2, ge2Var2, null) : pm.X2(md6.a0(null, null, 2131750382, O0.title)) : eVar != null ? pm.S2(md6.a0(null, null, 2131750375, O0.title), -1, 2, ge2Var2, null) : pm.X2(md6.a0(null, null, 2131750375, O0.title));
            } else {
                w8d b22 = rd7.w1(i7).b2(Long.valueOf(j));
                if (i2 <= 1) {
                    int i8 = z2 ? 2131750376 : 2131750377;
                    X2 = eVar != null ? pm.S2(md6.a0(null, null, i8, hif.k(b22, true)), -1, 2, ge2Var2, null) : pm.X2(md6.a0(null, null, i8, hif.k(b22, true)));
                } else {
                    int i9 = z2 ? 2131750369 : 2131750370;
                    X2 = eVar != null ? pm.S2(md6.a0(null, null, i9, hif.k(b22, true)), -1, 2, ge2Var2, null) : pm.X2(md6.a0(null, null, i9, hif.k(b22, true)));
                }
            }
            e31Var2.g(R.raw.forward, 30, 30, new String[0]);
        }
        e31Var2.b.setText(X2);
        if (z2) {
            u31 u31Var = new u31(eVar != null ? eVar.getResourceProvider() : null, e31Var2.getContext(), true, true);
            u31Var.b = null;
            u31Var.c = k11Var;
            e31Var2.setButton(u31Var);
        }
        e31Var2.postDelayed(new x31(e31Var2, b), 300L);
        if (frameLayout != null) {
            g = w31.f(frameLayout, e31Var2, i5);
        } else {
            if (eVar == null) {
                r28.d();
                return null;
            }
            g = w31.g(eVar, e31Var2, i5);
        }
        if (e31Var2 instanceof h31) {
            e31Var2.b.setSingleLine(false);
            e31Var2.b.setMaxLines(i6);
            ((h31) e31Var2).setBulletin(g);
            g.s = false;
        }
        return g;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w31 x(Activity activity, FrameLayout frameLayout, int i, long j, int i2, int i3) {
        SpannableStringBuilder X2;
        int i4;
        SpannableStringBuilder spannableStringBuilder;
        e31 e31Var = new e31(i2, i3, null, activity);
        byte b = 1;
        if (i > 1) {
            X2 = pm.X2(md6.a0("InvLinkToChats", null, 2131748829, md6.G(i, "Chats", new Object[0])));
            e31Var.g(R.raw.forward, 30, 30, new String[0]);
        } else {
            if (j == yhf.h(yhf.w0).n) {
                spannableStringBuilder = pm.X2(md6.M0(2131748827, null));
                e31Var.g(R.raw.saved_messages, 30, 30, new String[0]);
                i4 = -1;
                e31Var.b.setText(spannableStringBuilder);
                if (i4 > 0) {
                    e31Var.postDelayed(new x31(e31Var, b), i4);
                }
                return w31.f(frameLayout, e31Var, 1500);
            }
            boolean y = pth.y(j);
            int i5 = yhf.w0;
            X2 = y ? pm.X2(md6.a0("InvLinkToGroup", null, 2131748828, rd7.w1(i5).O0(Long.valueOf(-j)).title)) : pm.X2(md6.a0("InvLinkToUser", null, 2131748826, hif.k(rd7.w1(i5).b2(Long.valueOf(j)), true)));
            e31Var.g(R.raw.forward, 30, 30, new String[0]);
        }
        SpannableStringBuilder spannableStringBuilder2 = X2;
        i4 = 300;
        spannableStringBuilder = spannableStringBuilder2;
        e31Var.b.setText(spannableStringBuilder);
        if (i4 > 0) {
        }
        return w31.f(frameLayout, e31Var, 1500);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w31 z(e eVar, int i, int i2, ave aveVar) {
        String a0;
        boolean z;
        e31 e31Var = new e31(eVar.getParentActivity(), aveVar);
        boolean z2 = true;
        if (i == 0) {
            a0 = md6.a0("NotificationsMutedForHint", null, 2131747432, md6.G(1, "Hours", new Object[0]));
        } else if (i == 1) {
            a0 = md6.a0("NotificationsMutedForHint", null, 2131747432, md6.G(8, "Hours", new Object[0]));
        } else if (i == 2) {
            a0 = md6.a0("NotificationsMutedForHint", null, 2131747432, md6.G(2, "Days", new Object[0]));
        } else {
            if (i != 3) {
                if (i == 4) {
                    a0 = md6.M0(2131747387, null);
                    z = false;
                    z2 = false;
                } else {
                    if (i != 5) {
                        r28.d();
                        return null;
                    }
                    a0 = md6.a0("NotificationsMutedForHint", null, 2131747432, md6.c0(i2));
                    z = true;
                }
                if (!z2) {
                    e31Var.h(R.raw.mute_for, new String[0]);
                } else if (z) {
                    e31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
                } else {
                    e31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
                }
                e31Var.b.setText(a0);
                return w31.g(eVar, e31Var, 1500);
            }
            a0 = md6.M0(2131747431, null);
        }
        z = true;
        z2 = false;
        if (!z2) {
        }
        e31Var.b.setText(a0);
        return w31.g(eVar, e31Var, 1500);
    }

    public final w31 E(ave aveVar) {
        e31 e31Var = new e31(X(), aveVar);
        e31Var.h(R.raw.chats_infotip, new String[0]);
        e31Var.b.setText(md6.M0(2131745751, null));
        return b(e31Var, 1500);
    }

    public final w31 G(int i, int i2, CharSequence charSequence) {
        e31 e31Var = new e31(X(), this.c);
        e31Var.g(i, 36, 36, new String[0]);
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
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(i2);
        e31Var.b.setText(charSequence);
        return b(e31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final w31 H(int i, CharSequence charSequence) {
        return Q(i, 36, charSequence);
    }

    public final w31 I(int i, CharSequence charSequence, CharSequence charSequence2) {
        t31 t31Var = new t31(X(), this.c);
        t31Var.g(i, 36, 36, new String[0]);
        t31Var.b.setText(charSequence);
        t31Var.c.setText(charSequence2);
        return b(t31Var, charSequence2.length() + charSequence.length() < 20 ? 1500 : 2750);
    }

    public final w31 J(int i, CharSequence charSequence, String str, int i2, boolean z, Runnable runnable) {
        Context X = X();
        ave aveVar = this.c;
        e31 e31Var = new e31(X, aveVar);
        if (i != 0) {
            e31Var.g(i, 36, 36, new String[0]);
        } else {
            e31Var.a.setVisibility(4);
            ((ViewGroup.MarginLayoutParams) e31Var.b.getLayoutParams()).leftMargin = pm.M(16.0f);
        }
        e31Var.b.setTextSize(1, 14.0f);
        e31Var.b.setTextDirection(5);
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(3);
        e31Var.b.setText(charSequence);
        u31 u31Var = new u31(aveVar, X(), true, z);
        u31Var.e(str);
        u31Var.b = runnable;
        e31Var.setButton(u31Var);
        return b(e31Var, i2);
    }

    public final w31 K(int i, CharSequence charSequence, String str, Runnable runnable) {
        return J(i, charSequence, str, charSequence.length() < 20 ? 1500 : 2750, false, runnable);
    }

    public final w31 L(int i, String str, CharSequence charSequence, String str2, Runnable runnable) {
        Context X = X();
        ave aveVar = this.c;
        t31 t31Var = new t31(X, aveVar);
        t31Var.g(i, 36, 36, new String[0]);
        t31Var.b.setText(str);
        t31Var.c.setText(charSequence);
        u31 u31Var = new u31(aveVar, X(), true);
        u31Var.e(str2);
        u31Var.b = runnable;
        t31Var.setButton(u31Var);
        return b(t31Var, 5000);
    }

    public final w31 M(dsb dsbVar, String str, String str2) {
        if (dsbVar == null) {
            return new v21();
        }
        s31 s31Var = new s31(X(), this.c);
        qnc y = sc4.y(dsbVar.thumbs, pm.M(28.0f), true, null, false);
        vo5 c = vo5.c(sc4.y(dsbVar.thumbs, pm.M(28.0f), true, y, true), dsbVar);
        vo5 c2 = vo5.c(y, dsbVar);
        vf0 vf0Var = s31Var.a;
        vf0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        vf0Var.getImageReceiver().o0(pm.M(5.0f));
        TextView textView = s31Var.b;
        textView.setText(str);
        textView.setSingleLine(true);
        textView.setTextSize(1, 15.0f);
        textView.setMaxLines(1);
        textView.setTypeface(pm.o());
        TextView textView2 = s31Var.c;
        textView2.setText(str2);
        textView2.setSingleLine(false);
        textView2.setMaxLines(5);
        return b(s31Var, str2.length() < 20 ? 1500 : 2750);
    }

    public final w31 N(Drawable drawable, CharSequence charSequence) {
        e31 e31Var = new e31(X(), this.c);
        p39 p39Var = e31Var.a;
        p39Var.setImageDrawable(drawable);
        if (drawable instanceof w68) {
            ((w68) drawable).e(p39Var);
        }
        e31Var.b.setText(charSequence);
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(2);
        return b(e31Var, 2750);
    }

    public final w31 O(String str, String str2) {
        t31 t31Var = new t31(X(), this.c);
        t31Var.a.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) t31Var.d.getLayoutParams()).setMarginStart(pm.M(10.0f));
        t31Var.b.setText(str);
        t31Var.c.setText(str2);
        return b(t31Var, 5000);
    }

    public final w31 P(int i, CharSequence charSequence) {
        e31 e31Var = new e31(X(), this.c);
        e31Var.g(i, 36, 36, new String[0]);
        e31Var.b.setText(charSequence);
        e31Var.b.setSingleLine(false);
        e31Var.b.setTextSize(1, 14.0f);
        e31Var.b.setMaxLines(4);
        return b(e31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final w31 Q(int i, int i2, CharSequence charSequence) {
        e31 e31Var = new e31(X(), this.c);
        e31Var.g(i, i2, i2, new String[0]);
        e31Var.b.setText(charSequence);
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(2);
        return b(e31Var, charSequence.length() < 20 ? 1500 : 2750);
    }

    public final w31 R(dsb dsbVar, SpannableStringBuilder spannableStringBuilder) {
        if (dsbVar == null) {
            return new v21();
        }
        s31 s31Var = new s31(X(), this.c);
        qnc y = sc4.y(dsbVar.thumbs, pm.M(28.0f), true, null, false);
        vo5 c = vo5.c(sc4.y(dsbVar.thumbs, pm.M(28.0f), true, y, true), dsbVar);
        vo5 c2 = vo5.c(y, dsbVar);
        vf0 vf0Var = s31Var.a;
        vf0Var.i(0, 0L, c, c2, null, "28_28", "28_28", null);
        vf0Var.getImageReceiver().o0(pm.M(5.0f));
        TextView textView = s31Var.b;
        textView.setSingleLine(false);
        textView.setText(spannableStringBuilder);
        textView.setTextSize(1, 14.0f);
        textView.setMaxLines(3);
        textView.setTypeface(null);
        s31Var.c.setVisibility(8);
        return b(s31Var, spannableStringBuilder.length() < 20 ? 1500 : 2750);
    }

    public final w31 T(String str) {
        e31 e31Var = new e31(X(), null);
        e31Var.h(R.raw.contact_check, new String[0]);
        e31Var.b.setText(str);
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(2);
        return b(e31Var, 1500);
    }

    public final w31 U(String str, boolean z, Runnable runnable, Runnable runnable2) {
        Context X = X();
        ave aveVar = this.c;
        e31 e31Var = new e31(X, aveVar);
        e31Var.b.setText(str);
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(2);
        e31Var.setTimer();
        u31 u31Var = new u31(aveVar, X(), true, z);
        u31Var.e(md6.M0(2131743236, null));
        u31Var.b = runnable;
        u31Var.c = runnable2;
        e31Var.setButton(u31Var);
        return b(e31Var, 5000);
    }

    public final w31 V(List list, CharSequence charSequence, CharSequence charSequence2, xy6 xy6Var) {
        float f;
        int i;
        Context X = X();
        boolean z = charSequence2 != null;
        ave aveVar = this.c;
        v31 v31Var = new v31(aveVar, X, z);
        ce0 ce0Var = v31Var.a;
        if (list != null) {
            int i2 = 0;
            i = 0;
            for (int i3 = 3; i2 < list.size() && i < i3; i3 = 3) {
                TLObject tLObject = (TLObject) list.get(i2);
                if (tLObject != null) {
                    int i4 = i + 1;
                    ce0Var.setCount(i4);
                    ce0Var.b(i, yhf.w0, tLObject);
                    i = i4;
                }
                i2++;
            }
            f = 4.0f;
            if (list.size() == 1) {
                ce0Var.setTranslationX(pm.M(4.0f));
                ce0Var.setScaleX(1.2f);
                ce0Var.setScaleY(1.2f);
            } else {
                ce0Var.setScaleX(1.0f);
                ce0Var.setScaleY(1.0f);
            }
        } else {
            f = 4.0f;
            i = 0;
        }
        ce0Var.a(false);
        x76 x76Var = v31Var.b;
        if (charSequence2 != null) {
            x76Var.setSingleLine(true);
            x76Var.setMaxLines(1);
            x76Var.setText(charSequence);
            x76 x76Var2 = v31Var.c;
            x76Var2.setText(charSequence2);
            x76Var2.setSingleLine(false);
            x76Var2.setMaxLines(3);
            LinearLayout linearLayout = v31Var.d;
            if (linearLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M = pm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    M += pm.M(f);
                }
                if (md6.a0) {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).rightMargin = M;
                } else {
                    ((ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams()).leftMargin = M;
                }
            }
        } else {
            x76Var.setSingleLine(false);
            x76Var.setMaxLines(4);
            x76Var.setText(charSequence);
            if (x76Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                int M2 = pm.M(70 - ((3 - i) * 12));
                if (i == 1) {
                    x76Var.setTranslationY(-pm.M(1.0f));
                    M2 += pm.M(f);
                }
                if (md6.a0) {
                    ((ViewGroup.MarginLayoutParams) x76Var.getLayoutParams()).rightMargin = M2;
                } else {
                    ((ViewGroup.MarginLayoutParams) x76Var.getLayoutParams()).leftMargin = M2;
                }
            }
        }
        if (xy6Var != null) {
            u31 u31Var = new u31(aveVar, X(), true);
            u31Var.e(md6.M0(2131743236, null));
            u31Var.b = (Runnable) xy6Var.b;
            u31Var.c = (Runnable) xy6Var.c;
            v31Var.setButton(u31Var);
        }
        return b(v31Var, 5000);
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

    public final w31 Z(bvb bvbVar) {
        return !LaunchActivity.K1 ? new v21() : bvbVar == null ? t(md6.a0(null, null, 2131743230, new Object[0]), null) : t(W(bvbVar.text), null);
    }

    public final w31 b(c31 c31Var, int i) {
        e eVar = this.a;
        return eVar != null ? w31.g(eVar, c31Var, i) : w31.f(this.b, c31Var, i);
    }

    public final w31 c(CharSequence charSequence) {
        if (X() == null) {
            return new v21();
        }
        e31 e31Var = new e31(X(), this.c);
        e31Var.h(R.raw.ic_admin, "Shield");
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(3);
        e31Var.b.setText(charSequence);
        return b(e31Var, 2750);
    }

    public final w31 e(boolean z) {
        String M0;
        e31 e31Var = new e31(X(), this.c);
        if (z) {
            e31Var.h(R.raw.ic_ban, "Hand");
            M0 = md6.M0(2131743112, null);
        } else {
            e31Var.h(R.raw.ic_unban, "Main", "Finger 1", "Finger 2", "Finger 3", "Finger 4");
            M0 = md6.M0(2131743026, null);
        }
        e31Var.b.setText(pm.X2(M0));
        return b(e31Var, 1500);
    }

    public final w31 f(int i, Runnable runnable) {
        e31 e31Var = new e31(X(), null);
        e31Var.h(R.raw.caption_limit, new String[0]);
        String G = md6.G(i, "ChannelCaptionLimitPremiumPromo", new Object[0]);
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(pm.X2(G));
        int indexOf = G.indexOf(42);
        int i2 = indexOf + 1;
        int indexOf2 = G.indexOf(42, i2);
        valueOf.replace(indexOf, indexOf2 + 1, (CharSequence) G.substring(i2, indexOf2));
        valueOf.setSpan(new em(runnable, (byte) 2), indexOf, indexOf2 - 1, 33);
        e31Var.b.setText(valueOf);
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(3);
        return b(e31Var, 5000);
    }

    public final void f0(bvb bvbVar, boolean z) {
        if (LaunchActivity.K1) {
            if (bvbVar == null) {
                w31 t = t(md6.a0(null, null, 2131743230, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else if (bvbVar.code != 406) {
                w31 t2 = t(W(bvbVar.text), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final w31 g(String str, ArrayList arrayList) {
        ce0 ce0Var;
        v31 v31Var = new v31(this.c, X(), false);
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            ce0Var = v31Var.a;
            if (i >= size || i2 >= 3) {
                break;
            }
            TLObject tLObject = (TLObject) arrayList.get(i);
            if (tLObject != null) {
                int i3 = i2 + 1;
                ce0Var.setCount(i3);
                ce0Var.b(i2, yhf.w0, tLObject);
                i2 = i3;
            }
            i++;
        }
        if (arrayList.size() == 1) {
            ce0Var.setTranslationX(pm.M(4.0f));
            ce0Var.setScaleX(1.2f);
            ce0Var.setScaleY(1.2f);
        } else {
            ce0Var.setScaleX(1.0f);
            ce0Var.setScaleY(1.0f);
        }
        ce0Var.a(false);
        x76 x76Var = v31Var.b;
        x76Var.setSingleLine(false);
        x76Var.setMaxLines(2);
        x76Var.setText(str);
        if (x76Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = pm.M(74 - ((3 - i2) * 12));
            if (md6.a0) {
                ((ViewGroup.MarginLayoutParams) x76Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) x76Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (md6.a0) {
            ce0Var.setTranslationX(pm.M(32 - ((i2 - 1) * 12)));
        }
        return b(v31Var, 5000);
    }

    public final void g0(String str, boolean z) {
        if (LaunchActivity.K1) {
            if (TextUtils.isEmpty(str)) {
                w31 t = t(md6.a0(null, null, 2131743230, new Object[0]), null);
                t.s = false;
                t.k(z);
            } else {
                w31 t2 = t(W(str), null);
                t2.s = false;
                t2.k(z);
            }
        }
    }

    public final w31 h(dsb dsbVar, final int i, final xjf xjfVar) {
        hc6 hc6Var;
        a5c a5cVar;
        uzc uzcVar;
        CharSequence X2;
        final a5c n1 = n57.n1(dsbVar);
        if (n1 == null) {
            return null;
        }
        final byte b = 1;
        jpd o0 = ut6.e0(yhf.w0).o0(n1, true);
        final byte b2 = 0;
        if (o0 != null && (uzcVar = o0.set) != null) {
            if (i == 1) {
                X2 = pm.X2(md6.a0("TopicContainsEmojiPackSingle", null, 2131743375, uzcVar.title));
            } else {
                String str = uzcVar.title;
                X2 = i == 2 ? pm.X2(md6.a0("StoryContainsEmojiPackSingle", null, 2131744078, str)) : pm.X2(md6.a0("MessageContainsEmojiPackSingle", null, 2131748202, str));
            }
            return r(dsbVar, X2, md6.M0(2131742910, null), new Runnable() { // from class: y31
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    a5c a5cVar2 = n1;
                    xjf xjfVar2 = xjfVar;
                    switch (b3) {
                        case 0:
                            xjfVar2.a(a5cVar2);
                            break;
                        default:
                            xjfVar2.a(a5cVar2);
                            break;
                    }
                }
            });
        }
        SpannableStringBuilder spannableStringBuilder = i == 1 ? new SpannableStringBuilder(pm.X2(md6.a0("TopicContainsEmojiPackSingle", null, 2131743375, "<{LOADING}>"))) : i == 2 ? new SpannableStringBuilder(pm.X2(md6.a0("StoryContainsEmojiPackSingle", null, 2131744078, "<{LOADING}>"))) : new SpannableStringBuilder(pm.X2(md6.a0("MessageContainsEmojiPackSingle", null, 2131748202, "<{LOADING}>")));
        int indexOf = spannableStringBuilder.toString().indexOf("<{LOADING}>");
        ave aveVar = this.c;
        if (indexOf >= 0) {
            hc6Var = new hc6(null, pm.M(100.0f), pm.M(2.0f), aveVar);
            spannableStringBuilder.setSpan(hc6Var, indexOf, indexOf + 11, 33);
            int i2 = eve.qj;
            hc6Var.a(im2.p(eve.u0(i2, aveVar), 32), im2.p(eve.u0(i2, aveVar), 72));
        } else {
            hc6Var = null;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        String M0 = md6.M0(2131742910, null);
        Runnable runnable = new Runnable() { // from class: y31
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                a5c a5cVar2 = n1;
                xjf xjfVar2 = xjfVar;
                switch (b3) {
                    case 0:
                        xjfVar2.a(a5cVar2);
                        break;
                    default:
                        xjfVar2.a(a5cVar2);
                        break;
                }
            }
        };
        Context X = X();
        d31 d31Var = new d31(X, aveVar);
        x76 x76Var = new x76(X, null);
        d31Var.d = x76Var;
        x76Var.setDisablePaddingsOffset(true);
        x76Var.setSingleLine();
        x76Var.setTypeface(Typeface.SANS_SERIF);
        x76Var.setTextSize(1, 15.0f);
        x76Var.setEllipsize(TextUtils.TruncateAt.END);
        x76Var.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        d31Var.b.setVisibility(8);
        d31Var.addView(x76Var, f2i.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 8.0f, 0.0f));
        int i3 = eve.qj;
        d31Var.setTextColor(d31Var.getThemedColor(i3));
        if (n57.P4(dsbVar)) {
            a5cVar = n1;
            fwe.s(d31Var.a, i3, null, PorterDuff.Mode.SRC_IN);
        } else {
            a5cVar = n1;
        }
        d31Var.i(dsbVar, new String[0]);
        d31Var.b.setTextSize(1, 14.0f);
        d31Var.b.setSingleLine(false);
        d31Var.b.setMaxLines(3);
        x76Var.setText(spannableStringBuilder);
        x76Var.setTextSize(1, 14.0f);
        x76Var.setSingleLine(false);
        x76Var.setMaxLines(3);
        u31 u31Var = new u31(aveVar, X(), true);
        u31Var.e(M0);
        u31Var.b = runnable;
        d31Var.setButton(u31Var);
        final w31 b3 = b(d31Var, 2750);
        if (hc6Var != null) {
            c31 c31Var = b3.e;
            if (c31Var instanceof d31) {
                hc6Var.b = ((d31) c31Var).d;
            }
        }
        ut6.e0(yhf.w0).n0(a5cVar, null, false, false, new xjf() { // from class: z31
            @Override // xjf
            public final void a(Object obj) {
                Object M02;
                uzc uzcVar2;
                jpd jpdVar = (jpd) obj;
                byte b4 = 2;
                if (jpdVar == null || (uzcVar2 = jpdVar.set) == null) {
                    M02 = md6.M0(2131754428, null);
                } else {
                    String str2 = uzcVar2.title;
                    byte b5 = i;
                    M02 = b5 == 1 ? pm.X2(md6.a0("TopicContainsEmojiPackSingle", null, 2131743375, str2)) : b5 == 2 ? pm.X2(md6.a0("StoryContainsEmojiPackSingle", null, 2131744078, str2)) : pm.X2(md6.a0("MessageContainsEmojiPackSingle", null, 2131748202, str2));
                }
                pm.i3(new k11(b3, M02, b4), Math.max(1L, 750 - (System.currentTimeMillis() - currentTimeMillis)));
            }
        });
        return b3;
    }

    public final boolean h0(int i, long j) {
        e eVar;
        if (yhf.h(yhf.w0).p() && (eVar = this.a) != null) {
            h31 h31Var = new h31(i, eVar);
            if (j == yhf.h(yhf.w0).n) {
                byte b = 15;
                SpannableStringBuilder S2 = i <= 1 ? pm.S2(md6.M0(2131750378, null), -1, 2, new ud(b), null) : pm.S2(md6.M0(2131750371, null), -1, 2, new ud(b), null);
                h31Var.g(R.raw.saved_messages, 36, 36, new String[0]);
                h31Var.b.setText(S2);
                h31Var.b.setSingleLine(false);
                h31Var.b.setMaxLines(2);
                w31 b2 = b(h31Var, 3500);
                h31Var.setBulletin(b2);
                b2.s = false;
                b2.k(true);
                return true;
            }
        }
        return false;
    }

    public final w31 i(String str) {
        if (!pm.H3()) {
            return new v21();
        }
        e31 e31Var = new e31(X(), null);
        e31Var.g(R.raw.copy, 36, 36, "NULL ROTATION", "Back", "Front");
        e31Var.b.setText(str);
        return b(e31Var, 1500);
    }

    public final w31 k(boolean z) {
        if (!pm.H3()) {
            return new v21();
        }
        ave aveVar = this.c;
        if (!z) {
            e31 e31Var = new e31(X(), aveVar);
            e31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
            e31Var.b.setText(md6.M0(2131748557, null));
            return b(e31Var, 1500);
        }
        t31 t31Var = new t31(X(), aveVar);
        t31Var.g(R.raw.voip_invite, 36, 36, "Wibe", "Circle");
        t31Var.b.setText(md6.M0(2131748557, null));
        t31Var.c.setText(md6.M0(2131748555, null));
        return b(t31Var, 2750);
    }

    public final w31 m(c41 c41Var, int i, int i2, int i3, ave aveVar) {
        e31 e31Var = (i2 == 0 || i3 == 0) ? new e31(X(), aveVar) : new e31(i2, i3, aveVar, X());
        b41 b41Var = c41Var.d;
        e31Var.h(b41Var.a, b41Var.b);
        TextView textView = e31Var.b;
        boolean z = c41Var.c;
        String str = c41Var.a;
        textView.setText(pm.S2(z ? md6.G(i, str, new Object[0]) : md6.M0(c41Var.b, str), -1, 0, new ud((byte) 14), null));
        byte b = c41Var.d.c;
        if (b != 0) {
            e31Var.setIconPaddingBottom(b);
        }
        return b(e31Var, 1500);
    }

    public final w31 n(c41 c41Var, int i, ave aveVar) {
        return m(c41Var, i, 0, 0, aveVar);
    }

    public final w31 o(c41 c41Var, ave aveVar) {
        return m(c41Var, 1, 0, 0, aveVar);
    }

    public final w31 p(long j, String str, String str2) {
        Context X = X();
        ave aveVar = this.c;
        r31 r31Var = new r31(X, aveVar);
        en enVar = new en(1, yhf.w0, j);
        vf0 vf0Var = r31Var.a;
        vf0Var.setAnimatedEmojiDrawable(enVar);
        vf0Var.setEmojiColorFilter(new PorterDuffColorFilter(eve.u0(eve.A6, aveVar), PorterDuff.Mode.SRC_IN));
        r31Var.b.setText(str);
        r31Var.c.setText(str2);
        return b(r31Var, 2750);
    }

    public final w31 q(dsb dsbVar, CharSequence charSequence) {
        e31 e31Var = new e31(X(), this.c);
        if (n57.P4(dsbVar)) {
            fwe.s(e31Var.a, eve.qj, null, PorterDuff.Mode.SRC_IN);
        }
        e31Var.i(dsbVar, new String[0]);
        e31Var.b.setText(charSequence);
        e31Var.b.setTextSize(1, 14.0f);
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(3);
        return b(e31Var, 2750);
    }

    public final w31 r(dsb dsbVar, CharSequence charSequence, String str, Runnable runnable) {
        Context X = X();
        ave aveVar = this.c;
        e31 e31Var = new e31(X, aveVar);
        boolean P4 = n57.P4(dsbVar);
        p39 p39Var = e31Var.a;
        if (P4) {
            fwe.s(p39Var, eve.qj, null, PorterDuff.Mode.SRC_IN);
        }
        e31Var.i(dsbVar, new String[0]);
        if (p39Var.getImageReceiver() != null) {
            p39Var.getImageReceiver().o0(pm.M(4.0f));
        }
        e31Var.b.setText(charSequence);
        e31Var.b.setTextSize(1, 14.0f);
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(3);
        u31 u31Var = new u31(aveVar, X(), true);
        u31Var.e(str);
        u31Var.b = runnable;
        e31Var.setButton(u31Var);
        return b(e31Var, 2750);
    }

    public final w31 s(dsb dsbVar, String str, CharSequence charSequence) {
        t31 t31Var = new t31(X(), this.c);
        boolean P4 = n57.P4(dsbVar);
        p39 p39Var = t31Var.a;
        if (P4) {
            fwe.s(p39Var, eve.qj, null, PorterDuff.Mode.SRC_IN);
        }
        p39Var.setAutoRepeat(true);
        p39Var.g(36, 36, dsbVar);
        t31Var.b.setText(str);
        t31Var.c.setText(charSequence);
        return b(t31Var, charSequence.length() + str.length() < 20 ? 1500 : 2750);
    }

    public final w31 t(CharSequence charSequence, ave aveVar) {
        e31 e31Var = new e31(X(), aveVar);
        e31Var.h(R.raw.chats_infotip, new String[0]);
        e31Var.b.setText(charSequence);
        e31Var.b.setSingleLine(false);
        e31Var.b.setMaxLines(2);
        return b(e31Var, 1500);
    }

    public final w31 u(String str, String str2, ave aveVar) {
        t31 t31Var = new t31(X(), aveVar);
        t31Var.g(R.raw.chats_infotip, 32, 32, new String[0]);
        t31Var.b.setText(str);
        t31Var.c.setText(str2);
        return b(t31Var, 1500);
    }

    public final w31 w(int i, CharSequence charSequence) {
        Context X = X();
        ave aveVar = this.c;
        e31 e31Var = new e31(X, aveVar);
        e31Var.setBackground(eve.u0(eve.oj, aveVar), 12);
        e31Var.a.setImageResource(i);
        e31Var.b.setText(charSequence);
        e31Var.b.setSingleLine(false);
        e31Var.b.setLines(2);
        e31Var.b.setMaxLines(4);
        TextView textView = e31Var.b;
        textView.setMaxWidth(yh5.a(textView.getText(), e31Var.b.getPaint()));
        e31Var.b.setLineSpacing(pm.M(1.33f), 1.0f);
        ((ViewGroup.MarginLayoutParams) e31Var.b.getLayoutParams()).rightMargin = pm.M(12.0f);
        e31Var.setWrapWidth();
        return b(e31Var, 5000);
    }

    public final w31 y(int i, dsb dsbVar, nu nuVar) {
        Context X = X();
        ave aveVar = this.c;
        e31 e31Var = new e31(X, aveVar);
        e31Var.g(R.raw.tag_icon_3, 36, 36, new String[0]);
        e31Var.removeView(e31Var.b);
        on onVar = new on(e31Var.getContext());
        e31Var.b = onVar;
        onVar.setTypeface(Typeface.SANS_SERIF);
        e31Var.b.setTextSize(1, 15.0f);
        e31Var.b.setEllipsize(TextUtils.TruncateAt.END);
        e31Var.b.setPadding(0, 0, 0, pm.M(8.0f));
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(pm.M(20.0f));
        SpannableString spannableString = new SpannableString("d");
        spannableString.setSpan(new pn(dsbVar, textPaint.getFontMetricsInt()), 0, spannableString.length(), 33);
        e31Var.b.setText(new SpannableStringBuilder(i > 1 ? md6.G(i, "SavedTagMessagesTagged", new Object[0]) : md6.M0(2131745407, null)).append((CharSequence) " ").append((CharSequence) spannableString));
        if (nuVar != null) {
            u31 u31Var = new u31(aveVar, X(), true);
            u31Var.e(md6.M0(2131742910, null));
            u31Var.b = nuVar;
            e31Var.setButton(u31Var);
        }
        e31Var.setTextColor(eve.u0(eve.qj, aveVar));
        e31Var.addView(e31Var.b, f2i.i(-2.0f, -2.0f, 8388627, 56.0f, 2.0f, 8.0f, 0.0f));
        return b(e31Var, 2750);
    }

    public d41(FrameLayout frameLayout, ave aveVar) {
        this.b = frameLayout;
        this.a = null;
        this.c = aveVar;
    }
}
