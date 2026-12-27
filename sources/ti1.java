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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ti1 extends e implements m28 {
    public static int U0 = 10;
    public static final int[] V0 = {q28.V, q28.r, q28.s, q28.C, q28.I0};
    public String A0;
    public dv6 B0;
    public final pp C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final ii1 G0;
    public v87 H;
    public li1 H0;
    public qi1 I;
    public final ArrayList I0;
    public TextView J;
    public final dv6 J0;
    public xx1 K;
    public gi1 K0;
    public FrameLayout L;
    public int L0;
    public vb2 M;
    public bi1 M0;
    public LinearLayout N;
    public vf2 N0;
    public ImageView O;
    public int O0;
    public ac P;
    public final si1 P0;
    public yn1 Q;
    public long Q0;
    public t7 R;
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
    public final fb5 a;
    public h22 a0;
    public final go0 b;
    public ri1 b0;
    public final go0 c;
    public hh7 c0;
    public final jx3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final TLRPC.Chat f;
    public ImageView f0;
    public j4b g0;
    public final ArrayList h;
    public me h0;
    public gz i0;
    public TextureView j0;
    private Path k0;
    public int l0;
    public int m0;
    public FrameLayout n;
    public boolean n0;
    public boolean o0;
    public final dv6 p0;
    public final dv6 q0;
    public View r;
    public final HashMap r0;
    public RadialProgressView s;
    public final ArrayList s0;
    public final ArrayList t0;
    public final HashSet u0;
    public boolean v0;
    public cw w;
    public boolean w0;
    public UndoView x;
    public boolean x0;
    public yt y;
    public ArrayList y0;
    public s0c z0;

    public ti1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new dv6();
        this.q0 = new dv6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new pp(V0);
        this.D0 = new HashMap();
        this.G0 = new ii1(this);
        this.I0 = new ArrayList();
        this.J0 = new dv6();
        this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.P0 = new si1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        da5 da5Var = this.glassEngine;
        da5Var.a = new zh1(this);
        fb5 fb5Var = new fb5();
        this.a = fb5Var;
        go0 go0Var = new go0(fb5Var, fb5Var, fb5Var);
        this.b = go0Var;
        go0Var.j = da5Var;
        if (Build.VERSION.SDK_INT < 31 || !pwa.f()) {
            this.d = null;
            this.e = 0;
            go0 go0Var2 = new go0(fb5Var, fb5Var, fb5Var);
            this.c = go0Var2;
            go0Var2.j = this.glassEngine;
        } else {
            jx3 jx3Var = new jx3(false);
            this.d = jx3Var;
            this.glassEngine.a(jx3Var);
            eb5 eb5Var = new eb5(fb5Var);
            eb5Var.d = jx3Var;
            eb5Var.e = -3;
            eb5Var.f = fb5Var;
            if (gl6.e(262144)) {
                eb5 eb5Var2 = new eb5(fb5Var);
                eb5Var2.d = jx3Var;
                eb5Var2.e = -2;
                eb5Var2.f = fb5Var;
                go0 go0Var3 = new go0(eb5Var2, eb5Var2, eb5Var2);
                this.c = go0Var3;
                go0Var3.j = this.glassEngine;
                int M = gl6.e(262144) ? an.M(8.0f) : an.M(48.0f);
                go0Var3.d = M;
                go0Var3.e = M;
                go0Var3.k = true;
                this.e = 0;
            } else {
                go0 go0Var4 = new go0(eb5Var, eb5Var, eb5Var);
                this.c = go0Var4;
                go0Var4.j = this.glassEngine;
                int M2 = gl6.e(262144) ? an.M(8.0f) : an.M(48.0f);
                go0Var4.d = M2;
                go0Var4.e = M2;
                this.e = an.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static o89 X0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (gr2 gr2Var : (gr2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), gr2.class)) {
            if (gr2Var != null) {
                Drawable drawable = gr2Var.c;
                if (drawable instanceof o89) {
                    return (o89) drawable;
                }
            }
        }
        return null;
    }

    public static void l1(int i, hh7 hh7Var) {
        if (hh7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = hh7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = hh7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            hh7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = oo6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        hh7Var.w5();
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = an.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            sx1.p();
            spannableStringBuilder.setSpan(sx1.g(an.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final hh7 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        hh7 hh7Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            if (i >= arrayList2.size()) {
                hh7Var = null;
                break;
            }
            hh7Var = (hh7) arrayList2.get(i);
            if (hh7Var != null && hh7Var.U == wd2.b && hh7Var.J0 == j) {
                break;
            }
            i++;
        }
        if (hh7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((hh7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                lk4.g(e, true);
            }
            hh7Var = new hh7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
        hh7Var.U = wd2.b;
        if (!z2 || arrayList.size() <= 1) {
            hh7Var.J0 = -1L;
        } else {
            hh7Var.J0 = j;
        }
        byte b3 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hh7.R5(oo6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new k20(b3)).distinct().map(new ai1(this, b)).filter(new yi(b3)).limit(4L).toArray())), "un1", b2));
        if (z2 && arrayList.size() > 1) {
            o89 X0 = X0(hh7Var.v);
            if (X0 == null) {
                X0 = new o89(oo6.M0(z ? 2131750959 : 2131750958, null));
                Typeface o = an.o();
                hp hpVar = X0.a;
                hpVar.x(o);
                hpVar.w(an.M(10.0f));
                if (X0.c != -1) {
                    X0.c = -1;
                    X0.invalidateSelf();
                }
                X0.a(503316480);
            } else {
                X0.a.t(oo6.M0(z ? 2131750959 : 2131750958, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), an.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new gr2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        hh7Var.v = spannableStringBuilder;
        hh7 hh7Var2 = arrayList.size() > 0 ? (hh7) w50.g(1, arrayList) : null;
        if (hh7Var2 != null) {
            long j3 = hh7Var2.T;
            dv6 dv6Var = this.J0;
            if (!dv6Var.d(j3)) {
                long j4 = hh7Var2.T;
                int i2 = U0;
                U0 = i2 + 1;
                dv6Var.k(j4, Integer.valueOf(i2));
            }
            hh7Var.m1 = ((Integer) dv6Var.f(hh7Var2.T)).intValue();
        }
        return hh7Var;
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
        TLRPC.Chat chat = this.f;
        if (!chat.megagroup || this.y0 == null || !xg2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.y0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.y0.get(i);
            if (hh7.F1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void S0(hh7 hh7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(R.string.AppName, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
        if (hh7Var.D == 3) {
            dfVar.X = oo6.M0(2131747747, null);
        } else {
            dfVar.X = oo6.a0(null, null, 2131747774, hh7Var.I0().mime_type);
        }
        showDialog(dfVar);
    }

    public final void T0(boolean z) {
        yt ytVar = this.y;
        if (ytVar == null || this.n0) {
            return;
        }
        int K0 = ytVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.I.getClass();
            if (K0 > (z ? 4 : 1) || this.w0 || this.v0) {
                return;
            }
            f1(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (c57.e0(r1.currentAccount).E0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (c57.e0(r1.currentAccount).R.containsKey(r10.short_name) == false) goto L89;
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
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        Integer num4;
        String str2;
        TLRPC.Message message;
        TLRPC.User b2;
        ti1 ti1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        hh7 messageObject = view instanceof vf2 ? ((vf2) view).getMessageObject() : view instanceof yn1 ? ((yn1) view).getMessageObject() : null;
        if (messageObject == null) {
            return false;
        }
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = messageObject.L1;
        int i = messageObject.D;
        if (i != 6) {
            if (i == 10 || i == 11 || i == 16) {
                num = 5;
                num2 = 10;
                if (messageObject.i1() != 0) {
                    c = 1;
                }
            } else {
                if (hh7.d5(messageObject.k)) {
                    num = 5;
                } else if (messageObject.E4() || messageObject.T2()) {
                    num = 5;
                    TLRPC.InputStickerSet n1 = hh7.n1(messageObject.k);
                    if (n1 instanceof TLRPC.TL_inputStickerSetID) {
                        num2 = 10;
                    } else {
                        num2 = 10;
                        if (n1 instanceof TLRPC.TL_inputStickerSetShortName) {
                        }
                        c = 2;
                    }
                } else {
                    if (messageObject.s4()) {
                        if (messageObject.s4()) {
                            boolean z2 = z31.a;
                        }
                        if (messageObject.D != 12) {
                            num = 5;
                            num2 = 10;
                            c = '\b';
                        } else {
                            num = 5;
                            num2 = 10;
                            if (messageObject.R3()) {
                                c = 3;
                            }
                            c = 2;
                        }
                    }
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.I0() != null || messageObject.U3() || hh7.X4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            gk4 fileLoader = ti1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (gk4.P(message2, false, true).exists()) {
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
            ti1Var.c0 = messageObject;
            if (ti1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            hh7 hh7Var = messageObject;
            TLRPC.Chat chat = ti1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        q56 q56Var = new q56(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().P0(chat.id), null, this, chat.id, false, xg2.V(chat));
                        q56Var.d2 = false;
                        q56Var.show();
                        return true;
                    }
                }
                ti1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != ti1Var.getMessagesController().R3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof yn1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = ti1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(ti1Var.getThemedColor(fqd.pj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, an.M(10.0f), an.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) oo6.M0(2131750918, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) oo6.M0(2131752454, null));
                        spannableStringBuilder.setSpan(new t51(ti1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        p51 I = w51.b0(ti1Var).I(R.raw.msg_antispam, oo6.M0(2131752397, null), an.L2(oo6.M0(2131752398, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    w50.t(null, 2131745781, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            hh7 hh7Var2 = ti1Var.c0;
            if (hh7Var2.D == 0 || hh7Var2.z != null) {
                w50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = ti1Var.c0.L1;
                if (tL_channelAdminLogEvent3 != null) {
                    TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction2 = tL_channelAdminLogEvent3.action;
                    if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeStickerSet) {
                        TLRPC.TL_channelAdminLogEventActionChangeStickerSet tL_channelAdminLogEventActionChangeStickerSet = (TLRPC.TL_channelAdminLogEventActionChangeStickerSet) channelAdminLogEventAction2;
                        TLRPC.InputStickerSet inputStickerSet = tL_channelAdminLogEventActionChangeStickerSet.new_stickerset;
                        if (inputStickerSet == null || (inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty)) {
                            inputStickerSet = tL_channelAdminLogEventActionChangeStickerSet.prev_stickerset;
                        }
                        TLRPC.InputStickerSet inputStickerSet2 = inputStickerSet;
                        if (inputStickerSet2 != null) {
                            showDialog(new cnb(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        np5 np5Var = new np5(chat.id, 0);
                        TLRPC.ChatFull P0 = ti1Var.getMessagesController().P0(chat.id);
                        if (P0 != null) {
                            np5Var.r0(P0);
                            ti1Var.presentFragment(np5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && xg2.y(13, chat)) {
                        gn2 gn2Var = new gn2(ti1Var.getParentActivity(), chat);
                        gn2Var.u1 = new ei1(ti1Var);
                        ti1Var.showDialog(gn2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = ti1Var.c0.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && hh7.Y3(messageMedia.webpage.document)) {
                    w50.u(null, 2131745492, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    w50.t(null, 2131754170, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(oo6.M0(2131745493, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(oo6.M0(2131745015, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        w50.t(null, 2131754168, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(oo6.M0(2131745493, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(oo6.M0(2131745015, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        w50.u(null, 2131745491, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(oo6.M0(2131745493, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(oo6.M0(2131745015, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = ti1Var.c0.k;
                        if (hh7.r1(message3) == null || !hh7.Q3(hh7.r1(message3).document)) {
                            arrayList.add(oo6.M0(2131754362, null));
                        } else {
                            arrayList.add(oo6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = ti1Var.c0.k.media.user_id;
                        TLRPC.User b22 = j != 0 ? wp7.w1(ti1Var.currentAccount).b2(Long.valueOf(j)) : null;
                        if (b22 != null && b22.id != aee.h(ti1Var.currentAccount).e() && a03.r(ti1Var.currentAccount).j0.get(Long.valueOf(b22.id)) == null) {
                            w50.t(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(ti1Var.c0.k.media.phone_number)) {
                            w50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(oo6.M0(2131752577, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (hh7.X4(ti1Var.c0.k)) {
                w50.u(null, 2131745491, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(oo6.M0(2131745015, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (ti1Var.c0.U3()) {
                    w50.u(null, 2131745473, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(oo6.M0(2131745015, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (ti1Var.c0.I0() != null) {
                        if (hh7.Y3(ti1Var.c0.I0())) {
                            str2 = null;
                            w50.u(null, 2131745492, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        w50.u(str2, 2131745493, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(oo6.M0(2131745015, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        w50.u(null, 2131745491, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            ci1 ci1Var = new ci1(ti1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (xg2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = hh7Var.k) != null && message.from_id != null && (b2 = ti1Var.getMessagesController().b2(Long.valueOf(ti1Var.c0.k.from_id.user_id))) != null && !nee.D(b2)) {
                    ti1Var.getMessagesController().M0(chat, b2, new yw0(ti1Var, arrayList, arrayList3, arrayList2, ci1Var, (byte) 2));
                    return true;
                }
            }
            ci1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        ti1Var.c0 = messageObject;
        if (ti1Var.getParentActivity() != null) {
        }
    }

    public final TextureView V0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.h0 == null) {
            me meVar = new me((byte) 7, (Context) getParentActivity(), (Object) this);
            this.h0 = meVar;
            meVar.setOutlineProvider(new sk((byte) 2));
            this.h0.setClipToOutline(true);
            this.h0.setWillNotDraw(false);
            this.h0.setVisibility(4);
            gz gzVar = new gz(getParentActivity());
            this.i0 = gzVar;
            gzVar.setBackgroundColor(0);
            if (z) {
                this.h0.addView(this.i0, hyg.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, hyg.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            ri1 ri1Var = this.b0;
            me meVar2 = this.h0;
            int i = an.u;
            ri1Var.addView(meVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.h0.setVisibility(4);
        this.i0.setDrawingReady(false);
        return this.j0;
    }

    public final void W0() {
        ArrayList arrayList;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2;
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
            hh7 hh7Var = (hh7) arrayList4.get(i);
            long j = (hh7Var == null || (tL_channelAdminLogEvent2 = hh7Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (hh7Var.m1 <= 0) {
                int i2 = U0;
                U0 = i2 + 1;
                hh7Var.m1 = i2;
            }
            int i3 = i + 1;
            hh7 hh7Var2 = i3 < arrayList4.size() ? (hh7) arrayList4.get(i3) : null;
            long j2 = (hh7Var2 == null || (tL_channelAdminLogEvent = hh7Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(hh7Var);
            } else {
                arrayList2.add(hh7Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = hh7Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((hh7) arrayList3.get(size2)).U == wd2.b; size2--) {
                    arrayList6.add((hh7) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    hh7 hh7Var3 = (hh7) w50.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.A0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(hh7Var3.T);
                    HashSet hashSet = this.u0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            l1(0, (hh7) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        l1(arrayList3.size() - 1, hh7Var3);
                        arrayList2.add(hh7Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = hh7Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        hh7Var3.M1 = true;
                        this.I.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.I.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = hh7Var.T;
                    hh7 Q0 = Q0(j3, hh7Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(Q0);
                }
                if (!arrayList6.isEmpty()) {
                    hh7 hh7Var4 = (hh7) w50.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(Q0(hh7Var4.T, hh7Var4.L1.user_id, arrayList6, true, false));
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
            this.V.addListener(new k01(this, (byte) 6));
            this.V.setStartDelay(500L);
            this.V.start();
        }
    }

    public final void Z0(int i) {
        jx3 jx3Var;
        if (Build.VERSION.SDK_INT < 31 || (jx3Var = this.d) == null) {
            return;
        }
        if (wzf.a(i, 4)) {
            na5 e = this.glassEngine.e();
            e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
            jx3Var.h(e);
        }
        ri1 ri1Var = this.b0;
        Objects.requireNonNull(ri1Var);
        jx3Var.e(new sd0(ri1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [hh7, org.telegram.tgnet.TLRPC$ChannelParticipant] */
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
        TLRPC.Chat O0;
        File file;
        TLRPC.User b2;
        if (this.c0 == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        gi1 gi1Var = this.K0;
        if (gi1Var != null) {
            gi1Var.dismiss();
        }
        hh7 hh7Var = this.c0;
        if (hh7Var != null) {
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
                    String str = hh7Var.k.attachPath;
                    if (str != null && str.length() > 0 && !wr1.t(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        gk4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.c0.k;
                        fileLoader.getClass();
                        str = gk4.P(message, false, true).toString();
                    }
                    int i2 = this.c0.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || z31.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.c0 = null;
                            this.d0 = null;
                            return;
                        }
                        MediaController.b0(str, getParentActivity(), this.c0.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = hh7Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.c0.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        gk4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.c0.k;
                        fileLoader2.getClass();
                        File P = gk4.P(message2, false, true);
                        if (P.exists()) {
                            file = P;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            yt ytVar = this.y;
                            if (ytVar != null) {
                                if (ytVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.l0 = K0;
                                    zm9 zm9Var = (zm9) this.w.N(K0);
                                    if (zm9Var != null) {
                                        this.m0 = zm9Var.a.getTop();
                                    } else {
                                        this.l0 = -1;
                                    }
                                } else {
                                    this.l0 = -1;
                                }
                            }
                            eqd r = fqd.r(file, this.c0.M0(), null, true);
                            if (r != null) {
                                presentFragment(new atd(r));
                            } else {
                                this.l0 = -1;
                                if (getParentActivity() == null) {
                                    this.c0 = null;
                                    this.d0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = oo6.M0(R.string.AppName, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = oo6.M0(2131748842, null);
                                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                                showDialog(dfVar);
                            }
                        } else if (oo6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M02 = oo6.M0(R.string.AppName, null);
                            df dfVar2 = alertDialog$Builder2.a;
                            dfVar2.V = M02;
                            dfVar2.X = oo6.M0(2131748843, null);
                            alertDialog$Builder2.j(oo6.M0(2131747396, null), null);
                            showDialog(dfVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = hh7Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !wr1.t(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        gk4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.c0.k;
                        fileLoader3.getClass();
                        str3 = gk4.P(message3, false, true).toString();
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, oo6.M0(2131745015, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new cnb(getParentActivity(), this, hh7.n1(this.c0.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !z31.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String D = gk4.D(this.c0.I0());
                                if (TextUtils.isEmpty(D)) {
                                    D = this.c0.W0();
                                }
                                String str4 = D;
                                String str5 = this.c0.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !wr1.t(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    gk4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.c0.k;
                                    fileLoader4.getClass();
                                    str5 = gk4.P(message4, false, true).toString();
                                }
                                MediaController.b0(str5, getParentActivity(), this.c0.U3() ? 3 : 2, str4, this.c0.I0() != null ? this.c0.I0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            break;
                        case 11:
                            wp7.w1(this.currentAccount).L4(this.c0, hh7Var.I0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.c0.k.media.user_id);
                                    bundle.putString("phone", this.c0.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new sy2(bundle));
                                    break;
                                case 16:
                                    an.g(hh7Var.k.media.phone_number);
                                    w51.b0(this).i(oo6.M0(2131746860, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.c0.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        lk4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.d0 != null) {
                                                TLRPC.User b22 = getMessagesController().b2(Long.valueOf(cm3.n(this.d0.peer)));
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
                                                getMessagesController().h5(chat.id, b22, null, this.d0.banned_rights, true, getFragmentForAlert(1), new a31(this, b22, (byte) 21));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            wxc wxcVar = new wxc();
                                            wxcVar.channel = getMessagesController().j1(chat.id);
                                            wxcVar.msg_id = this.c0.P1();
                                            getConnectionsManager().sendRequest(wxcVar, new yh1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().d0(chat.id, getMessagesController().q1(this.c0.k.from_id), false, new bi1(this, b));
                                            if ((this.c0.k.from_id instanceof TLRPC.TL_peerUser) && w51.a(this) && (b2 = getMessagesController().b2(Long.valueOf(this.c0.k.from_id.user_id))) != null) {
                                                w51.D(this, b2, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = hh7Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !wr1.t(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        gk4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.c0.k;
                        fileLoader5.getClass();
                        str6 = gk4.P(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || z31.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.c0 = null;
                        this.d0 = null;
                        return;
                    }
                    MediaController.b0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long d1 = hh7Var.d1();
                if (0 != d1) {
                    if (d1 > 0) {
                        TLRPC.User b23 = wp7.w1(this.currentAccount).b2(Long.valueOf(d1));
                        if (b23 != null) {
                            spannableStringBuilder.append((CharSequence) a03.m(0, b23.first_name, b23.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (d1 < 0 && (O0 = wp7.w1(this.currentAccount).O0(Long.valueOf(-d1))) != null) {
                        spannableStringBuilder.append((CharSequence) O0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(hh7Var.v)) {
                    spannableStringBuilder.append((CharSequence) hh7Var.k.message);
                } else {
                    spannableStringBuilder.append(hh7Var.v);
                }
                an.g(spannableStringBuilder);
                w51.b0(this).i(oo6.M0(2131748228, null)).j();
            }
            this.c0 = r8;
            this.d0 = r8;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.qj));
        hashSet.add(Integer.valueOf(fqd.pj));
        hashSet.add(Integer.valueOf(fqd.oj));
        hashSet.add(Integer.valueOf(fqd.qf));
        hashSet.add(Integer.valueOf(fqd.pf));
        hashSet.add(Integer.valueOf(fqd.Ac));
        hashSet.add(Integer.valueOf(fqd.bf));
        hashSet.add(Integer.valueOf(fqd.Cc));
        hashSet.add(Integer.valueOf(fqd.Bc));
        hashSet.add(Integer.valueOf(fqd.df));
        hashSet.add(Integer.valueOf(fqd.cf));
        hashSet.add(Integer.valueOf(fqd.gd));
        hashSet.add(Integer.valueOf(fqd.Ue));
        hashSet.add(Integer.valueOf(fqd.fd));
        hashSet.add(Integer.valueOf(fqd.Te));
        hashSet.add(Integer.valueOf(fqd.Bb));
        hashSet.add(Integer.valueOf(fqd.zc));
        hashSet.add(Integer.valueOf(fqd.Ab));
        hashSet.add(Integer.valueOf(fqd.yc));
        hashSet.add(Integer.valueOf(fqd.Lb));
        hashSet.add(Integer.valueOf(fqd.Fd));
        hashSet.add(Integer.valueOf(fqd.ve));
        hashSet.add(Integer.valueOf(fqd.wc));
        hashSet.add(Integer.valueOf(fqd.ue));
        hashSet.add(Integer.valueOf(fqd.vc));
        hashSet.add(Integer.valueOf(fqd.te));
        hashSet.add(Integer.valueOf(fqd.uc));
        hashSet.add(Integer.valueOf(fqd.se));
        hashSet.add(Integer.valueOf(fqd.tc));
        hashSet.add(Integer.valueOf(fqd.re));
        hashSet.add(Integer.valueOf(fqd.sc));
        hashSet.add(Integer.valueOf(fqd.qe));
        hashSet.add(Integer.valueOf(fqd.rc));
        hashSet.add(Integer.valueOf(fqd.pe));
        hashSet.add(Integer.valueOf(fqd.qc));
        hashSet.add(Integer.valueOf(fqd.oe));
        hashSet.add(Integer.valueOf(fqd.pc));
        hashSet.add(Integer.valueOf(fqd.ne));
        hashSet.add(Integer.valueOf(fqd.oc));
        hashSet.add(Integer.valueOf(fqd.me));
        hashSet.add(Integer.valueOf(fqd.nc));
        hashSet.add(Integer.valueOf(fqd.le));
        hashSet.add(Integer.valueOf(fqd.mc));
        hashSet.add(Integer.valueOf(fqd.ke));
        hashSet.add(Integer.valueOf(fqd.lc));
        hashSet.add(Integer.valueOf(fqd.je));
        hashSet.add(Integer.valueOf(fqd.kc));
        hashSet.add(Integer.valueOf(fqd.ge));
        hashSet.add(Integer.valueOf(fqd.ie));
        hashSet.add(Integer.valueOf(fqd.he));
        hashSet.add(Integer.valueOf(fqd.fe));
        hashSet.add(Integer.valueOf(fqd.gc));
        hashSet.add(Integer.valueOf(fqd.ee));
        hashSet.add(Integer.valueOf(fqd.fc));
        hashSet.add(Integer.valueOf(fqd.de));
        hashSet.add(Integer.valueOf(fqd.ec));
        hashSet.add(Integer.valueOf(fqd.ce));
        hashSet.add(Integer.valueOf(fqd.Wb));
        hashSet.add(Integer.valueOf(fqd.ae));
        hashSet.add(Integer.valueOf(fqd.Yb));
        hashSet.add(Integer.valueOf(fqd.Zd));
        hashSet.add(Integer.valueOf(fqd.dc));
        hashSet.add(Integer.valueOf(fqd.Yd));
        hashSet.add(Integer.valueOf(fqd.Vd));
        hashSet.add(Integer.valueOf(fqd.cc));
        hashSet.add(Integer.valueOf(fqd.Ud));
        hashSet.add(Integer.valueOf(fqd.bc));
        hashSet.add(Integer.valueOf(fqd.Td));
        hashSet.add(Integer.valueOf(fqd.Sd));
        hashSet.add(Integer.valueOf(fqd.Sb));
        hashSet.add(Integer.valueOf(fqd.Od));
        hashSet.add(Integer.valueOf(fqd.Rb));
        hashSet.add(Integer.valueOf(fqd.Nd));
        hashSet.add(Integer.valueOf(fqd.Md));
        hashSet.add(Integer.valueOf(fqd.Qb));
        hashSet.add(Integer.valueOf(fqd.Ld));
        hashSet.add(Integer.valueOf(fqd.Pb));
        hashSet.add(Integer.valueOf(fqd.Kd));
        hashSet.add(Integer.valueOf(fqd.Ob));
        hashSet.add(Integer.valueOf(fqd.Jd));
        hashSet.add(Integer.valueOf(fqd.Id));
        hashSet.add(Integer.valueOf(fqd.Gd));
        hashSet.add(Integer.valueOf(fqd.Cd));
        hashSet.add(Integer.valueOf(fqd.Kb));
        hashSet.add(Integer.valueOf(fqd.Bd));
        hashSet.add(Integer.valueOf(fqd.Jb));
        hashSet.add(Integer.valueOf(fqd.zd));
        hashSet.add(Integer.valueOf(fqd.yd));
        hashSet.add(Integer.valueOf(fqd.xd));
        hashSet.add(Integer.valueOf(fqd.wd));
        hashSet.add(Integer.valueOf(fqd.Ib));
        hashSet.add(Integer.valueOf(fqd.vd));
        hashSet.add(Integer.valueOf(fqd.ud));
        hashSet.add(Integer.valueOf(fqd.td));
        hashSet.add(Integer.valueOf(fqd.rd));
        hashSet.add(Integer.valueOf(fqd.qd));
        hashSet.add(Integer.valueOf(fqd.ka));
        hashSet.add(Integer.valueOf(fqd.l7));
        hashSet.add(Integer.valueOf(fqd.tb));
        hashSet.add(Integer.valueOf(fqd.pd));
        hashSet.add(Integer.valueOf(fqd.od));
        hashSet.add(Integer.valueOf(fqd.Hb));
        hashSet.add(Integer.valueOf(fqd.Gb));
        hashSet.add(Integer.valueOf(fqd.nd));
        hashSet.add(Integer.valueOf(fqd.md));
        hashSet.add(Integer.valueOf(fqd.ld));
        hashSet.add(Integer.valueOf(fqd.Fb));
        hashSet.add(Integer.valueOf(fqd.Eb));
        hashSet.add(Integer.valueOf(fqd.kd));
        hashSet.add(Integer.valueOf(fqd.jd));
        hashSet.add(Integer.valueOf(fqd.id));
        hashSet.add(Integer.valueOf(fqd.Db));
        hashSet.add(Integer.valueOf(fqd.Cb));
        hashSet.add(Integer.valueOf(fqd.dd));
        hashSet.add(Integer.valueOf(fqd.xb));
        hashSet.add(Integer.valueOf(fqd.wb));
        hashSet.add(Integer.valueOf(fqd.vb));
        hashSet.add(Integer.valueOf(fqd.ub));
        hashSet.add(Integer.valueOf(fqd.Sc));
        hashSet.add(Integer.valueOf(fqd.Rc));
        hashSet.add(Integer.valueOf(fqd.Qc));
        hashSet.add(Integer.valueOf(fqd.Pc));
        hashSet.add(Integer.valueOf(fqd.Xc));
        hashSet.add(Integer.valueOf(fqd.Wc));
        hashSet.add(Integer.valueOf(fqd.Vc));
        hashSet.add(Integer.valueOf(fqd.Uc));
        hashSet.add(Integer.valueOf(fqd.mb));
        hashSet.add(Integer.valueOf(fqd.qb));
        hashSet.add(Integer.valueOf(fqd.pb));
        hashSet.add(Integer.valueOf(fqd.ob));
        hashSet.add(Integer.valueOf(fqd.lb));
        hashSet.add(Integer.valueOf(fqd.nb));
        hashSet.add(Integer.valueOf(fqd.na));
        hashSet.add(Integer.valueOf(fqd.Oc));
        hashSet.add(Integer.valueOf(fqd.la));
        hashSet.add(Integer.valueOf(fqd.i8));
        hashSet.add(Integer.valueOf(fqd.h8));
        hashSet.add(Integer.valueOf(fqd.g8));
        hashSet.add(Integer.valueOf(fqd.f8));
        hashSet.add(Integer.valueOf(fqd.e8));
        hashSet.add(Integer.valueOf(fqd.d8));
        hashSet.add(Integer.valueOf(fqd.c8));
        hashSet.add(Integer.valueOf(fqd.O7));
        hashSet.add(Integer.valueOf(fqd.N7));
        hashSet.add(Integer.valueOf(fqd.M7));
        hashSet.add(Integer.valueOf(fqd.L7));
        hashSet.add(Integer.valueOf(fqd.K7));
        hashSet.add(Integer.valueOf(fqd.J7));
        hashSet.add(Integer.valueOf(fqd.I7));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.v8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        ArrayList arrayList4 = arrayList;
        if (arrayList4.isEmpty() || getParentActivity() == null) {
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, getResourceProvider(), getParentActivity());
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(an.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        hrd.h(fqd.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), hyg.o(-1, 8));
            } else {
                c8 c8Var = new c8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                c8Var.setMinimumWidth(an.M(200.0f));
                c8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    c8Var.d(getThemedColor(fqd.k7), getThemedColor(fqd.j7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8Var.setOnClickListener(new dh((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        fi1 fi1Var = new fi1(this, this.b0.getContext(), (byte) 0);
        fi1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, hyg.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        fi1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        gi1 gi1Var = new gi1(this, fi1Var);
        this.K0 = gi1Var;
        gi1Var.e = true;
        gi1Var.c = (short) 220;
        gi1Var.setOutsideTouchable(true);
        this.K0.setClippingEnabled(true);
        this.K0.setAnimationStyle(R.style.PopupContextAnimation);
        this.K0.setFocusable(true);
        fi1Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
        this.K0.setInputMethodMode(2);
        this.K0.setSoftInputMode(48);
        this.K0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - fi1Var.getMeasuredWidth()) + rect.left) - an.M(28.0f);
        if (left < an.M(6.0f)) {
            left = an.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - an.M(6.0f)) - fi1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - an.M(6.0f)) - fi1Var.getMeasuredWidth();
        }
        if (an.S1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.b0.getHeight();
        int M = an.M(48.0f) + fi1Var.getMeasuredHeight();
        int J = this.b0.J();
        if (J > an.M(20.0f)) {
            height += J;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > an.M(240.0f)) {
                i += an.M(240.0f) - M;
            }
            if (i < this.w.getY() + an.M(24.0f)) {
                i = (int) (this.w.getY() + an.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - an.M(8.0f)) {
                    i = i3 - an.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : an.m;
        }
        fi1Var.setMaxHeight(height - i);
        this.K0.showAtLocation(this.w, 51, left, i);
        this.K0.b();
    }

    public final void c1(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull P0;
        if (tL_error == null) {
            hhc hhcVar = (hhc) tLObject;
            getMessagesController().q4(hhcVar.users, false);
            getMessagesController().j4(hhcVar.chats, false);
            this.y0 = hhcVar.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (P0 = getMessagesController().P0(chat.id)) != null && P0.antispam) {
                hi1 hi1Var = new hi1();
                hi1Var.user_id = getMessagesController().R3;
                hi1Var.peer = getMessagesController().C1(hi1Var.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().b2(Long.valueOf(j)) == null) {
                    kid kidVar = new kid();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    kidVar.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(kidVar, new yh1(this, (byte) 1));
                }
                this.y0.add(0, hi1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).V0(this.y0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new vf2(context, this.currentAccount));
            }
        }
        this.Y = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        fqd.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!an.S1());
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        vb2 vb2Var = new vb2(context, null, false, null);
        this.M = vb2Var;
        cv1 cv1Var = vb2Var.h;
        if (cv1Var != null) {
            cv1Var.setTextSizePx(an.M(17.5f));
        }
        cv1 cv1Var2 = vb2Var.r;
        if (cv1Var2 != null) {
            cv1Var2.setTextSizePx(an.M(13.5f));
        }
        vb2Var.p0 = true;
        this.M.setOccupyStatusBar(!an.S1());
        this.actionBar.addView(this.M, 0, hyg.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new h40(this, b2);
        this.R = a;
        a.setSearchFieldHint(oo6.M0(2131745398, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        vb2 vb2Var2 = this.M;
        TLRPC.Chat chat = this.f;
        vb2Var2.setTitle(chat.title);
        this.M.setSubtitle(oo6.M0(2131750997, null));
        this.M.setChatAvatar(chat);
        ki1 ki1Var = new ki1(this, context);
        this.fragmentView = ki1Var;
        this.b0 = ki1Var;
        ki1Var.setOccupyStatusBar(!an.S1());
        this.b0.O(fqd.q0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        mo0 p = d0g.p(this.resourceProvider);
        go0 go0Var = this.c;
        aVar.U(go0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, hyg.e(-1, -2, 17));
        this.L.setOnTouchListener(new s8((byte) 22));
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
        this.N.addView(this.O, hyg.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new ac(context, (byte) 14);
        this.N.setBackground(fqd.f0(an.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        ac acVar = this.P;
        int i2 = fqd.Tc;
        hrd.X(acVar, i2, null);
        this.P.setPadding(an.M(8.0f), an.M(5.0f), an.M(8.0f), an.M(5.0f));
        this.N.addView(this.P, hyg.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, hyg.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        cw cwVar = new cw((byte) 5, context, (Object) this);
        this.w = cwVar;
        cwVar.setOnItemClickListener(new vv6(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        cw cwVar2 = this.w;
        qi1 qi1Var = new qi1(this, context);
        this.I = qi1Var;
        cwVar2.setAdapter(qi1Var);
        this.w.setClipToPadding(false);
        cw cwVar3 = this.w;
        int i3 = an.m;
        int i4 = this.e;
        cwVar3.setPadding(0, an.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, an.M(60.0f) + i4 + an.n);
        cw cwVar4 = this.w;
        li1 li1Var = new li1(this, this.w, this.resourceProvider);
        this.H0 = li1Var;
        cwVar4.setItemAnimator(li1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        yt ytVar = new yt(this);
        this.y = ytVar;
        ytVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        v87 v87Var = new v87(this.w, this.y);
        this.H = v87Var;
        v87Var.h = new zh1(this);
        v87Var.i = this.P0;
        this.b0.addView(this.w, hyg.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        h22 h22Var = new h22(context);
        this.a0 = h22Var;
        h22Var.setup(this.b);
        this.a0.setFadeZoneTop(an.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + an.m);
        this.a0.setFadeHeightTop(an.M(60.0f));
        this.a0.setFadeZoneBottom(an.M(7.0f) + an.M(44.0f) + an.M(9.0f) + an.n);
        this.a0.setFadeHeightBottom(an.M(60.0f));
        this.b0.addView(this.a0, hyg.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, hyg.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(fqd.f0(an.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, hyg.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(an.M(28.0f));
        this.s.setProgressColor(fqd.v0(null, i2, false));
        this.n.addView(this.s, hyg.e(32, 32, 17));
        yn1 yn1Var = new yn1(context);
        this.Q = yn1Var;
        yn1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, hyg.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        bqd bqdVar = this.resourceProvider;
        xx1 xx1Var = new xx1(context, bqdVar, d0g.b(bqdVar), go0Var);
        this.K = xx1Var;
        xx1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-an.n);
        this.K.c(4, true, false);
        xx1 xx1Var2 = this.K;
        eo0 c = xx1Var2.n.c(xx1Var2, null, false);
        c.q(xx1Var2.r);
        g09.s(c, an.M(22.0f), 6.0f);
        xx1Var2.w = c;
        this.b0.addView(this.K, hyg.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: di1
            public final /* synthetic */ ti1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                ti1 ti1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ti1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ti1Var, ti1Var.z0, ti1Var.B0, ti1Var.f.megagroup);
                            mbVar.V0(ti1Var.y0);
                            mbVar.a2 = new zh1(ti1Var);
                            ti1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ti1Var.getParentActivity());
                        boolean z = ti1Var.f.megagroup;
                        df dfVar = alertDialog$Builder.a;
                        if (z) {
                            dfVar.X = an.X2(oo6.M0(2131750900, null));
                        } else {
                            dfVar.X = an.X2(oo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                        dfVar.V = oo6.M0(2131750898, null);
                        ti1Var.showDialog(dfVar);
                        break;
                    default:
                        if (ti1Var.getParentActivity() != null) {
                            an.x1(ti1Var.R.getSearchField());
                            ti1Var.showDialog((d01) dl.o(ti1Var.getParentActivity(), new xh1(ti1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(an.o());
        hrd.X(this.J, fqd.mf, null);
        this.J.setText(oo6.M0(2131745545, null));
        this.J.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
        this.K.getContainer().addView(this.J, hyg.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) { // from class: di1
            public final /* synthetic */ ti1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                ti1 ti1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ti1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ti1Var, ti1Var.z0, ti1Var.B0, ti1Var.f.megagroup);
                            mbVar.V0(ti1Var.y0);
                            mbVar.a2 = new zh1(ti1Var);
                            ti1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ti1Var.getParentActivity());
                        boolean z = ti1Var.f.megagroup;
                        df dfVar = alertDialog$Builder.a;
                        if (z) {
                            dfVar.X = an.X2(oo6.M0(2131750900, null));
                        } else {
                            dfVar.X = an.X2(oo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                        dfVar.V = oo6.M0(2131750898, null);
                        ti1Var.showDialog(dfVar);
                        break;
                    default:
                        if (ti1Var.getParentActivity() != null) {
                            an.x1(ti1Var.R.getSearchField());
                            ti1Var.showDialog((d01) dl.o(ti1Var.getParentActivity(), new xh1(ti1Var, (byte) 0), null).b);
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
        this.e0.setPadding(0, an.M(3.0f), 0, 0);
        this.b0.addView(this.e0, hyg.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(R.drawable.msg_calendar);
        hrd.s(this.f0, fqd.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, hyg.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: di1
            public final /* synthetic */ ti1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                ti1 ti1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ti1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ti1Var, ti1Var.z0, ti1Var.B0, ti1Var.f.megagroup);
                            mbVar.V0(ti1Var.y0);
                            mbVar.a2 = new zh1(ti1Var);
                            ti1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ti1Var.getParentActivity());
                        boolean z = ti1Var.f.megagroup;
                        df dfVar = alertDialog$Builder.a;
                        if (z) {
                            dfVar.X = an.X2(oo6.M0(2131750900, null));
                        } else {
                            dfVar.X = an.X2(oo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                        dfVar.V = oo6.M0(2131750898, null);
                        ti1Var.showDialog(dfVar);
                        break;
                    default:
                        if (ti1Var.getParentActivity() != null) {
                            an.x1(ti1Var.R.getSearchField());
                            ti1Var.showDialog((d01) dl.o(ti1Var.getParentActivity(), new xh1(ti1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        j4b j4bVar = new j4b(context);
        this.g0 = j4bVar;
        hrd.W(j4bVar, fqd.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(an.o());
        this.e0.addView(this.g0, hyg.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.I.D(true);
        if (this.w0 && this.s0.isEmpty()) {
            an.Y3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            an.Y3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.L);
        }
        cw cwVar5 = this.w;
        cwVar5.a2 = true;
        cwVar5.b2 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(an.M(51.0f));
        this.b0.addView(this.x, hyg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(fhc fhcVar) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        hh7 hh7Var;
        byte b = 0;
        this.H0.N = false;
        i1(false);
        wp7.w1(this.currentAccount).q4(fhcVar.users, false);
        wp7.w1(this.currentAccount).j4(fhcVar.chats, false);
        ArrayList arrayList = this.s0;
        boolean z = false;
        for (int i = 0; i < fhcVar.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = fhcVar.events.get(i);
            long j = tL_channelAdminLogEvent.id;
            dv6 dv6Var = this.p0;
            if (dv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent.id);
                hh7 hh7Var2 = new hh7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.r0, this.f, this.X, false);
                if (hh7Var2.U != wd2.y) {
                    dv6Var.k(tL_channelAdminLogEvent.id, hh7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            hh7 hh7Var3 = (hh7) arrayList.get(size);
            if (hh7Var3 != null && hh7Var3.U != wd2.a && hh7Var3.P1() >= 0) {
                this.q0.k(hh7Var3.P1(), hh7Var3);
            }
            if (hh7Var3 != null && (message = hh7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            hh7Var = null;
                            break;
                        }
                        if (size != i2) {
                            hh7Var = (hh7) arrayList.get(i2);
                            if (hh7Var.U != wd2.b && hh7Var.P1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i2++;
                    }
                    if (hh7Var != null) {
                        hh7Var3.C = hh7Var;
                    }
                }
                arrayList2.add(hh7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            c57.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new bi1(this, b), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        an.Y3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        qi1 qi1Var = this.I;
        if (qi1Var != null) {
            qi1Var.f();
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            if (this.t0.isEmpty() && TextUtils.isEmpty(this.A0)) {
                b = 8;
            }
            t7Var.setVisibility(b);
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vf2 vf2Var;
        hh7 messageObject;
        vf2 vf2Var2;
        hh7 messageObject2;
        vf2 vf2Var3;
        hh7 messageObject3;
        boolean z;
        if (i == q28.r4) {
            cw cwVar = this.w;
            if (cwVar != null) {
                cwVar.n1();
                return;
            }
            return;
        }
        if (i != q28.j2) {
            if (i == q28.h2 || i == q28.i2) {
                cw cwVar2 = this.w;
                if (cwVar2 != null) {
                    int childCount = cwVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof vf2) && (messageObject = (vf2Var = (vf2) childAt).getMessageObject()) != null) {
                            if (hh7.d5(messageObject.k) || messageObject.U3()) {
                                vf2Var.i4(false, true, false);
                            } else if (messageObject.s4() && !MediaController.x().H(messageObject)) {
                                vf2Var.p0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != q28.g2) {
                if (i != q28.I4 || this.fragmentView == null) {
                    return;
                }
                this.b0.O(fqd.q0());
                this.r.invalidate();
                ac acVar = this.P;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.n1();
                return;
            }
            Integer num = (Integer) objArr[0];
            cw cwVar3 = this.w;
            if (cwVar3 != null) {
                int childCount2 = cwVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof vf2) && (messageObject2 = (vf2Var2 = (vf2) childAt2).getMessageObject()) != null && messageObject2.i1() == num.intValue()) {
                        hh7 hh7Var = MediaController.x().y0;
                        if (hh7Var != null) {
                            messageObject2.b0 = hh7Var.b0;
                            messageObject2.i0 = hh7Var.i0;
                            messageObject2.j0 = hh7Var.j0;
                            vf2Var2.o4();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((hh7) objArr[0]).s4()) {
            MediaController.x().o0(V0(true), this.i0, this.h0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof vf2) {
                    vf2 vf2Var4 = (vf2) childAt3;
                    hh7 messageObject4 = vf2Var4.getMessageObject();
                    if (this.h0 != null && messageObject4.s4() && MediaController.x().H(messageObject4)) {
                        ImageReceiver photoImage = vf2Var4.getPhotoImage();
                        this.h0.setTranslationX(photoImage.O0);
                        this.h0.setTranslationY(vf2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
                        this.fragmentView.invalidate();
                        this.h0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.h0 != null) {
                hh7 hh7Var2 = MediaController.x().y0;
                if (z) {
                    MediaController.x().i0(true);
                } else {
                    this.h0.setTranslationY((-an.u) - 100);
                    this.fragmentView.invalidate();
                    if (hh7Var2 != null && hh7Var2.s4() && (this.Z || MediaController.x().L0 != null)) {
                        MediaController.x().i0(false);
                    }
                }
            }
        }
        cw cwVar4 = this.w;
        if (cwVar4 != null) {
            int childCount4 = cwVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof vf2) && (messageObject3 = (vf2Var3 = (vf2) childAt4).getMessageObject()) != null) {
                    if (hh7.d5(messageObject3.k) || messageObject3.U3()) {
                        vf2Var3.i4(false, true, false);
                    } else if (messageObject3.s4()) {
                        vf2Var3.p0(null, false);
                        if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.T5();
                            vf2Var3.invalidate();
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

    public final void e1(fhc fhcVar) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        wp7.w1(this.currentAccount).q4(fhcVar.users, false);
        wp7.w1(this.currentAccount).j4(fhcVar.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < fhcVar.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = fhcVar.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            dv6 dv6Var = this.p0;
            if (dv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent2.id);
                hh7 hh7Var = new hh7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.X, false);
                if (hh7Var.U != wd2.y && (((tL_channelAdminLogEvent = hh7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !dv6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.s0.add(0, hh7Var);
                    dv6Var.k(tL_channelAdminLogEvent2.id, hh7Var);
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
        qi1 qi1Var;
        if (this.w0) {
            return;
        }
        ArrayList arrayList = this.s0;
        if (z) {
            this.S = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                an.Y3(frameLayout, true, 0.3f, true, true);
                this.L.setVisibility(4);
                this.w.setEmptyView(null);
            }
            this.p0.b();
            arrayList.clear();
            this.r0.clear();
            W0();
        }
        this.w0 = true;
        gxc gxcVar = new gxc();
        gxcVar.channel = wp7.k1(this.f);
        gxcVar.q = this.A0;
        gxcVar.limit = 50;
        if (z || arrayList.isEmpty()) {
            gxcVar.max_id = 0L;
        } else {
            gxcVar.max_id = this.S;
        }
        gxcVar.min_id = 0L;
        s0c s0cVar = this.z0;
        if (s0cVar != null) {
            gxcVar.events_filter = s0cVar;
        }
        if (this.B0 != null) {
            gxcVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                gxcVar.admins.add(wp7.w1(this.currentAccount).u1((TLRPC.User) this.B0.n(i)));
            }
        }
        o1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(gxcVar, new yh1(this, (byte) 3));
        if (!z || (qi1Var = this.I) == null) {
            return;
        }
        qi1Var.f();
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
        arrayList.add(new jrd(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.ye));
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.A8));
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.y8));
        arrayList.add(new jrd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.z8));
        arrayList.add(new jrd(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.u8));
        arrayList.add(new jrd(this.w, 0, new Class[]{vf2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Mb));
        arrayList.add(new jrd(this.w, 0, new Class[]{vf2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Hd));
        arrayList.add(new jrd(this.w, 0, new Class[]{vf2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Nb));
        arrayList.add(new jrd(this.w, 0, new Class[]{vf2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Pd));
        arrayList.add(new jrd(this.w, 0, new Class[]{vf2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Tb));
        arrayList.add(new jrd(this.w, 0, new Class[]{vf2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Qd));
        arrayList.add(new jrd(this.w, 0, new Class[]{vf2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.Ub));
        arrayList.add(new jrd(this.w, 0, new Class[]{vf2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.hc));
        arrayList.add(new jrd(this.w, 0, new Class[]{vf2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.jc));
        arrayList.add(new jrd(this.w, 0, new Class[]{vf2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.ic));
        arrayList.add(new jrd(this.w, 0, new Class[]{vf2.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.af));
        arrayList.add(new jrd(this.w, 131072, new Class[]{gj2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (ird) null, fqd.rf));
        View view = this.r;
        int i = fqd.Wc;
        arrayList.add(new jrd(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(this.P, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        gxc gxcVar = new gxc();
        gxcVar.channel = wp7.k1(this.f);
        gxcVar.q = this.A0;
        gxcVar.limit = 10;
        gxcVar.max_id = 0L;
        gxcVar.min_id = 0L;
        s0c s0cVar = this.z0;
        if (s0cVar != null) {
            gxcVar.events_filter = s0cVar;
        }
        byte b = 0;
        if (this.B0 != null) {
            gxcVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                gxcVar.admins.add(wp7.w1(this.currentAccount).u1((TLRPC.User) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(gxcVar, new yh1(this, b));
    }

    public final void i1(boolean z) {
        cw cwVar = this.w;
        if (cwVar == null || this.y == null || cwVar.getChildCount() <= 0) {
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
            this.Q0 = view instanceof vf2 ? ((vf2) view).getMessageObject().T : view instanceof yn1 ? ((yn1) view).getMessageObject().T : 0L;
            this.R0 = i2;
            this.S0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(hh7 hh7Var) {
        vf2 vf2Var = this.N0;
        if (vf2Var != null) {
            vf2Var.ie = 0;
            vf2Var.je = null;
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
    public final void k1(hh7 hh7Var) {
        int i;
        int i2;
        int indexOf;
        int r0;
        hh7 messageObject;
        ArrayList arrayList = this.t0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                qi1 qi1Var = this.I;
                int i3 = qi1Var.f;
                if (K0 >= i3 && K0 < qi1Var.h) {
                    hh7 hh7Var2 = (hh7) arrayList.get(K0 - i3);
                    if (hh7Var2.U != wd2.b && hh7Var2.P1() != 0 && !hh7Var2.C4()) {
                        i2 = K0 - this.I.f;
                        i = (hh7Var2.P1() < hh7Var.P1() ? 1 : 0) ^ 1;
                        this.H.b = i;
                        indexOf = arrayList.indexOf(hh7Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.H.b = i;
                            }
                            bi1 bi1Var = this.M0;
                            if (bi1Var != null) {
                                an.r(bi1Var);
                                this.M0 = null;
                            }
                            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.L0 = hh7Var.P1();
                            int indexOf2 = arrayList.indexOf(hh7Var) + this.I.f;
                            q1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof vf2) {
                                    hh7 messageObject2 = ((vf2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.P1() == hh7Var.P1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        j1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-an.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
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
                                    if ((childAt instanceof yn1) && (messageObject = ((yn1) childAt).getMessageObject()) != null && messageObject.P1() == hh7Var.P1()) {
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
                                r0 = 0;
                            } else {
                                vf2 vf2Var = this.N0;
                                if (vf2Var == null) {
                                    vf2Var = new vf2(getParentActivity(), this.currentAccount);
                                    this.N0 = vf2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                vf2Var.l6 = chat != null;
                                vf2Var.q6 = xg2.T(chat) && chat.megagroup;
                                r0 = this.N0.r0(hh7Var, null, false);
                            }
                            int max = Math.max(-an.M(2.0f), (this.w.getMeasuredHeight() - r0) / 2);
                            j1(hh7Var);
                            si1 si1Var = this.P0;
                            si1Var.a = hh7Var;
                            si1Var.e = max;
                            v87 v87Var = this.H;
                            v87Var.b = i;
                            si1Var.b = indexOf2;
                            si1Var.d = max;
                            si1Var.c = false;
                            v87Var.d(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(hh7Var);
        if (indexOf == -1) {
        }
    }

    public final void m1(kkc kkcVar, HashMap hashMap) {
        wp7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull P0 = messagesController.P0(chat.id);
        q56 q56Var = new q56(this.b0.getContext(), kkcVar.invite, P0, hashMap, this, P0.id, false, xg2.T(chat));
        q56Var.c2 = new ji1(this);
        q56Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(an.M(8.0f), an.M(3.0f), an.M(8.0f), an.M(3.0f));
            this.P.setText(an.X2(oo6.M0(2131747770, null)));
            return;
        }
        if (this.B0 != null || this.z0 != null) {
            this.O.setVisibility(8);
            this.P.setPadding(an.M(8.0f), an.M(3.0f), an.M(8.0f), an.M(3.0f));
            this.P.setText(an.X2(oo6.M0(2131747769, null)));
            return;
        }
        this.O.setVisibility(0);
        this.P.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        boolean z = this.f.megagroup;
        ac acVar = this.P;
        if (z) {
            SpannableStringBuilder X2 = an.X2(oo6.M0(2131750935, null));
            n1(X2);
            acVar.setText(X2);
        } else {
            SpannableStringBuilder X22 = an.X2(oo6.M0(2131750934, null));
            n1(X22);
            acVar.setText(X22);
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
        q28.e().b(this, q28.r4);
        q28.f(this.currentAccount).b(this, q28.j2);
        q28.f(this.currentAccount).b(this, q28.i2);
        q28.f(this.currentAccount).b(this, q28.h2);
        q28.f(this.currentAccount).b(this, q28.g2);
        q28.e().b(this, q28.I4);
        f1(true);
        oxc oxcVar = new oxc();
        oxcVar.channel = wp7.k1(this.f);
        oxcVar.filter = new TLRPC.TL_channelParticipantsAdmins();
        oxcVar.offset = 0;
        oxcVar.limit = q28.d3;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(oxcVar, new yh1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new d10((byte) 3));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        q28.e().n(this, q28.r4);
        q28.f(this.currentAccount).n(this, q28.j2);
        q28.f(this.currentAccount).n(this, q28.i2);
        q28.f(this.currentAccount).n(this, q28.h2);
        q28.f(this.currentAccount).n(this, q28.g2);
        q28.e().n(this, q28.I4);
        this.C0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ri1 ri1Var = this.b0;
        if (ri1Var != null) {
            i1f i1fVar = ri1Var.w;
            if (i1fVar != null) {
                i1fVar.b(false);
            }
            ri1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.n0 = true;
        this.o0 = true;
        lq4 lq4Var = lq4.f;
        if (lq4Var == null || !lq4Var.a) {
            return;
        }
        lq4 p = lq4.p();
        if (p.a) {
            le0 le0Var = (le0) p.d;
            int i = ve0.J;
            le0Var.b(false);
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
        ri1 ri1Var = this.b0;
        if (ri1Var != null) {
            i1f i1fVar = ri1Var.w;
            if (i1fVar != null) {
                i1fVar.b(true);
            }
            ri1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            qi1 qi1Var = this.I;
            if (qi1Var != null) {
                qi1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(fqd.v0(null, fqd.Tc, false));
            }
        } catch (Exception e) {
            lk4.g(e, true);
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
        cw cwVar = this.w;
        if (cwVar == null) {
            return;
        }
        int childCount = cwVar.getChildCount();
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
            if (childAt instanceof dg2) {
                dg2 dg2Var = (dg2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                dg2Var.f = y;
                dg2Var.h = backgroundSizeY;
            } else if (childAt instanceof vf2) {
                vf2 vf2Var = (vf2) childAt;
                int top = vf2Var.getTop();
                vf2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = vf2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                vf2Var.U3(i4, measuredHeight2 - i4, (this.b0.getHeightWithKeyboard() - an.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                hh7 messageObject = vf2Var.getMessageObject();
                if (this.h0 != null && messageObject.s4() && MediaController.x().H(messageObject)) {
                    ImageReceiver photoImage = vf2Var.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof yn1) {
                yn1 yn1Var = (yn1) childAt;
                yn1Var.g0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (yn1Var.T()) {
                    yn1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof vf2) || (childAt instanceof yn1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                li1 li1Var = this.H0;
                if ((li1Var == null || (!li1Var.a0(childAt) && !this.H0.Z(childAt))) && (childAt instanceof yn1) && ((yn1) childAt).getMessageObject().l0) {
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
        me meVar = this.h0;
        if (meVar != null) {
            if (z2) {
                MediaController.x().i0(true);
            } else {
                meVar.setTranslationY((-an.u) - 100);
                this.fragmentView.invalidate();
                hh7 hh7Var = MediaController.x().y0;
                if (hh7Var != null && hh7Var.s4() && this.Z) {
                    MediaController.x().i0(false);
                }
            }
        }
        if (view != null) {
            this.Q.b0((view instanceof vf2 ? ((vf2) view).getMessageObject() : ((yn1) view).getMessageObject()).k.date, false, true);
        }
        this.T = false;
        if (!(view3 instanceof vf2) && !(view3 instanceof yn1)) {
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
        cw cwVar = this.w;
        if (cwVar != null) {
            int childCount = cwVar.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof vf2) {
                    vf2 vf2Var = (vf2) childAt;
                    hh7 messageObject = vf2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.D()) {
                            vf2Var.setDrawSelectionBackground(false);
                            vf2Var.z3(false, true);
                            vf2Var.B3(false, false, true);
                        }
                        vf2Var.setHighlighted(this.L0 != Integer.MAX_VALUE && messageObject.P1() == this.L0);
                        if (this.L0 != Integer.MAX_VALUE) {
                            bi1 bi1Var = this.M0;
                            if (bi1Var != null) {
                                an.r(bi1Var);
                            }
                            bi1 bi1Var2 = new bi1(this, r5 ? (byte) 1 : (byte) 0);
                            this.M0 = bi1Var2;
                            an.i3(bi1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.A0)) {
                            vf2Var.I3(null);
                        } else {
                            vf2Var.I3(this.A0);
                        }
                        vf2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof yn1) {
                    yn1 yn1Var = (yn1) childAt;
                    yn1Var.setMessageObject(yn1Var.getMessageObject());
                    yn1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                }
            }
        }
    }
}
