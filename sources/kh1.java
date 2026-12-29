// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kh1 extends e implements ax7 {
    public static int U0 = 10;
    public static final int[] V0 = {ex7.V, ex7.r, ex7.s, ex7.C, ex7.I0};
    public String A0;
    public sp6 B0;
    public final cp C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final bh1 G0;
    public t37 H;
    public dh1 H0;
    public ih1 I;
    public final ArrayList I0;
    public TextView J;
    public final sp6 J0;
    public fw1 K;
    public zg1 K0;
    public FrameLayout L;
    public int L0;
    public v92 M;
    public vg1 M0;
    public LinearLayout N;
    public pd2 N0;
    public ImageView O;
    public int O0;
    public yb P;
    public final jh1 P0;
    public pm1 Q;
    public long Q0;
    public r7 R;
    public int R0;
    public long S;
    public int S0;
    public boolean T;
    public final RectF T0;
    public boolean U;
    public AnimatorSet V;
    public boolean W;
    public final int[] X;
    public boolean Y;
    public boolean Z;
    public final f75 a;
    public o02 a0;
    public final kn0 b;
    public ch1 b0;
    public final kn0 c;
    public dc7 c0;
    public final ju3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final bxb f;
    public ImageView f0;
    public bwa g0;
    public final ArrayList h;
    public ie h0;
    public ry i0;
    public TextureView j0;
    private Path k0;
    public int l0;
    public int m0;
    public FrameLayout n;
    public boolean n0;
    public boolean o0;
    public final sp6 p0;
    public final sp6 q0;
    public View r;
    public final HashMap r0;
    public RadialProgressView s;
    public final ArrayList s0;
    public final ArrayList t0;
    public final HashSet u0;
    public boolean v0;
    public ov w;
    public boolean w0;
    public UndoView x;
    public boolean x0;
    public lt y;
    public ArrayList y0;
    public pwb z0;

    public kh1(bxb bxbVar) {
        super(null);
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new sp6();
        this.q0 = new sp6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new cp(V0);
        this.D0 = new HashMap();
        this.G0 = new bh1(this);
        this.I0 = new ArrayList();
        this.J0 = new sp6();
        this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.P0 = new jh1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        d65 d65Var = this.glassEngine;
        d65Var.a = new tg1(this);
        f75 f75Var = new f75();
        this.a = f75Var;
        kn0 kn0Var = new kn0(f75Var, f75Var, f75Var);
        this.b = kn0Var;
        kn0Var.j = d65Var;
        if (Build.VERSION.SDK_INT < 31 || !apa.f()) {
            this.d = null;
            this.e = 0;
            kn0 kn0Var2 = new kn0(f75Var, f75Var, f75Var);
            this.c = kn0Var2;
            kn0Var2.j = this.glassEngine;
        } else {
            ju3 ju3Var = new ju3(false);
            this.d = ju3Var;
            this.glassEngine.a(ju3Var);
            e75 e75Var = new e75(f75Var);
            e75Var.d = ju3Var;
            e75Var.e = -3;
            e75Var.f = f75Var;
            if (tuh.e(262144)) {
                e75 e75Var2 = new e75(f75Var);
                e75Var2.d = ju3Var;
                e75Var2.e = -2;
                e75Var2.f = f75Var;
                kn0 kn0Var3 = new kn0(e75Var2, e75Var2, e75Var2);
                this.c = kn0Var3;
                kn0Var3.j = this.glassEngine;
                int M = tuh.e(262144) ? nm.M(8.0f) : nm.M(48.0f);
                kn0Var3.d = M;
                kn0Var3.e = M;
                kn0Var3.k = true;
                this.e = 0;
            } else {
                kn0 kn0Var4 = new kn0(e75Var, e75Var, e75Var);
                this.c = kn0Var4;
                kn0Var4.j = this.glassEngine;
                int M2 = tuh.e(262144) ? nm.M(8.0f) : nm.M(48.0f);
                kn0Var4.d = M2;
                kn0Var4.e = M2;
                this.e = nm.M(48.0f);
            }
        }
        this.f = bxbVar;
    }

    public static k29 X0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (to2 to2Var : (to2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), to2.class)) {
            if (to2Var != null) {
                Drawable drawable = to2Var.c;
                if (drawable instanceof k29) {
                    return (k29) drawable;
                }
            }
        }
        return null;
    }

    public static void l1(int i, dc7 dc7Var) {
        if (dc7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = dc7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = dc7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            dc7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = fj6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        dc7Var.y5();
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = nm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            aw1.p();
            spannableStringBuilder.setSpan(aw1.g(nm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final dc7 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        dc7 dc7Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            if (i >= arrayList2.size()) {
                dc7Var = null;
                break;
            }
            dc7Var = (dc7) arrayList2.get(i);
            if (dc7Var != null && dc7Var.U == vb2.b && dc7Var.J0 == j) {
                break;
            }
            i++;
        }
        if (dc7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((dc7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                ug4.g(e, true);
            }
            dc7Var = new dc7(this.currentAccount, tL_message, false, false);
        }
        k2d b2 = getMessagesController().b2(Long.valueOf(j2));
        dc7Var.U = vb2.b;
        if (!z2 || arrayList.size() <= 1) {
            dc7Var.J0 = -1L;
        } else {
            dc7Var.J0 = j;
        }
        byte b3 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dc7.T5(fj6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new v10(b3)).distinct().map(new ug1(this, b)).filter(new nf(b3)).limit(4L).toArray())), "un1", b2));
        if (z2 && arrayList.size() > 1) {
            k29 X0 = X0(dc7Var.v);
            if (X0 == null) {
                X0 = new k29(fj6.M0(z ? 2131750959 : 2131750958, null));
                Typeface o = nm.o();
                uo uoVar = X0.a;
                uoVar.x(o);
                uoVar.w(nm.M(10.0f));
                if (X0.c != -1) {
                    X0.c = -1;
                    X0.invalidateSelf();
                }
                X0.a(503316480);
            } else {
                X0.a.t(fj6.M0(z ? 2131750959 : 2131750958, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), nm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new to2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        dc7Var.v = spannableStringBuilder;
        dc7 dc7Var2 = arrayList.size() > 0 ? (dc7) h50.g(1, arrayList) : null;
        if (dc7Var2 != null) {
            long j3 = dc7Var2.T;
            sp6 sp6Var = this.J0;
            if (!sp6Var.d(j3)) {
                long j4 = dc7Var2.T;
                int i2 = U0;
                U0 = i2 + 1;
                sp6Var.k(j4, Integer.valueOf(i2));
            }
            dc7Var.m1 = ((Integer) sp6Var.f(dc7Var2.T)).intValue();
        }
        return dc7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        r6.putLong("ban_chat_id", r0.id);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R0(Bundle bundle, long j) {
        bxb bxbVar = this.f;
        if (!bxbVar.megagroup || this.y0 == null || !qe2.w(2, bxbVar)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.y0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.y0.get(i);
            if (dc7.G1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void S0(dc7 dc7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(R.string.AppName, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        if (dc7Var.D == 3) {
            zeVar.X = fj6.M0(2131747714, null);
        } else {
            zeVar.X = fj6.a0(null, null, 2131747741, dc7Var.I0().mime_type);
        }
        showDialog(zeVar);
    }

    public final void T0(boolean z) {
        lt ltVar = this.y;
        if (ltVar == null || this.n0) {
            return;
        }
        int K0 = ltVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.I.getClass();
            if (K0 > (z ? 4 : 1) || this.w0 || this.v0) {
                return;
            }
            f1(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (zz6.e0(r1.currentAccount).E0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (zz6.e0(r1.currentAccount).R.containsKey(r10.short_name) == false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean U0(View view, float f, float f2) {
        Integer num;
        Integer num2;
        char c;
        boolean z;
        String str;
        Integer num3;
        lub lubVar;
        Integer num4;
        String str2;
        TLRPC.Message message;
        k2d b2;
        kh1 kh1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        dc7 messageObject = view instanceof pd2 ? ((pd2) view).getMessageObject() : view instanceof pm1 ? ((pm1) view).getMessageObject() : null;
        if (messageObject == null) {
            return false;
        }
        lub lubVar2 = messageObject.L1;
        int i = messageObject.D;
        if (i != 6) {
            if (i == 10 || i == 11 || i == 16) {
                num = 5;
                num2 = 10;
                if (messageObject.j1() != 0) {
                    c = 1;
                }
            } else {
                if (dc7.f5(messageObject.k)) {
                    num = 5;
                } else if (messageObject.G4() || messageObject.V2()) {
                    num = 5;
                    oac o1 = dc7.o1(messageObject.k);
                    if (o1 instanceof wac) {
                        num2 = 10;
                    } else {
                        num2 = 10;
                        if (o1 instanceof yac) {
                        }
                        c = 2;
                    }
                } else {
                    if (messageObject.u4()) {
                        if (messageObject.u4()) {
                            boolean z2 = z21.a;
                        }
                        if (messageObject.D != 12) {
                            num = 5;
                            num2 = 10;
                            c = '\b';
                        } else {
                            num = 5;
                            num2 = 10;
                            if (messageObject.T3()) {
                                c = 3;
                            }
                            c = 2;
                        }
                    }
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.I0() != null || messageObject.W3() || dc7.Z4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            pg4 fileLoader = kh1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (pg4.P(message2, false, true).exists()) {
                                z = true;
                            }
                        }
                        if (z) {
                            if (messageObject.I0() != null && (str = messageObject.I0().mime_type) != null) {
                                if (messageObject.M0().toLowerCase().endsWith("attheme")) {
                                    num2 = 10;
                                    c = '\n';
                                } else if (str.endsWith("/xml")) {
                                    num2 = 10;
                                    c = 5;
                                } else if (str.endsWith("/png") || str.endsWith("/jpg") || str.endsWith("/jpeg")) {
                                    num2 = 10;
                                    c = 6;
                                }
                            }
                            num2 = 10;
                            c = 4;
                        }
                    }
                    if (messageObject.D != 12) {
                    }
                }
                num2 = 10;
                c = 2;
            }
            kh1Var.c0 = messageObject;
            if (kh1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            dc7 dc7Var = messageObject;
            bxb bxbVar = kh1Var.f;
            if (bxbVar == null || lubVar2 == null) {
                num3 = valueOf4;
            } else {
                mub mubVar = lubVar2.action;
                num3 = valueOf4;
                if (mubVar instanceof rvb) {
                    rvb rvbVar = (rvb) mubVar;
                    if (rvbVar.invite != null) {
                        c06 c06Var = new c06(getParentActivity(), rvbVar.invite, getMessagesController().P0(bxbVar.id), null, this, bxbVar.id, false, qe2.V(bxbVar));
                        c06Var.d2 = false;
                        c06Var.show();
                        return true;
                    }
                }
                kh1Var = this;
            }
            if (lubVar2 != null) {
                num4 = 4;
                if ((!(lubVar2.action instanceof gvb) || lubVar2.user_id != kh1Var.getMessagesController().R3) && !(lubVar2.action instanceof ewb)) {
                    lubVar = lubVar2;
                } else {
                    if (view instanceof pm1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = kh1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(kh1Var.getThemedColor(yle.pj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, nm.M(10.0f), nm.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) fj6.M0(2131750918, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) fj6.M0(2131752454, null));
                        spannableStringBuilder.setSpan(new s41(kh1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        o41 I = v41.b0(kh1Var).I(R.raw.msg_antispam, fj6.M0(2131752397, null), nm.L2(fj6.M0(2131752398, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    lubVar = lubVar2;
                    h50.t(null, 2131745748, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                lubVar = lubVar2;
                num4 = 4;
            }
            dc7 dc7Var2 = kh1Var.c0;
            if (dc7Var2.D == 0 || dc7Var2.z != null) {
                h50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                lub lubVar3 = kh1Var.c0.L1;
                if (lubVar3 != null) {
                    mub mubVar2 = lubVar3.action;
                    if (mubVar2 instanceof zub) {
                        zub zubVar = (zub) mubVar2;
                        oac oacVar = zubVar.new_stickerset;
                        if (oacVar == null || (oacVar instanceof vac)) {
                            oacVar = zubVar.prev_stickerset;
                        }
                        oac oacVar2 = oacVar;
                        if (oacVar2 != null) {
                            showDialog(new meb(getParentActivity(), this, oacVar2, null, null, null));
                            return true;
                        }
                    } else if (mubVar2 instanceof sub) {
                        ek5 ek5Var = new ek5(bxbVar.id, 0);
                        dxb P0 = kh1Var.getMessagesController().P0(bxbVar.id);
                        if (P0 != null) {
                            ek5Var.r0(P0);
                            kh1Var.presentFragment(ek5Var);
                        }
                    } else if ((mubVar2 instanceof tub) && qe2.y(13, bxbVar)) {
                        sk2 sk2Var = new sk2(kh1Var.getParentActivity(), bxbVar);
                        sk2Var.u1 = new sw9((Object) kh1Var, (byte) 16);
                        kh1Var.showDialog(sk2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = kh1Var.c0.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && dc7.a4(messageMedia.webpage.document)) {
                    h50.u(null, 2131745459, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    h50.t(null, 2131754170, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(fj6.M0(2131745460, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(fj6.M0(2131744982, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        h50.t(null, 2131754168, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(fj6.M0(2131745460, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(fj6.M0(2131744982, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        h50.u(null, 2131745458, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(fj6.M0(2131745460, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(fj6.M0(2131744982, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = kh1Var.c0.k;
                        if (dc7.s1(message3) == null || !dc7.S3(dc7.s1(message3).document)) {
                            arrayList.add(fj6.M0(2131754362, null));
                        } else {
                            arrayList.add(fj6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = kh1Var.c0.k.media.user_id;
                        k2d b22 = j != 0 ? mk7.w1(kh1Var.currentAccount).b2(Long.valueOf(j)) : null;
                        if (b22 != null && b22.id != t9f.h(kh1Var.currentAccount).e() && jx2.r(kh1Var.currentAccount).j0.get(Long.valueOf(b22.id)) == null) {
                            h50.t(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(kh1Var.c0.k.media.phone_number)) {
                            h50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(fj6.M0(2131752577, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (dc7.Z4(kh1Var.c0.k)) {
                h50.u(null, 2131745458, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(fj6.M0(2131744982, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (kh1Var.c0.W3()) {
                    h50.u(null, 2131745440, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(fj6.M0(2131744982, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (kh1Var.c0.I0() != null) {
                        if (dc7.a4(kh1Var.c0.I0())) {
                            str2 = null;
                            h50.u(null, 2131745459, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        h50.u(str2, 2131745460, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(fj6.M0(2131744982, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        h50.u(null, 2131745458, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            lub lubVar4 = lubVar;
            wg1 wg1Var = new wg1(kh1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (qe2.w(2, bxbVar) && lubVar4 != null) {
                mub mubVar3 = lubVar4.action;
                if (((mubVar3 instanceof gvb) || (mubVar3 instanceof jvb) || (mubVar3 instanceof qvb) || (mubVar3 instanceof rvb) || (mubVar3 instanceof svb)) && (message = dc7Var.k) != null && message.from_id != null && (b2 = kh1Var.getMessagesController().b2(Long.valueOf(kh1Var.c0.k.from_id.user_id))) != null && !faf.D(b2)) {
                    kh1Var.getMessagesController().M0(bxbVar, b2, new yv0(kh1Var, arrayList, arrayList3, arrayList2, wg1Var, (byte) 2));
                    return true;
                }
            }
            wg1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        kh1Var.c0 = messageObject;
        if (kh1Var.getParentActivity() != null) {
        }
    }

    public final TextureView V0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.h0 == null) {
            ie ieVar = new ie((byte) 8, (Context) getParentActivity(), (Object) this);
            this.h0 = ieVar;
            ieVar.setOutlineProvider(new hk((byte) 2));
            this.h0.setClipToOutline(true);
            this.h0.setWillNotDraw(false);
            this.h0.setVisibility(4);
            ry ryVar = new ry(getParentActivity());
            this.i0 = ryVar;
            ryVar.setBackgroundColor(0);
            if (z) {
                this.h0.addView(this.i0, euh.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, euh.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            ch1 ch1Var = this.b0;
            ie ieVar2 = this.h0;
            int i = nm.u;
            ch1Var.addView(ieVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.h0.setVisibility(4);
        this.i0.setDrawingReady(false);
        return this.j0;
    }

    public final void W0() {
        ArrayList arrayList;
        lub lubVar;
        lub lubVar2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.I0.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList4 = this.s0;
            if (i >= arrayList4.size()) {
                ArrayList arrayList5 = this.t0;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                return;
            }
            dc7 dc7Var = (dc7) arrayList4.get(i);
            long j = (dc7Var == null || (lubVar2 = dc7Var.L1) == null || !(lubVar2.action instanceof gvb)) ? 0L : lubVar2.user_id;
            if (dc7Var.m1 <= 0) {
                int i2 = U0;
                U0 = i2 + 1;
                dc7Var.m1 = i2;
            }
            int i3 = i + 1;
            dc7 dc7Var2 = i3 < arrayList4.size() ? (dc7) arrayList4.get(i3) : null;
            long j2 = (dc7Var2 == null || (lubVar = dc7Var2.L1) == null || !(lubVar.action instanceof gvb)) ? 0L : lubVar.user_id;
            if (j != 0) {
                arrayList3.add(dc7Var);
            } else {
                arrayList2.add(dc7Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = dc7Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((dc7) arrayList3.get(size2)).U == vb2.b; size2--) {
                    arrayList6.add((dc7) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    dc7 dc7Var3 = (dc7) h50.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.A0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(dc7Var3.T);
                    HashSet hashSet = this.u0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            l1(0, (dc7) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        l1(arrayList3.size() - 1, dc7Var3);
                        arrayList2.add(dc7Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = dc7Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        dc7Var3.M1 = true;
                        this.I.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.I.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = dc7Var.T;
                    dc7 Q0 = Q0(j3, dc7Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(Q0);
                }
                if (!arrayList6.isEmpty()) {
                    dc7 dc7Var4 = (dc7) h50.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(Q0(dc7Var4.T, dc7Var4.L1.user_id, arrayList6, true, false));
                }
                arrayList.clear();
            }
            i = i3;
            arrayList3 = arrayList;
        }
    }

    public final void Y0(boolean z) {
        if (this.Q.getTag() == null || this.T) {
            return;
        }
        if (!this.W || this.U) {
            this.Q.setTag(null);
            if (!z) {
                AnimatorSet animatorSet = this.V;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.V = null;
                }
                this.Q.setAlpha(0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.V = animatorSet2;
            animatorSet2.setDuration(150L);
            this.V.playTogether(ObjectAnimator.ofFloat(this.Q, "alpha", 0.0f));
            this.V.addListener(new sz0(this, (byte) 5));
            this.V.setStartDelay(500L);
            this.V.start();
        }
    }

    public final void Z0(int i) {
        ju3 ju3Var;
        if (Build.VERSION.SDK_INT < 31 || (ju3Var = this.d) == null) {
            return;
        }
        if (uvg.a(i, 4)) {
            n65 e = this.glassEngine.e();
            e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
            ju3Var.h(e);
        }
        ch1 ch1Var = this.b0;
        Objects.requireNonNull(ch1Var);
        ju3Var.e(new cd0(ch1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [dc7, org.telegram.tgnet.TLRPC$ChannelParticipant] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a1(int i, ArrayList arrayList, Integer num) {
        bxb O0;
        File file;
        k2d b2;
        if (this.c0 == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        zg1 zg1Var = this.K0;
        if (zg1Var != null) {
            zg1Var.dismiss();
        }
        dc7 dc7Var = this.c0;
        if (dc7Var != null) {
            ?? r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            r8 = 0;
            if (intValue != 3) {
                if (intValue == 4) {
                    String str = dc7Var.k.attachPath;
                    if (str != null && str.length() > 0 && !oq1.u(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        pg4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.c0.k;
                        fileLoader.getClass();
                        str = pg4.P(message, false, true).toString();
                    }
                    int i2 = this.c0.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || z21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.c0 = null;
                            this.d0 = null;
                            return;
                        }
                        MediaController.b0(str, getParentActivity(), this.c0.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = dc7Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.c0.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        pg4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.c0.k;
                        fileLoader2.getClass();
                        File P = pg4.P(message2, false, true);
                        if (P.exists()) {
                            file = P;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            lt ltVar = this.y;
                            if (ltVar != null) {
                                if (ltVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.l0 = K0;
                                    mg9 mg9Var = (mg9) this.w.N(K0);
                                    if (mg9Var != null) {
                                        this.m0 = mg9Var.a.getTop();
                                    } else {
                                        this.l0 = -1;
                                    }
                                } else {
                                    this.l0 = -1;
                                }
                            }
                            xle r = yle.r(file, this.c0.M0(), null, true);
                            if (r != null) {
                                presentFragment(new ooe(r));
                            } else {
                                this.l0 = -1;
                                if (getParentActivity() == null) {
                                    this.c0 = null;
                                    this.d0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = fj6.M0(R.string.AppName, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = fj6.M0(2131748842, null);
                                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                showDialog(zeVar);
                            }
                        } else if (fj6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M02 = fj6.M0(R.string.AppName, null);
                            ze zeVar2 = alertDialog$Builder2.a;
                            zeVar2.V = M02;
                            zeVar2.X = fj6.M0(2131748843, null);
                            alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                            showDialog(zeVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = dc7Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !oq1.u(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        pg4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.c0.k;
                        fileLoader3.getClass();
                        str3 = pg4.P(message3, false, true).toString();
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(this.c0.I0().mime_type);
                    if (Build.VERSION.SDK_INT >= 24) {
                        try {
                            Activity parentActivity = getParentActivity();
                            a.d();
                            intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", new File(str3)));
                            intent.setFlags(1);
                        } catch (Exception unused) {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(str3)));
                        }
                    } else {
                        intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(str3)));
                    }
                    try {
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, fj6.M0(2131744982, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new meb(getParentActivity(), this, dc7.o1(this.c0.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !z21.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String D = pg4.D(this.c0.I0());
                                if (TextUtils.isEmpty(D)) {
                                    D = this.c0.W0();
                                }
                                String str4 = D;
                                String str5 = this.c0.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !oq1.u(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    pg4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.c0.k;
                                    fileLoader4.getClass();
                                    str5 = pg4.P(message4, false, true).toString();
                                }
                                MediaController.b0(str5, getParentActivity(), this.c0.W3() ? 3 : 2, str4, this.c0.I0() != null ? this.c0.I0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            break;
                        case 11:
                            mk7.w1(this.currentAccount).J4(this.c0, dc7Var.I0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.c0.k.media.user_id);
                                    bundle.putString("phone", this.c0.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new cw2(bundle));
                                    break;
                                case 16:
                                    nm.g(dc7Var.k.media.phone_number);
                                    v41.b0(this).i(fj6.M0(2131746827, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.c0.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        break;
                                    }
                                default:
                                    bxb bxbVar = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.d0 != null) {
                                                k2d b22 = getMessagesController().b2(Long.valueOf(gj3.n(this.d0.peer)));
                                                TLRPC.ChannelParticipant channelParticipant = this.d0;
                                                if (channelParticipant.banned_rights == null) {
                                                    channelParticipant.banned_rights = new TLRPC.TL_chatBannedRights();
                                                }
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights = this.d0.banned_rights;
                                                tL_chatBannedRights.send_plain = true;
                                                tL_chatBannedRights.send_messages = true;
                                                tL_chatBannedRights.send_media = true;
                                                tL_chatBannedRights.send_stickers = true;
                                                tL_chatBannedRights.send_gifs = true;
                                                tL_chatBannedRights.send_games = true;
                                                tL_chatBannedRights.send_inline = true;
                                                tL_chatBannedRights.send_polls = true;
                                                tL_chatBannedRights.send_photos = true;
                                                tL_chatBannedRights.send_videos = true;
                                                tL_chatBannedRights.send_roundvideos = true;
                                                tL_chatBannedRights.send_audios = true;
                                                tL_chatBannedRights.send_voices = true;
                                                tL_chatBannedRights.send_docs = true;
                                                tL_chatBannedRights.send_reactions = true;
                                                getMessagesController().f5(bxbVar.id, b22, null, this.d0.banned_rights, true, getFragmentForAlert(1), new a21(this, b22, (byte) 21));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            cud cudVar = new cud();
                                            cudVar.channel = getMessagesController().j1(bxbVar.id);
                                            cudVar.msg_id = this.c0.Q1();
                                            getConnectionsManager().sendRequest(cudVar, new sg1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().d0(bxbVar.id, getMessagesController().p1(this.c0.k.from_id), false, new vg1(this, b));
                                            if ((this.c0.k.from_id instanceof llc) && v41.a(this) && (b2 = getMessagesController().b2(Long.valueOf(this.c0.k.from_id.user_id))) != null) {
                                                v41.D(this, b2, bxbVar.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = dc7Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !oq1.u(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        pg4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.c0.k;
                        fileLoader5.getClass();
                        str6 = pg4.P(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || z21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.c0 = null;
                        this.d0 = null;
                        return;
                    }
                    MediaController.b0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long d1 = dc7Var.d1();
                if (0 != d1) {
                    if (d1 > 0) {
                        k2d b23 = mk7.w1(this.currentAccount).b2(Long.valueOf(d1));
                        if (b23 != null) {
                            spannableStringBuilder.append((CharSequence) jx2.m(0, b23.first_name, b23.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (d1 < 0 && (O0 = mk7.w1(this.currentAccount).O0(Long.valueOf(-d1))) != null) {
                        spannableStringBuilder.append((CharSequence) O0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(dc7Var.v)) {
                    spannableStringBuilder.append((CharSequence) dc7Var.k.message);
                } else {
                    spannableStringBuilder.append(dc7Var.v);
                }
                nm.g(spannableStringBuilder);
                v41.b0(this).i(fj6.M0(2131748195, null)).j();
            }
            this.c0 = r8;
            this.d0 = r8;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.pj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.qf));
        hashSet.add(Integer.valueOf(yle.pf));
        hashSet.add(Integer.valueOf(yle.Ac));
        hashSet.add(Integer.valueOf(yle.bf));
        hashSet.add(Integer.valueOf(yle.Cc));
        hashSet.add(Integer.valueOf(yle.Bc));
        hashSet.add(Integer.valueOf(yle.df));
        hashSet.add(Integer.valueOf(yle.cf));
        hashSet.add(Integer.valueOf(yle.gd));
        hashSet.add(Integer.valueOf(yle.Ue));
        hashSet.add(Integer.valueOf(yle.fd));
        hashSet.add(Integer.valueOf(yle.Te));
        hashSet.add(Integer.valueOf(yle.Bb));
        hashSet.add(Integer.valueOf(yle.zc));
        hashSet.add(Integer.valueOf(yle.Ab));
        hashSet.add(Integer.valueOf(yle.yc));
        hashSet.add(Integer.valueOf(yle.Lb));
        hashSet.add(Integer.valueOf(yle.Fd));
        hashSet.add(Integer.valueOf(yle.ve));
        hashSet.add(Integer.valueOf(yle.wc));
        hashSet.add(Integer.valueOf(yle.ue));
        hashSet.add(Integer.valueOf(yle.vc));
        hashSet.add(Integer.valueOf(yle.te));
        hashSet.add(Integer.valueOf(yle.uc));
        hashSet.add(Integer.valueOf(yle.se));
        hashSet.add(Integer.valueOf(yle.tc));
        hashSet.add(Integer.valueOf(yle.re));
        hashSet.add(Integer.valueOf(yle.sc));
        hashSet.add(Integer.valueOf(yle.qe));
        hashSet.add(Integer.valueOf(yle.rc));
        hashSet.add(Integer.valueOf(yle.pe));
        hashSet.add(Integer.valueOf(yle.qc));
        hashSet.add(Integer.valueOf(yle.oe));
        hashSet.add(Integer.valueOf(yle.pc));
        hashSet.add(Integer.valueOf(yle.ne));
        hashSet.add(Integer.valueOf(yle.oc));
        hashSet.add(Integer.valueOf(yle.me));
        hashSet.add(Integer.valueOf(yle.nc));
        hashSet.add(Integer.valueOf(yle.le));
        hashSet.add(Integer.valueOf(yle.mc));
        hashSet.add(Integer.valueOf(yle.ke));
        hashSet.add(Integer.valueOf(yle.lc));
        hashSet.add(Integer.valueOf(yle.je));
        hashSet.add(Integer.valueOf(yle.kc));
        hashSet.add(Integer.valueOf(yle.ge));
        hashSet.add(Integer.valueOf(yle.ie));
        hashSet.add(Integer.valueOf(yle.he));
        hashSet.add(Integer.valueOf(yle.fe));
        hashSet.add(Integer.valueOf(yle.gc));
        hashSet.add(Integer.valueOf(yle.ee));
        hashSet.add(Integer.valueOf(yle.fc));
        hashSet.add(Integer.valueOf(yle.de));
        hashSet.add(Integer.valueOf(yle.ec));
        hashSet.add(Integer.valueOf(yle.ce));
        hashSet.add(Integer.valueOf(yle.Wb));
        hashSet.add(Integer.valueOf(yle.ae));
        hashSet.add(Integer.valueOf(yle.Yb));
        hashSet.add(Integer.valueOf(yle.Zd));
        hashSet.add(Integer.valueOf(yle.dc));
        hashSet.add(Integer.valueOf(yle.Yd));
        hashSet.add(Integer.valueOf(yle.Vd));
        hashSet.add(Integer.valueOf(yle.cc));
        hashSet.add(Integer.valueOf(yle.Ud));
        hashSet.add(Integer.valueOf(yle.bc));
        hashSet.add(Integer.valueOf(yle.Td));
        hashSet.add(Integer.valueOf(yle.Sd));
        hashSet.add(Integer.valueOf(yle.Sb));
        hashSet.add(Integer.valueOf(yle.Od));
        hashSet.add(Integer.valueOf(yle.Rb));
        hashSet.add(Integer.valueOf(yle.Nd));
        hashSet.add(Integer.valueOf(yle.Md));
        hashSet.add(Integer.valueOf(yle.Qb));
        hashSet.add(Integer.valueOf(yle.Ld));
        hashSet.add(Integer.valueOf(yle.Pb));
        hashSet.add(Integer.valueOf(yle.Kd));
        hashSet.add(Integer.valueOf(yle.Ob));
        hashSet.add(Integer.valueOf(yle.Jd));
        hashSet.add(Integer.valueOf(yle.Id));
        hashSet.add(Integer.valueOf(yle.Gd));
        hashSet.add(Integer.valueOf(yle.Cd));
        hashSet.add(Integer.valueOf(yle.Kb));
        hashSet.add(Integer.valueOf(yle.Bd));
        hashSet.add(Integer.valueOf(yle.Jb));
        hashSet.add(Integer.valueOf(yle.zd));
        hashSet.add(Integer.valueOf(yle.yd));
        hashSet.add(Integer.valueOf(yle.xd));
        hashSet.add(Integer.valueOf(yle.wd));
        hashSet.add(Integer.valueOf(yle.Ib));
        hashSet.add(Integer.valueOf(yle.vd));
        hashSet.add(Integer.valueOf(yle.ud));
        hashSet.add(Integer.valueOf(yle.td));
        hashSet.add(Integer.valueOf(yle.rd));
        hashSet.add(Integer.valueOf(yle.qd));
        hashSet.add(Integer.valueOf(yle.ka));
        hashSet.add(Integer.valueOf(yle.l7));
        hashSet.add(Integer.valueOf(yle.tb));
        hashSet.add(Integer.valueOf(yle.pd));
        hashSet.add(Integer.valueOf(yle.od));
        hashSet.add(Integer.valueOf(yle.Hb));
        hashSet.add(Integer.valueOf(yle.Gb));
        hashSet.add(Integer.valueOf(yle.nd));
        hashSet.add(Integer.valueOf(yle.md));
        hashSet.add(Integer.valueOf(yle.ld));
        hashSet.add(Integer.valueOf(yle.Fb));
        hashSet.add(Integer.valueOf(yle.Eb));
        hashSet.add(Integer.valueOf(yle.kd));
        hashSet.add(Integer.valueOf(yle.jd));
        hashSet.add(Integer.valueOf(yle.id));
        hashSet.add(Integer.valueOf(yle.Db));
        hashSet.add(Integer.valueOf(yle.Cb));
        hashSet.add(Integer.valueOf(yle.dd));
        hashSet.add(Integer.valueOf(yle.xb));
        hashSet.add(Integer.valueOf(yle.wb));
        hashSet.add(Integer.valueOf(yle.vb));
        hashSet.add(Integer.valueOf(yle.ub));
        hashSet.add(Integer.valueOf(yle.Sc));
        hashSet.add(Integer.valueOf(yle.Rc));
        hashSet.add(Integer.valueOf(yle.Qc));
        hashSet.add(Integer.valueOf(yle.Pc));
        hashSet.add(Integer.valueOf(yle.Xc));
        hashSet.add(Integer.valueOf(yle.Wc));
        hashSet.add(Integer.valueOf(yle.Vc));
        hashSet.add(Integer.valueOf(yle.Uc));
        hashSet.add(Integer.valueOf(yle.mb));
        hashSet.add(Integer.valueOf(yle.qb));
        hashSet.add(Integer.valueOf(yle.pb));
        hashSet.add(Integer.valueOf(yle.ob));
        hashSet.add(Integer.valueOf(yle.lb));
        hashSet.add(Integer.valueOf(yle.nb));
        hashSet.add(Integer.valueOf(yle.na));
        hashSet.add(Integer.valueOf(yle.Oc));
        hashSet.add(Integer.valueOf(yle.la));
        hashSet.add(Integer.valueOf(yle.i8));
        hashSet.add(Integer.valueOf(yle.h8));
        hashSet.add(Integer.valueOf(yle.g8));
        hashSet.add(Integer.valueOf(yle.f8));
        hashSet.add(Integer.valueOf(yle.e8));
        hashSet.add(Integer.valueOf(yle.d8));
        hashSet.add(Integer.valueOf(yle.c8));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.v8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        ArrayList arrayList4 = arrayList;
        if (arrayList4.isEmpty() || getParentActivity() == null) {
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, getResourceProvider(), getParentActivity());
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(nm.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        ane.h(yle.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), euh.o(-1, 8));
            } else {
                a8 a8Var = new a8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                a8Var.setMinimumWidth(nm.M(200.0f));
                a8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    a8Var.d(getThemedColor(yle.k7), getThemedColor(yle.j7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8Var.setOnClickListener(new ah((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        yg1 yg1Var = new yg1(this, this.b0.getContext(), (byte) 0);
        yg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, euh.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        yg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        zg1 zg1Var = new zg1(this, yg1Var);
        this.K0 = zg1Var;
        zg1Var.e = true;
        zg1Var.c = (short) 220;
        zg1Var.setOutsideTouchable(true);
        this.K0.setClippingEnabled(true);
        this.K0.setAnimationStyle(R.style.PopupContextAnimation);
        this.K0.setFocusable(true);
        yg1Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
        this.K0.setInputMethodMode(2);
        this.K0.setSoftInputMode(48);
        this.K0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - yg1Var.getMeasuredWidth()) + rect.left) - nm.M(28.0f);
        if (left < nm.M(6.0f)) {
            left = nm.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - nm.M(6.0f)) - yg1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - nm.M(6.0f)) - yg1Var.getMeasuredWidth();
        }
        if (nm.S1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.b0.getHeight();
        int M = nm.M(48.0f) + yg1Var.getMeasuredHeight();
        int J = this.b0.J();
        if (J > nm.M(20.0f)) {
            height += J;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > nm.M(240.0f)) {
                i += nm.M(240.0f) - M;
            }
            if (i < this.w.getY() + nm.M(24.0f)) {
                i = (int) (this.w.getY() + nm.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - nm.M(8.0f)) {
                    i = i3 - nm.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : nm.m;
        }
        yg1Var.setMaxHeight(height - i);
        this.K0.showAtLocation(this.w, 51, left, i);
        this.K0.b();
    }

    public final void c1(TLObject tLObject, TLRPC.TL_error tL_error) {
        dxb P0;
        if (tL_error == null) {
            g9d g9dVar = (g9d) tLObject;
            getMessagesController().o4(g9dVar.users, false);
            getMessagesController().h4(g9dVar.chats, false);
            this.y0 = g9dVar.participants;
            bxb bxbVar = this.f;
            if (bxbVar != null && (P0 = getMessagesController().P0(bxbVar.id)) != null && P0.antispam) {
                ah1 ah1Var = new ah1();
                ah1Var.user_id = getMessagesController().R3;
                ah1Var.peer = getMessagesController().C1(ah1Var.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().b2(Long.valueOf(j)) == null) {
                    nee neeVar = new nee();
                    tbc tbcVar = new tbc();
                    tbcVar.user_id = j;
                    neeVar.id.add(tbcVar);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(neeVar, new sg1(this, (byte) 1));
                }
                this.y0.add(0, ah1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof kb) {
                ((kb) dialog).V0(this.y0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new pd2(context, this.currentAccount));
            }
        }
        this.Y = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        yle.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!nm.S1());
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 21));
        v92 v92Var = new v92(context, null, false, null);
        this.M = v92Var;
        rt1 rt1Var = v92Var.h;
        if (rt1Var != null) {
            rt1Var.setTextSizePx(nm.M(17.5f));
        }
        rt1 rt1Var2 = v92Var.r;
        if (rt1Var2 != null) {
            rt1Var2.setTextSizePx(nm.M(13.5f));
        }
        v92Var.p0 = true;
        this.M.setOccupyStatusBar(!nm.S1());
        this.actionBar.addView(this.M, 0, euh.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.O();
        a.L = new s30(this, b2);
        this.R = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        v92 v92Var2 = this.M;
        bxb bxbVar = this.f;
        v92Var2.setTitle(bxbVar.title);
        this.M.setSubtitle(fj6.M0(2131750997, null));
        this.M.setChatAvatar(bxbVar);
        ch1 ch1Var = new ch1(this, context);
        this.fragmentView = ch1Var;
        this.b0 = ch1Var;
        ch1Var.setOccupyStatusBar(!nm.S1());
        this.b0.O(yle.q0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        qn0 p = awg.p(this.resourceProvider);
        kn0 kn0Var = this.c;
        aVar.U(kn0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, euh.e(-1, -2, 17));
        this.L.setOnTouchListener(new q8((byte) 22));
        LinearLayout linearLayout = new LinearLayout(context);
        this.N = linearLayout;
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.O = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.O.setImageResource(R.drawable.large_log_actions);
        this.O.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.O.setVisibility(8);
        this.N.addView(this.O, euh.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new yb(context, (byte) 18);
        this.N.setBackground(yle.f0(nm.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        yb ybVar = this.P;
        int i2 = yle.Tc;
        ane.X(ybVar, i2, null);
        this.P.setPadding(nm.M(8.0f), nm.M(5.0f), nm.M(8.0f), nm.M(5.0f));
        this.N.addView(this.P, euh.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, euh.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        ov ovVar = new ov((byte) 5, context, (Object) this);
        this.w = ovVar;
        ovVar.setOnItemClickListener(new kq6(this, (byte) 14));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        ov ovVar2 = this.w;
        ih1 ih1Var = new ih1(this, context);
        this.I = ih1Var;
        ovVar2.setAdapter(ih1Var);
        this.w.setClipToPadding(false);
        ov ovVar3 = this.w;
        int i3 = nm.m;
        int i4 = this.e;
        ovVar3.setPadding(0, nm.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, nm.M(60.0f) + i4 + nm.n);
        ov ovVar4 = this.w;
        dh1 dh1Var = new dh1(this, this.w, this.resourceProvider);
        this.H0 = dh1Var;
        ovVar4.setItemAnimator(dh1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        lt ltVar = new lt(this);
        this.y = ltVar;
        ltVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        t37 t37Var = new t37(this.w, this.y);
        this.H = t37Var;
        t37Var.h = new tg1(this);
        t37Var.i = this.P0;
        this.b0.addView(this.w, euh.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        o02 o02Var = new o02(context);
        this.a0 = o02Var;
        o02Var.setup(this.b);
        this.a0.setFadeZoneTop(nm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + nm.m);
        this.a0.setFadeHeightTop(nm.M(60.0f));
        this.a0.setFadeZoneBottom(nm.M(7.0f) + nm.M(44.0f) + nm.M(9.0f) + nm.n);
        this.a0.setFadeHeightBottom(nm.M(60.0f));
        this.b0.addView(this.a0, euh.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, euh.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(yle.f0(nm.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, euh.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(nm.M(28.0f));
        this.s.setProgressColor(yle.v0(null, i2, false));
        this.n.addView(this.s, euh.e(32, 32, 17));
        pm1 pm1Var = new pm1(context);
        this.Q = pm1Var;
        pm1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, euh.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        ule uleVar = this.resourceProvider;
        fw1 fw1Var = new fw1(context, uleVar, awg.b(uleVar), kn0Var);
        this.K = fw1Var;
        fw1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-nm.n);
        this.K.c(4, true, false);
        fw1 fw1Var2 = this.K;
        in0 c = fw1Var2.n.c(fw1Var2, null, false);
        c.q(fw1Var2.r);
        nu8.s(c, nm.M(22.0f), 6.0f);
        fw1Var2.w = c;
        this.b0.addView(this.K, euh.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: xg1
            public final /* synthetic */ kh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                kh1 kh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (kh1Var.getParentActivity() != null) {
                            kb kbVar = new kb(kh1Var, kh1Var.z0, kh1Var.B0, kh1Var.f.megagroup);
                            kbVar.V0(kh1Var.y0);
                            kbVar.a2 = new tg1(kh1Var);
                            kh1Var.showDialog(kbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kh1Var.getParentActivity());
                        boolean z = kh1Var.f.megagroup;
                        ze zeVar = alertDialog$Builder.a;
                        if (z) {
                            zeVar.X = nm.X2(fj6.M0(2131750900, null));
                        } else {
                            zeVar.X = nm.X2(fj6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        zeVar.V = fj6.M0(2131750898, null);
                        kh1Var.showDialog(zeVar);
                        break;
                    default:
                        if (kh1Var.getParentActivity() != null) {
                            nm.x1(kh1Var.R.getSearchField());
                            kh1Var.showDialog((dz0) qk.o(kh1Var.getParentActivity(), new rg1(kh1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(nm.o());
        ane.X(this.J, yle.mf, null);
        this.J.setText(fj6.M0(2131745512, null));
        this.J.setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
        this.K.getContainer().addView(this.J, euh.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) { // from class: xg1
            public final /* synthetic */ kh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                kh1 kh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (kh1Var.getParentActivity() != null) {
                            kb kbVar = new kb(kh1Var, kh1Var.z0, kh1Var.B0, kh1Var.f.megagroup);
                            kbVar.V0(kh1Var.y0);
                            kbVar.a2 = new tg1(kh1Var);
                            kh1Var.showDialog(kbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kh1Var.getParentActivity());
                        boolean z = kh1Var.f.megagroup;
                        ze zeVar = alertDialog$Builder.a;
                        if (z) {
                            zeVar.X = nm.X2(fj6.M0(2131750900, null));
                        } else {
                            zeVar.X = nm.X2(fj6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        zeVar.V = fj6.M0(2131750898, null);
                        kh1Var.showDialog(zeVar);
                        break;
                    default:
                        if (kh1Var.getParentActivity() != null) {
                            nm.x1(kh1Var.R.getSearchField());
                            kh1Var.showDialog((dz0) qk.o(kh1Var.getParentActivity(), new rg1(kh1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        };
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.e0 = frameLayout3;
        frameLayout3.setWillNotDraw(false);
        this.e0.setVisibility(4);
        this.e0.setFocusable(true);
        this.e0.setFocusableInTouchMode(true);
        this.e0.setClickable(true);
        this.e0.setPadding(0, nm.M(3.0f), 0, 0);
        this.b0.addView(this.e0, euh.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(R.drawable.msg_calendar);
        ane.s(this.f0, yle.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, euh.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: xg1
            public final /* synthetic */ kh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                kh1 kh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (kh1Var.getParentActivity() != null) {
                            kb kbVar = new kb(kh1Var, kh1Var.z0, kh1Var.B0, kh1Var.f.megagroup);
                            kbVar.V0(kh1Var.y0);
                            kbVar.a2 = new tg1(kh1Var);
                            kh1Var.showDialog(kbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kh1Var.getParentActivity());
                        boolean z = kh1Var.f.megagroup;
                        ze zeVar = alertDialog$Builder.a;
                        if (z) {
                            zeVar.X = nm.X2(fj6.M0(2131750900, null));
                        } else {
                            zeVar.X = nm.X2(fj6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        zeVar.V = fj6.M0(2131750898, null);
                        kh1Var.showDialog(zeVar);
                        break;
                    default:
                        if (kh1Var.getParentActivity() != null) {
                            nm.x1(kh1Var.R.getSearchField());
                            kh1Var.showDialog((dz0) qk.o(kh1Var.getParentActivity(), new rg1(kh1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        bwa bwaVar = new bwa(context);
        this.g0 = bwaVar;
        ane.W(bwaVar, yle.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(nm.o());
        this.e0.addView(this.g0, euh.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.I.D(true);
        if (this.w0 && this.s0.isEmpty()) {
            nm.Y3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            nm.Y3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.L);
        }
        ov ovVar5 = this.w;
        ovVar5.a2 = true;
        ovVar5.b2 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(nm.M(51.0f));
        this.b0.addView(this.x, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(d9d d9dVar) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        dc7 dc7Var;
        byte b = 0;
        this.H0.N = false;
        i1(false);
        mk7.w1(this.currentAccount).o4(d9dVar.users, false);
        mk7.w1(this.currentAccount).h4(d9dVar.chats, false);
        ArrayList arrayList = this.s0;
        boolean z = false;
        for (int i = 0; i < d9dVar.events.size(); i++) {
            lub lubVar = d9dVar.events.get(i);
            long j = lubVar.id;
            sp6 sp6Var = this.p0;
            if (sp6Var.h(j) < 0) {
                mub mubVar = lubVar.action;
                if (mubVar instanceof wvb) {
                    wvb wvbVar = (wvb) mubVar;
                    if ((wvbVar.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(wvbVar.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, lubVar.id);
                dc7 dc7Var2 = new dc7(this.currentAccount, lubVar, arrayList, this.r0, this.f, this.X, false);
                if (dc7Var2.U != vb2.y) {
                    sp6Var.k(lubVar.id, dc7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            dc7 dc7Var3 = (dc7) arrayList.get(size);
            if (dc7Var3 != null && dc7Var3.U != vb2.a && dc7Var3.Q1() >= 0) {
                this.q0.k(dc7Var3.Q1(), dc7Var3);
            }
            if (dc7Var3 != null && (message = dc7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            dc7Var = null;
                            break;
                        }
                        if (size != i2) {
                            dc7Var = (dc7) arrayList.get(i2);
                            if (dc7Var.U != vb2.b && dc7Var.Q1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i2++;
                    }
                    if (dc7Var != null) {
                        dc7Var3.C = dc7Var;
                    }
                }
                arrayList2.add(dc7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            zz6.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new vg1(this, b), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        nm.Y3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        ih1 ih1Var = this.I;
        if (ih1Var != null) {
            ih1Var.f();
        }
        r7 r7Var = this.R;
        if (r7Var != null) {
            if (this.t0.isEmpty() && TextUtils.isEmpty(this.A0)) {
                b = 8;
            }
            r7Var.setVisibility(b);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pd2 pd2Var;
        dc7 messageObject;
        pd2 pd2Var2;
        dc7 messageObject2;
        pd2 pd2Var3;
        dc7 messageObject3;
        boolean z;
        if (i == ex7.r4) {
            ov ovVar = this.w;
            if (ovVar != null) {
                ovVar.n1();
                return;
            }
            return;
        }
        if (i != ex7.j2) {
            if (i == ex7.h2 || i == ex7.i2) {
                ov ovVar2 = this.w;
                if (ovVar2 != null) {
                    int childCount = ovVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof pd2) && (messageObject = (pd2Var = (pd2) childAt).getMessageObject()) != null) {
                            if (dc7.f5(messageObject.k) || messageObject.W3()) {
                                pd2Var.m4(false, true, false);
                            } else if (messageObject.u4() && !MediaController.x().H(messageObject)) {
                                pd2Var.q0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != ex7.g2) {
                if (i != ex7.I4 || this.fragmentView == null) {
                    return;
                }
                this.b0.O(yle.q0());
                this.r.invalidate();
                yb ybVar = this.P;
                if (ybVar != null) {
                    ybVar.invalidate();
                }
                this.w.n1();
                return;
            }
            Integer num = (Integer) objArr[0];
            ov ovVar3 = this.w;
            if (ovVar3 != null) {
                int childCount2 = ovVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof pd2) && (messageObject2 = (pd2Var2 = (pd2) childAt2).getMessageObject()) != null && messageObject2.j1() == num.intValue()) {
                        dc7 dc7Var = MediaController.x().y0;
                        if (dc7Var != null) {
                            messageObject2.b0 = dc7Var.b0;
                            messageObject2.i0 = dc7Var.i0;
                            messageObject2.j0 = dc7Var.j0;
                            pd2Var2.s4();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((dc7) objArr[0]).u4()) {
            MediaController.x().o0(V0(true), this.i0, this.h0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof pd2) {
                    pd2 pd2Var4 = (pd2) childAt3;
                    dc7 messageObject4 = pd2Var4.getMessageObject();
                    if (this.h0 != null && messageObject4.u4() && MediaController.x().H(messageObject4)) {
                        ImageReceiver photoImage = pd2Var4.getPhotoImage();
                        this.h0.setTranslationX(photoImage.O0);
                        this.h0.setTranslationY(pd2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
                        this.fragmentView.invalidate();
                        this.h0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.h0 != null) {
                dc7 dc7Var2 = MediaController.x().y0;
                if (z) {
                    MediaController.x().i0(true);
                } else {
                    this.h0.setTranslationY((-nm.u) - 100);
                    this.fragmentView.invalidate();
                    if (dc7Var2 != null && dc7Var2.u4() && (this.Z || MediaController.x().L0 != null)) {
                        MediaController.x().i0(false);
                    }
                }
            }
        }
        ov ovVar4 = this.w;
        if (ovVar4 != null) {
            int childCount4 = ovVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof pd2) && (messageObject3 = (pd2Var3 = (pd2) childAt4).getMessageObject()) != null) {
                    if (dc7.f5(messageObject3.k) || messageObject3.W3()) {
                        pd2Var3.m4(false, true, false);
                    } else if (messageObject3.u4()) {
                        pd2Var3.q0(null, false);
                        if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.V5();
                            pd2Var3.invalidate();
                        }
                    }
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e1(d9d d9dVar) {
        lub lubVar;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        mk7.w1(this.currentAccount).o4(d9dVar.users, false);
        mk7.w1(this.currentAccount).h4(d9dVar.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < d9dVar.events.size(); i++) {
            lub lubVar2 = d9dVar.events.get(i);
            long j = lubVar2.id;
            sp6 sp6Var = this.p0;
            if (sp6Var.h(j) < 0) {
                mub mubVar = lubVar2.action;
                if (mubVar instanceof wvb) {
                    wvb wvbVar = (wvb) mubVar;
                    if ((wvbVar.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(wvbVar.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, lubVar2.id);
                dc7 dc7Var = new dc7(this.currentAccount, lubVar2, arrayList, hashMap, this.f, this.X, false);
                if (dc7Var.U != vb2.y && (((lubVar = dc7Var.L1) == null || !(lubVar.action instanceof gvb)) && !sp6Var.d(lubVar2.id))) {
                    this.s0.add(0, dc7Var);
                    sp6Var.k(lubVar2.id, dc7Var);
                    z = true;
                }
            }
        }
        if (this.I == null || !z) {
            return;
        }
        W0();
        this.I.f();
    }

    public final void f1(boolean z) {
        ih1 ih1Var;
        if (this.w0) {
            return;
        }
        ArrayList arrayList = this.s0;
        if (z) {
            this.S = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                nm.Y3(frameLayout, true, 0.3f, true, true);
                this.L.setVisibility(4);
                this.w.setEmptyView(null);
            }
            this.p0.b();
            arrayList.clear();
            this.r0.clear();
            W0();
        }
        this.w0 = true;
        mtd mtdVar = new mtd();
        mtdVar.channel = mk7.k1(this.f);
        mtdVar.q = this.A0;
        mtdVar.limit = 50;
        if (z || arrayList.isEmpty()) {
            mtdVar.max_id = 0L;
        } else {
            mtdVar.max_id = this.S;
        }
        mtdVar.min_id = 0L;
        pwb pwbVar = this.z0;
        if (pwbVar != null) {
            mtdVar.events_filter = pwbVar;
        }
        if (this.B0 != null) {
            mtdVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                mtdVar.admins.add(mk7.w1(this.currentAccount).u1((k2d) this.B0.n(i)));
            }
        }
        o1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(mtdVar, new sg1(this, (byte) 3));
        if (!z || (ih1Var = this.I) == null) {
            return;
        }
        ih1Var.f();
    }

    public final void g1() {
        if (this.w == null || this.s0.isEmpty()) {
            return;
        }
        this.y.g1(this.t0.size() - 1, (-100000) - this.w.getPaddingTop());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.ye));
        arrayList.add(new cne(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A8));
        arrayList.add(new cne(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.y8));
        arrayList.add(new cne(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.z8));
        arrayList.add(new cne(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.u8));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Mb));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Hd));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Nb));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Pd));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Tb));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Qd));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Ub));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.hc));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.jc));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.ic));
        arrayList.add(new cne(this.w, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.af));
        arrayList.add(new cne(this.w, 131072, new Class[]{vg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (bne) null, yle.rf));
        View view = this.r;
        int i = yle.Wc;
        arrayList.add(new cne(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.P, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        mtd mtdVar = new mtd();
        mtdVar.channel = mk7.k1(this.f);
        mtdVar.q = this.A0;
        mtdVar.limit = 10;
        mtdVar.max_id = 0L;
        mtdVar.min_id = 0L;
        pwb pwbVar = this.z0;
        if (pwbVar != null) {
            mtdVar.events_filter = pwbVar;
        }
        byte b = 0;
        if (this.B0 != null) {
            mtdVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                mtdVar.admins.add(mk7.w1(this.currentAccount).u1((k2d) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(mtdVar, new sg1(this, b));
    }

    public final void i1(boolean z) {
        ov ovVar = this.w;
        if (ovVar == null || this.y == null || ovVar.getChildCount() <= 0) {
            return;
        }
        int i = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : TLObject.FLAG_31;
        View view = null;
        int i2 = -1;
        for (int i3 = 0; i3 < this.w.getChildCount(); i3++) {
            View childAt = this.w.getChildAt(i3);
            this.w.getClass();
            int U = RecyclerView.U(childAt);
            if (U >= 0) {
                int top = childAt.getTop();
                if (z) {
                    if (top >= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = U;
                } else {
                    if (top <= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = U;
                }
            }
        }
        if (view != null) {
            this.Q0 = view instanceof pd2 ? ((pd2) view).getMessageObject().T : view instanceof pm1 ? ((pm1) view).getMessageObject().T : 0L;
            this.R0 = i2;
            this.S0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(dc7 dc7Var) {
        pd2 pd2Var = this.N0;
        if (pd2Var != null) {
            pd2Var.we = 0;
            pd2Var.xe = null;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0121 A[LOOP:1: B:31:0x0098->B:42:0x0121, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k1(dc7 dc7Var) {
        int i;
        int i2;
        int indexOf;
        int s0;
        dc7 messageObject;
        ArrayList arrayList = this.t0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                ih1 ih1Var = this.I;
                int i3 = ih1Var.f;
                if (K0 >= i3 && K0 < ih1Var.h) {
                    dc7 dc7Var2 = (dc7) arrayList.get(K0 - i3);
                    if (dc7Var2.U != vb2.b && dc7Var2.Q1() != 0 && !dc7Var2.E4()) {
                        i2 = K0 - this.I.f;
                        i = (dc7Var2.Q1() < dc7Var.Q1() ? 1 : 0) ^ 1;
                        this.H.b = i;
                        indexOf = arrayList.indexOf(dc7Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.H.b = i;
                            }
                            vg1 vg1Var = this.M0;
                            if (vg1Var != null) {
                                nm.r(vg1Var);
                                this.M0 = null;
                            }
                            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.L0 = dc7Var.Q1();
                            int indexOf2 = arrayList.indexOf(dc7Var) + this.I.f;
                            q1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof pd2) {
                                    dc7 messageObject2 = ((pd2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.Q1() == dc7Var.Q1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        j1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-nm.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
                                        int computeVerticalScrollRange = (this.w.computeVerticalScrollRange() - this.w.computeVerticalScrollOffset()) - this.w.computeVerticalScrollExtent();
                                        if (computeVerticalScrollRange < 0) {
                                            computeVerticalScrollRange = 0;
                                        }
                                        if (top > computeVerticalScrollRange) {
                                            top = computeVerticalScrollRange;
                                        }
                                        if (top != 0) {
                                            this.w.C0(0, top, null);
                                            this.w.setOverScrollMode(2);
                                        }
                                    }
                                } else {
                                    if ((childAt instanceof pm1) && (messageObject = ((pm1) childAt).getMessageObject()) != null && messageObject.Q1() == dc7Var.Q1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        z = true;
                                    }
                                    if (z) {
                                    }
                                }
                            }
                            if (z) {
                                return;
                            }
                            if (getParentActivity() == null) {
                                s0 = 0;
                            } else {
                                pd2 pd2Var = this.N0;
                                if (pd2Var == null) {
                                    pd2Var = new pd2(getParentActivity(), this.currentAccount);
                                    this.N0 = pd2Var;
                                }
                                bxb bxbVar = this.f;
                                pd2Var.l6 = bxbVar != null;
                                pd2Var.q6 = qe2.T(bxbVar) && bxbVar.megagroup;
                                s0 = this.N0.s0(dc7Var, null, false);
                            }
                            int max = Math.max(-nm.M(2.0f), (this.w.getMeasuredHeight() - s0) / 2);
                            j1(dc7Var);
                            jh1 jh1Var = this.P0;
                            jh1Var.a = dc7Var;
                            jh1Var.e = max;
                            t37 t37Var = this.H;
                            t37Var.b = i;
                            jh1Var.b = indexOf2;
                            jh1Var.d = max;
                            jh1Var.c = false;
                            t37Var.d(indexOf2, max, false, false);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        this.H.b = i;
        indexOf = arrayList.indexOf(dc7Var);
        if (indexOf == -1) {
        }
    }

    public final void m1(led ledVar, HashMap hashMap) {
        mk7 messagesController = getMessagesController();
        bxb bxbVar = this.f;
        dxb P0 = messagesController.P0(bxbVar.id);
        c06 c06Var = new c06(this.b0.getContext(), ledVar.invite, P0, hashMap, this, P0.id, false, qe2.T(bxbVar));
        c06Var.c2 = new j75((Object) this, (byte) 18);
        c06Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(nm.M(8.0f), nm.M(3.0f), nm.M(8.0f), nm.M(3.0f));
            this.P.setText(nm.X2(fj6.M0(2131747737, null)));
            return;
        }
        if (this.B0 != null || this.z0 != null) {
            this.O.setVisibility(8);
            this.P.setPadding(nm.M(8.0f), nm.M(3.0f), nm.M(8.0f), nm.M(3.0f));
            this.P.setText(nm.X2(fj6.M0(2131747736, null)));
            return;
        }
        this.O.setVisibility(0);
        this.P.setPadding(nm.M(16.0f), nm.M(16.0f), nm.M(16.0f), nm.M(16.0f));
        boolean z = this.f.megagroup;
        yb ybVar = this.P;
        if (z) {
            SpannableStringBuilder X2 = nm.X2(fj6.M0(2131750935, null));
            n1(X2);
            ybVar.setText(X2);
        } else {
            SpannableStringBuilder X22 = nm.X2(fj6.M0(2131750934, null));
            n1(X22);
            ybVar.setText(X22);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        Dialog dialog = this.visibleDialog;
        if (dialog instanceof DatePickerDialog) {
            dialog.dismiss();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        ex7.e().b(this, ex7.r4);
        ex7.f(this.currentAccount).b(this, ex7.j2);
        ex7.f(this.currentAccount).b(this, ex7.i2);
        ex7.f(this.currentAccount).b(this, ex7.h2);
        ex7.f(this.currentAccount).b(this, ex7.g2);
        ex7.e().b(this, ex7.I4);
        f1(true);
        utd utdVar = new utd();
        utdVar.channel = mk7.k1(this.f);
        utdVar.filter = new wwb((byte) 0);
        utdVar.offset = 0;
        utdVar.limit = ex7.d3;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(utdVar, new sg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new o00((byte) 3));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.e().n(this, ex7.r4);
        ex7.f(this.currentAccount).n(this, ex7.j2);
        ex7.f(this.currentAccount).n(this, ex7.i2);
        ex7.f(this.currentAccount).n(this, ex7.h2);
        ex7.f(this.currentAccount).n(this, ex7.g2);
        ex7.e().n(this, ex7.I4);
        this.C0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ch1 ch1Var = this.b0;
        if (ch1Var != null) {
            dxf dxfVar = ch1Var.w;
            if (dxfVar != null) {
                dxfVar.b(false);
            }
            ch1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.n0 = true;
        this.o0 = true;
        tm4 tm4Var = tm4.h;
        if (tm4Var == null || !tm4Var.b) {
            return;
        }
        tm4 t = tm4.t();
        if (t.b) {
            ud0 ud0Var = (ud0) t.e;
            int i = de0.J;
            ud0Var.b(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRemoveFromParent() {
        MediaController.x().o0(this.j0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        ch1 ch1Var = this.b0;
        if (ch1Var != null) {
            dxf dxfVar = ch1Var.w;
            if (dxfVar != null) {
                dxfVar.b(true);
            }
            ch1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            ih1 ih1Var = this.I;
            if (ih1Var != null) {
                ih1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(yle.v0(null, yle.Tc, false));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.C0.e();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        if (z) {
            this.C0.d();
        }
    }

    public final void p1() {
        ov ovVar = this.w;
        if (ovVar == null) {
            return;
        }
        int childCount = ovVar.getChildCount();
        int measuredHeight = this.w.getMeasuredHeight();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        boolean z = false;
        int i2 = Integer.MAX_VALUE;
        boolean z2 = false;
        View view = null;
        View view2 = null;
        View view3 = null;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = this.w.getChildAt(i3);
            if (childAt instanceof xd2) {
                xd2 xd2Var = (xd2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                xd2Var.f = y;
                xd2Var.h = backgroundSizeY;
            } else if (childAt instanceof pd2) {
                pd2 pd2Var = (pd2) childAt;
                int top = pd2Var.getTop();
                pd2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = pd2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                pd2Var.X3(i4, measuredHeight2 - i4, (this.b0.getHeightWithKeyboard() - nm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                dc7 messageObject = pd2Var.getMessageObject();
                if (this.h0 != null && messageObject.u4() && MediaController.x().H(messageObject)) {
                    ImageReceiver photoImage = pd2Var.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof pm1) {
                pm1 pm1Var = (pm1) childAt;
                pm1Var.h0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (pm1Var.W()) {
                    pm1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof pd2) || (childAt instanceof pm1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                dh1 dh1Var = this.H0;
                if ((dh1Var == null || (!dh1Var.a0(childAt) && !this.H0.Z(childAt))) && (childAt instanceof pm1) && ((pm1) childAt).getMessageObject().l0) {
                    if (childAt.getAlpha() != 1.0f) {
                        childAt.setAlpha(1.0f);
                    }
                    if (bottom < i2) {
                        i2 = bottom;
                        view2 = childAt;
                    }
                }
            }
        }
        ie ieVar = this.h0;
        if (ieVar != null) {
            if (z2) {
                MediaController.x().i0(true);
            } else {
                ieVar.setTranslationY((-nm.u) - 100);
                this.fragmentView.invalidate();
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null && dc7Var.u4() && this.Z) {
                    MediaController.x().i0(false);
                }
            }
        }
        if (view != null) {
            this.Q.d0((view instanceof pd2 ? ((pd2) view).getMessageObject() : ((pm1) view).getMessageObject()).k.date, false, true);
        }
        this.T = false;
        if (!(view3 instanceof pd2) && !(view3 instanceof pm1)) {
            z = true;
        }
        this.U = z;
        if (view2 == null) {
            Y0(true);
            this.Q.setTranslationY(0.0f);
            return;
        }
        if (view2.getTop() > this.w.getPaddingTop() || this.U) {
            if (view2.getAlpha() != 1.0f) {
                view2.setAlpha(1.0f);
            }
            Y0(!this.U);
        } else {
            if (view2.getAlpha() != 0.0f) {
                view2.setAlpha(0.0f);
            }
            AnimatorSet animatorSet = this.V;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.V = null;
            }
            if (this.Q.getTag() == null) {
                this.Q.setTag(1);
            }
            if (this.Q.getAlpha() != 1.0f) {
                this.Q.setAlpha(1.0f);
            }
            this.T = true;
        }
        int bottom2 = view2.getBottom() - this.w.getPaddingTop();
        if (bottom2 <= this.Q.getMeasuredHeight() || bottom2 >= (this.Q.getMeasuredHeight() << 1)) {
            this.Q.setTranslationY(0.0f);
        } else {
            this.Q.setTranslationY(((-r0.getMeasuredHeight()) << 1) + bottom2);
        }
    }

    public final void q1() {
        ov ovVar = this.w;
        if (ovVar != null) {
            int childCount = ovVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof pd2) {
                    pd2 pd2Var = (pd2) childAt;
                    dc7 messageObject = pd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.D()) {
                            pd2Var.setDrawSelectionBackground(false);
                            pd2Var.B3(false, true);
                            pd2Var.D3(false, false, true);
                        }
                        pd2Var.setHighlighted(this.L0 != Integer.MAX_VALUE && messageObject.Q1() == this.L0);
                        if (this.L0 != Integer.MAX_VALUE) {
                            vg1 vg1Var = this.M0;
                            if (vg1Var != null) {
                                nm.r(vg1Var);
                            }
                            vg1 vg1Var2 = new vg1(this, r5 ? (byte) 1 : (byte) 0);
                            this.M0 = vg1Var2;
                            nm.i3(vg1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.A0)) {
                            pd2Var.K3(null);
                        } else {
                            pd2Var.K3(this.A0);
                        }
                        pd2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof pm1) {
                    pm1 pm1Var = (pm1) childAt;
                    pm1Var.setMessageObject(pm1Var.getMessageObject());
                    pm1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                }
            }
        }
    }
}
