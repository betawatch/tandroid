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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ui1 extends e implements a38 {
    public static int U0 = 10;
    public static final int[] V0 = {e38.V, e38.r, e38.s, e38.C, e38.I0};
    public String A0;
    public fv6 B0;
    public final pp C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final ji1 G0;
    public j97 H;
    public mi1 H0;
    public ri1 I;
    public final ArrayList I0;
    public TextView J;
    public final fv6 J0;
    public yx1 K;
    public hi1 K0;
    public FrameLayout L;
    public int L0;
    public wb2 M;
    public ci1 M0;
    public LinearLayout N;
    public wf2 N0;
    public ImageView O;
    public int O0;
    public ac P;
    public final ti1 P0;
    public zn1 Q;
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
    public final gb5 a;
    public i22 a0;
    public final go0 b;
    public si1 b0;
    public final go0 c;
    public vh7 c0;
    public final kx3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final TLRPC.Chat f;
    public ImageView f0;
    public i5b g0;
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
    public final fv6 p0;
    public final fv6 q0;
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
    public z1c z0;

    public ui1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new fv6();
        this.q0 = new fv6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new pp(V0);
        this.D0 = new HashMap();
        this.G0 = new ji1(this);
        this.I0 = new ArrayList();
        this.J0 = new fv6();
        this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.P0 = new ti1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        ea5 ea5Var = this.glassEngine;
        ea5Var.a = new ai1(this);
        gb5 gb5Var = new gb5();
        this.a = gb5Var;
        go0 go0Var = new go0(gb5Var, gb5Var, gb5Var);
        this.b = go0Var;
        go0Var.j = ea5Var;
        if (Build.VERSION.SDK_INT < 31 || !pxa.f()) {
            this.d = null;
            this.e = 0;
            go0 go0Var2 = new go0(gb5Var, gb5Var, gb5Var);
            this.c = go0Var2;
            go0Var2.j = this.glassEngine;
        } else {
            kx3 kx3Var = new kx3(false);
            this.d = kx3Var;
            this.glassEngine.a(kx3Var);
            fb5 fb5Var = new fb5(gb5Var);
            fb5Var.d = kx3Var;
            fb5Var.e = -3;
            fb5Var.f = gb5Var;
            if (il6.e(262144)) {
                fb5 fb5Var2 = new fb5(gb5Var);
                fb5Var2.d = kx3Var;
                fb5Var2.e = -2;
                fb5Var2.f = gb5Var;
                go0 go0Var3 = new go0(fb5Var2, fb5Var2, fb5Var2);
                this.c = go0Var3;
                go0Var3.j = this.glassEngine;
                int M = il6.e(262144) ? an.M(8.0f) : an.M(48.0f);
                go0Var3.d = M;
                go0Var3.e = M;
                go0Var3.k = true;
                this.e = 0;
            } else {
                go0 go0Var4 = new go0(fb5Var, fb5Var, fb5Var);
                this.c = go0Var4;
                go0Var4.j = this.glassEngine;
                int M2 = il6.e(262144) ? an.M(8.0f) : an.M(48.0f);
                go0Var4.d = M2;
                go0Var4.e = M2;
                this.e = an.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static n99 X0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (hr2 hr2Var : (hr2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), hr2.class)) {
            if (hr2Var != null) {
                Drawable drawable = hr2Var.c;
                if (drawable instanceof n99) {
                    return (n99) drawable;
                }
            }
        }
        return null;
    }

    public static void l1(int i, vh7 vh7Var) {
        if (vh7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = vh7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = vh7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            vh7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = qo6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        vh7Var.w5();
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = an.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            tx1.p();
            spannableStringBuilder.setSpan(tx1.g(an.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final vh7 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        vh7 vh7Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            if (i >= arrayList2.size()) {
                vh7Var = null;
                break;
            }
            vh7Var = (vh7) arrayList2.get(i);
            if (vh7Var != null && vh7Var.U == xd2.b && vh7Var.J0 == j) {
                break;
            }
            i++;
        }
        if (vh7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((vh7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                mk4.g(e, true);
            }
            vh7Var = new vh7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j2));
        vh7Var.U = xd2.b;
        if (!z2 || arrayList.size() <= 1) {
            vh7Var.J0 = -1L;
        } else {
            vh7Var.J0 = j;
        }
        byte b3 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vh7.R5(qo6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new k20(b3)).distinct().map(new bi1(this, b)).filter(new yi(b3)).limit(4L).toArray())), "un1", b2));
        if (z2 && arrayList.size() > 1) {
            n99 X0 = X0(vh7Var.v);
            if (X0 == null) {
                X0 = new n99(qo6.M0(z ? 2131750959 : 2131750958, null));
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
                X0.a.t(qo6.M0(z ? 2131750959 : 2131750958, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), an.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new hr2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        vh7Var.v = spannableStringBuilder;
        vh7 vh7Var2 = arrayList.size() > 0 ? (vh7) w50.g(1, arrayList) : null;
        if (vh7Var2 != null) {
            long j3 = vh7Var2.T;
            fv6 fv6Var = this.J0;
            if (!fv6Var.d(j3)) {
                long j4 = vh7Var2.T;
                int i2 = U0;
                U0 = i2 + 1;
                fv6Var.k(j4, Integer.valueOf(i2));
            }
            vh7Var.m1 = ((Integer) fv6Var.f(vh7Var2.T)).intValue();
        }
        return vh7Var;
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
        if (!chat.megagroup || this.y0 == null || !yg2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.y0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.y0.get(i);
            if (vh7.F1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void S0(vh7 vh7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(R.string.AppName, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        if (vh7Var.D == 3) {
            dfVar.X = qo6.M0(2131747747, null);
        } else {
            dfVar.X = qo6.a0(null, null, 2131747774, vh7Var.I0().mime_type);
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
    
        if (q57.e0(r1.currentAccount).E0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (q57.e0(r1.currentAccount).R.containsKey(r10.short_name) == false) goto L89;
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
        ui1 ui1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        vh7 messageObject = view instanceof wf2 ? ((wf2) view).getMessageObject() : view instanceof zn1 ? ((zn1) view).getMessageObject() : null;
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
                if (vh7.d5(messageObject.k)) {
                    num = 5;
                } else if (messageObject.E4() || messageObject.T2()) {
                    num = 5;
                    TLRPC.InputStickerSet n1 = vh7.n1(messageObject.k);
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
                            boolean z2 = a41.a;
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
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.I0() != null || messageObject.U3() || vh7.X4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            hk4 fileLoader = ui1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (hk4.P(message2, false, true).exists()) {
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
            ui1Var.c0 = messageObject;
            if (ui1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            vh7 vh7Var = messageObject;
            TLRPC.Chat chat = ui1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        s56 s56Var = new s56(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().P0(chat.id), null, this, chat.id, false, yg2.V(chat));
                        s56Var.d2 = false;
                        s56Var.show();
                        return true;
                    }
                }
                ui1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != ui1Var.getMessagesController().R3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof zn1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = ui1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(ui1Var.getThemedColor(ord.pj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, an.M(10.0f), an.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) qo6.M0(2131750918, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) qo6.M0(2131752454, null));
                        spannableStringBuilder.setSpan(new u51(ui1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        q51 I = x51.b0(ui1Var).I(R.raw.msg_antispam, qo6.M0(2131752397, null), an.L2(qo6.M0(2131752398, null), spannableStringBuilder, "%s"));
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
            vh7 vh7Var2 = ui1Var.c0;
            if (vh7Var2.D == 0 || vh7Var2.z != null) {
                w50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = ui1Var.c0.L1;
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
                            showDialog(new bob(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        pp5 pp5Var = new pp5(chat.id, 0);
                        TLRPC.ChatFull P0 = ui1Var.getMessagesController().P0(chat.id);
                        if (P0 != null) {
                            pp5Var.r0(P0);
                            ui1Var.presentFragment(pp5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && yg2.y(13, chat)) {
                        hn2 hn2Var = new hn2(ui1Var.getParentActivity(), chat);
                        hn2Var.u1 = new fi1(ui1Var);
                        ui1Var.showDialog(hn2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = ui1Var.c0.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && vh7.Y3(messageMedia.webpage.document)) {
                    w50.u(null, 2131745492, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    w50.t(null, 2131754170, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(qo6.M0(2131745493, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(qo6.M0(2131745015, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        w50.t(null, 2131754168, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(qo6.M0(2131745493, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(qo6.M0(2131745015, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        w50.u(null, 2131745491, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(qo6.M0(2131745493, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(qo6.M0(2131745015, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = ui1Var.c0.k;
                        if (vh7.r1(message3) == null || !vh7.Q3(vh7.r1(message3).document)) {
                            arrayList.add(qo6.M0(2131754362, null));
                        } else {
                            arrayList.add(qo6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = ui1Var.c0.k.media.user_id;
                        TLRPC.User b22 = j != 0 ? kq7.w1(ui1Var.currentAccount).b2(Long.valueOf(j)) : null;
                        if (b22 != null && b22.id != mfe.h(ui1Var.currentAccount).e() && b03.r(ui1Var.currentAccount).j0.get(Long.valueOf(b22.id)) == null) {
                            w50.t(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(ui1Var.c0.k.media.phone_number)) {
                            w50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(qo6.M0(2131752577, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (vh7.X4(ui1Var.c0.k)) {
                w50.u(null, 2131745491, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(qo6.M0(2131745015, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (ui1Var.c0.U3()) {
                    w50.u(null, 2131745473, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(qo6.M0(2131745015, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (ui1Var.c0.I0() != null) {
                        if (vh7.Y3(ui1Var.c0.I0())) {
                            str2 = null;
                            w50.u(null, 2131745492, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        w50.u(str2, 2131745493, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(qo6.M0(2131745015, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        w50.u(null, 2131745491, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            di1 di1Var = new di1(ui1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (yg2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = vh7Var.k) != null && message.from_id != null && (b2 = ui1Var.getMessagesController().b2(Long.valueOf(ui1Var.c0.k.from_id.user_id))) != null && !zfe.D(b2)) {
                    ui1Var.getMessagesController().M0(chat, b2, new yw0(ui1Var, arrayList, arrayList3, arrayList2, di1Var, (byte) 2));
                    return true;
                }
            }
            di1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        ui1Var.c0 = messageObject;
        if (ui1Var.getParentActivity() != null) {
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
                this.h0.addView(this.i0, tzg.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, tzg.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            si1 si1Var = this.b0;
            me meVar2 = this.h0;
            int i = an.u;
            si1Var.addView(meVar2, 1, new FrameLayout.LayoutParams(i, i));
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
            vh7 vh7Var = (vh7) arrayList4.get(i);
            long j = (vh7Var == null || (tL_channelAdminLogEvent2 = vh7Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (vh7Var.m1 <= 0) {
                int i2 = U0;
                U0 = i2 + 1;
                vh7Var.m1 = i2;
            }
            int i3 = i + 1;
            vh7 vh7Var2 = i3 < arrayList4.size() ? (vh7) arrayList4.get(i3) : null;
            long j2 = (vh7Var2 == null || (tL_channelAdminLogEvent = vh7Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(vh7Var);
            } else {
                arrayList2.add(vh7Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = vh7Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((vh7) arrayList3.get(size2)).U == xd2.b; size2--) {
                    arrayList6.add((vh7) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    vh7 vh7Var3 = (vh7) w50.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.A0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(vh7Var3.T);
                    HashSet hashSet = this.u0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            l1(0, (vh7) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        l1(arrayList3.size() - 1, vh7Var3);
                        arrayList2.add(vh7Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = vh7Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        vh7Var3.M1 = true;
                        this.I.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.I.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = vh7Var.T;
                    vh7 Q0 = Q0(j3, vh7Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(Q0);
                }
                if (!arrayList6.isEmpty()) {
                    vh7 vh7Var4 = (vh7) w50.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(Q0(vh7Var4.T, vh7Var4.L1.user_id, arrayList6, true, false));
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
        kx3 kx3Var;
        if (Build.VERSION.SDK_INT < 31 || (kx3Var = this.d) == null) {
            return;
        }
        if (e1g.a(i, 4)) {
            oa5 e = this.glassEngine.e();
            e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
            kx3Var.h(e);
        }
        si1 si1Var = this.b0;
        Objects.requireNonNull(si1Var);
        kx3Var.e(new sd0(si1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [org.telegram.tgnet.TLRPC$ChannelParticipant, vh7] */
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
        hi1 hi1Var = this.K0;
        if (hi1Var != null) {
            hi1Var.dismiss();
        }
        vh7 vh7Var = this.c0;
        if (vh7Var != null) {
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
                    String str = vh7Var.k.attachPath;
                    if (str != null && str.length() > 0 && !xr1.t(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        hk4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.c0.k;
                        fileLoader.getClass();
                        str = hk4.P(message, false, true).toString();
                    }
                    int i2 = this.c0.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || a41.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.c0 = null;
                            this.d0 = null;
                            return;
                        }
                        MediaController.b0(str, getParentActivity(), this.c0.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = vh7Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.c0.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        hk4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.c0.k;
                        fileLoader2.getClass();
                        File P = hk4.P(message2, false, true);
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
                                    yn9 yn9Var = (yn9) this.w.N(K0);
                                    if (yn9Var != null) {
                                        this.m0 = yn9Var.a.getTop();
                                    } else {
                                        this.l0 = -1;
                                    }
                                } else {
                                    this.l0 = -1;
                                }
                            }
                            nrd r = ord.r(file, this.c0.M0(), null, true);
                            if (r != null) {
                                presentFragment(new jud(r));
                            } else {
                                this.l0 = -1;
                                if (getParentActivity() == null) {
                                    this.c0 = null;
                                    this.d0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = qo6.M0(R.string.AppName, null);
                                df dfVar = alertDialog$Builder.a;
                                dfVar.V = M0;
                                dfVar.X = qo6.M0(2131748842, null);
                                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                showDialog(dfVar);
                            }
                        } else if (qo6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M02 = qo6.M0(R.string.AppName, null);
                            df dfVar2 = alertDialog$Builder2.a;
                            dfVar2.V = M02;
                            dfVar2.X = qo6.M0(2131748843, null);
                            alertDialog$Builder2.j(qo6.M0(2131747396, null), null);
                            showDialog(dfVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = vh7Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !xr1.t(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        hk4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.c0.k;
                        fileLoader3.getClass();
                        str3 = hk4.P(message3, false, true).toString();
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, qo6.M0(2131745015, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new bob(getParentActivity(), this, vh7.n1(this.c0.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !a41.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String D = hk4.D(this.c0.I0());
                                if (TextUtils.isEmpty(D)) {
                                    D = this.c0.W0();
                                }
                                String str4 = D;
                                String str5 = this.c0.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !xr1.t(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    hk4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.c0.k;
                                    fileLoader4.getClass();
                                    str5 = hk4.P(message4, false, true).toString();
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
                            kq7.w1(this.currentAccount).L4(this.c0, vh7Var.I0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.c0.k.media.user_id);
                                    bundle.putString("phone", this.c0.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new ty2(bundle));
                                    break;
                                case 16:
                                    an.g(vh7Var.k.media.phone_number);
                                    x51.b0(this).i(qo6.M0(2131746860, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.c0.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.d0 != null) {
                                                TLRPC.User b22 = getMessagesController().b2(Long.valueOf(dm3.n(this.d0.peer)));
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
                                                getMessagesController().h5(chat.id, b22, null, this.d0.banned_rights, true, getFragmentForAlert(1), new b31(this, b22, (byte) 21));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            ezc ezcVar = new ezc();
                                            ezcVar.channel = getMessagesController().j1(chat.id);
                                            ezcVar.msg_id = this.c0.P1();
                                            getConnectionsManager().sendRequest(ezcVar, new zh1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().d0(chat.id, getMessagesController().q1(this.c0.k.from_id), false, new ci1(this, b));
                                            if ((this.c0.k.from_id instanceof TLRPC.TL_peerUser) && x51.a(this) && (b2 = getMessagesController().b2(Long.valueOf(this.c0.k.from_id.user_id))) != null) {
                                                x51.D(this, b2, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = vh7Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !xr1.t(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        hk4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.c0.k;
                        fileLoader5.getClass();
                        str6 = hk4.P(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || a41.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.c0 = null;
                        this.d0 = null;
                        return;
                    }
                    MediaController.b0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long d1 = vh7Var.d1();
                if (0 != d1) {
                    if (d1 > 0) {
                        TLRPC.User b23 = kq7.w1(this.currentAccount).b2(Long.valueOf(d1));
                        if (b23 != null) {
                            spannableStringBuilder.append((CharSequence) b03.m(0, b23.first_name, b23.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (d1 < 0 && (O0 = kq7.w1(this.currentAccount).O0(Long.valueOf(-d1))) != null) {
                        spannableStringBuilder.append((CharSequence) O0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(vh7Var.v)) {
                    spannableStringBuilder.append((CharSequence) vh7Var.k.message);
                } else {
                    spannableStringBuilder.append(vh7Var.v);
                }
                an.g(spannableStringBuilder);
                x51.b0(this).i(qo6.M0(2131748228, null)).j();
            }
            this.c0 = r8;
            this.d0 = r8;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.qj));
        hashSet.add(Integer.valueOf(ord.pj));
        hashSet.add(Integer.valueOf(ord.oj));
        hashSet.add(Integer.valueOf(ord.qf));
        hashSet.add(Integer.valueOf(ord.pf));
        hashSet.add(Integer.valueOf(ord.Ac));
        hashSet.add(Integer.valueOf(ord.bf));
        hashSet.add(Integer.valueOf(ord.Cc));
        hashSet.add(Integer.valueOf(ord.Bc));
        hashSet.add(Integer.valueOf(ord.df));
        hashSet.add(Integer.valueOf(ord.cf));
        hashSet.add(Integer.valueOf(ord.gd));
        hashSet.add(Integer.valueOf(ord.Ue));
        hashSet.add(Integer.valueOf(ord.fd));
        hashSet.add(Integer.valueOf(ord.Te));
        hashSet.add(Integer.valueOf(ord.Bb));
        hashSet.add(Integer.valueOf(ord.zc));
        hashSet.add(Integer.valueOf(ord.Ab));
        hashSet.add(Integer.valueOf(ord.yc));
        hashSet.add(Integer.valueOf(ord.Lb));
        hashSet.add(Integer.valueOf(ord.Fd));
        hashSet.add(Integer.valueOf(ord.ve));
        hashSet.add(Integer.valueOf(ord.wc));
        hashSet.add(Integer.valueOf(ord.ue));
        hashSet.add(Integer.valueOf(ord.vc));
        hashSet.add(Integer.valueOf(ord.te));
        hashSet.add(Integer.valueOf(ord.uc));
        hashSet.add(Integer.valueOf(ord.se));
        hashSet.add(Integer.valueOf(ord.tc));
        hashSet.add(Integer.valueOf(ord.re));
        hashSet.add(Integer.valueOf(ord.sc));
        hashSet.add(Integer.valueOf(ord.qe));
        hashSet.add(Integer.valueOf(ord.rc));
        hashSet.add(Integer.valueOf(ord.pe));
        hashSet.add(Integer.valueOf(ord.qc));
        hashSet.add(Integer.valueOf(ord.oe));
        hashSet.add(Integer.valueOf(ord.pc));
        hashSet.add(Integer.valueOf(ord.ne));
        hashSet.add(Integer.valueOf(ord.oc));
        hashSet.add(Integer.valueOf(ord.me));
        hashSet.add(Integer.valueOf(ord.nc));
        hashSet.add(Integer.valueOf(ord.le));
        hashSet.add(Integer.valueOf(ord.mc));
        hashSet.add(Integer.valueOf(ord.ke));
        hashSet.add(Integer.valueOf(ord.lc));
        hashSet.add(Integer.valueOf(ord.je));
        hashSet.add(Integer.valueOf(ord.kc));
        hashSet.add(Integer.valueOf(ord.ge));
        hashSet.add(Integer.valueOf(ord.ie));
        hashSet.add(Integer.valueOf(ord.he));
        hashSet.add(Integer.valueOf(ord.fe));
        hashSet.add(Integer.valueOf(ord.gc));
        hashSet.add(Integer.valueOf(ord.ee));
        hashSet.add(Integer.valueOf(ord.fc));
        hashSet.add(Integer.valueOf(ord.de));
        hashSet.add(Integer.valueOf(ord.ec));
        hashSet.add(Integer.valueOf(ord.ce));
        hashSet.add(Integer.valueOf(ord.Wb));
        hashSet.add(Integer.valueOf(ord.ae));
        hashSet.add(Integer.valueOf(ord.Yb));
        hashSet.add(Integer.valueOf(ord.Zd));
        hashSet.add(Integer.valueOf(ord.dc));
        hashSet.add(Integer.valueOf(ord.Yd));
        hashSet.add(Integer.valueOf(ord.Vd));
        hashSet.add(Integer.valueOf(ord.cc));
        hashSet.add(Integer.valueOf(ord.Ud));
        hashSet.add(Integer.valueOf(ord.bc));
        hashSet.add(Integer.valueOf(ord.Td));
        hashSet.add(Integer.valueOf(ord.Sd));
        hashSet.add(Integer.valueOf(ord.Sb));
        hashSet.add(Integer.valueOf(ord.Od));
        hashSet.add(Integer.valueOf(ord.Rb));
        hashSet.add(Integer.valueOf(ord.Nd));
        hashSet.add(Integer.valueOf(ord.Md));
        hashSet.add(Integer.valueOf(ord.Qb));
        hashSet.add(Integer.valueOf(ord.Ld));
        hashSet.add(Integer.valueOf(ord.Pb));
        hashSet.add(Integer.valueOf(ord.Kd));
        hashSet.add(Integer.valueOf(ord.Ob));
        hashSet.add(Integer.valueOf(ord.Jd));
        hashSet.add(Integer.valueOf(ord.Id));
        hashSet.add(Integer.valueOf(ord.Gd));
        hashSet.add(Integer.valueOf(ord.Cd));
        hashSet.add(Integer.valueOf(ord.Kb));
        hashSet.add(Integer.valueOf(ord.Bd));
        hashSet.add(Integer.valueOf(ord.Jb));
        hashSet.add(Integer.valueOf(ord.zd));
        hashSet.add(Integer.valueOf(ord.yd));
        hashSet.add(Integer.valueOf(ord.xd));
        hashSet.add(Integer.valueOf(ord.wd));
        hashSet.add(Integer.valueOf(ord.Ib));
        hashSet.add(Integer.valueOf(ord.vd));
        hashSet.add(Integer.valueOf(ord.ud));
        hashSet.add(Integer.valueOf(ord.td));
        hashSet.add(Integer.valueOf(ord.rd));
        hashSet.add(Integer.valueOf(ord.qd));
        hashSet.add(Integer.valueOf(ord.ka));
        hashSet.add(Integer.valueOf(ord.l7));
        hashSet.add(Integer.valueOf(ord.tb));
        hashSet.add(Integer.valueOf(ord.pd));
        hashSet.add(Integer.valueOf(ord.od));
        hashSet.add(Integer.valueOf(ord.Hb));
        hashSet.add(Integer.valueOf(ord.Gb));
        hashSet.add(Integer.valueOf(ord.nd));
        hashSet.add(Integer.valueOf(ord.md));
        hashSet.add(Integer.valueOf(ord.ld));
        hashSet.add(Integer.valueOf(ord.Fb));
        hashSet.add(Integer.valueOf(ord.Eb));
        hashSet.add(Integer.valueOf(ord.kd));
        hashSet.add(Integer.valueOf(ord.jd));
        hashSet.add(Integer.valueOf(ord.id));
        hashSet.add(Integer.valueOf(ord.Db));
        hashSet.add(Integer.valueOf(ord.Cb));
        hashSet.add(Integer.valueOf(ord.dd));
        hashSet.add(Integer.valueOf(ord.xb));
        hashSet.add(Integer.valueOf(ord.wb));
        hashSet.add(Integer.valueOf(ord.vb));
        hashSet.add(Integer.valueOf(ord.ub));
        hashSet.add(Integer.valueOf(ord.Sc));
        hashSet.add(Integer.valueOf(ord.Rc));
        hashSet.add(Integer.valueOf(ord.Qc));
        hashSet.add(Integer.valueOf(ord.Pc));
        hashSet.add(Integer.valueOf(ord.Xc));
        hashSet.add(Integer.valueOf(ord.Wc));
        hashSet.add(Integer.valueOf(ord.Vc));
        hashSet.add(Integer.valueOf(ord.Uc));
        hashSet.add(Integer.valueOf(ord.mb));
        hashSet.add(Integer.valueOf(ord.qb));
        hashSet.add(Integer.valueOf(ord.pb));
        hashSet.add(Integer.valueOf(ord.ob));
        hashSet.add(Integer.valueOf(ord.lb));
        hashSet.add(Integer.valueOf(ord.nb));
        hashSet.add(Integer.valueOf(ord.na));
        hashSet.add(Integer.valueOf(ord.Oc));
        hashSet.add(Integer.valueOf(ord.la));
        hashSet.add(Integer.valueOf(ord.i8));
        hashSet.add(Integer.valueOf(ord.h8));
        hashSet.add(Integer.valueOf(ord.g8));
        hashSet.add(Integer.valueOf(ord.f8));
        hashSet.add(Integer.valueOf(ord.e8));
        hashSet.add(Integer.valueOf(ord.d8));
        hashSet.add(Integer.valueOf(ord.c8));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.v8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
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
        qsd.h(ord.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), tzg.o(-1, 8));
            } else {
                c8 c8Var = new c8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                c8Var.setMinimumWidth(an.M(200.0f));
                c8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    c8Var.d(getThemedColor(ord.k7), getThemedColor(ord.j7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8Var.setOnClickListener(new dh((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        gi1 gi1Var = new gi1(this, this.b0.getContext(), (byte) 0);
        gi1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, tzg.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        gi1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        hi1 hi1Var = new hi1(this, gi1Var);
        this.K0 = hi1Var;
        hi1Var.e = true;
        hi1Var.c = (short) 220;
        hi1Var.setOutsideTouchable(true);
        this.K0.setClippingEnabled(true);
        this.K0.setAnimationStyle(R.style.PopupContextAnimation);
        this.K0.setFocusable(true);
        gi1Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
        this.K0.setInputMethodMode(2);
        this.K0.setSoftInputMode(48);
        this.K0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - gi1Var.getMeasuredWidth()) + rect.left) - an.M(28.0f);
        if (left < an.M(6.0f)) {
            left = an.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - an.M(6.0f)) - gi1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - an.M(6.0f)) - gi1Var.getMeasuredWidth();
        }
        if (an.S1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.b0.getHeight();
        int M = an.M(48.0f) + gi1Var.getMeasuredHeight();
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
        gi1Var.setMaxHeight(height - i);
        this.K0.showAtLocation(this.w, 51, left, i);
        this.K0.b();
    }

    public final void c1(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull P0;
        if (tL_error == null) {
            pic picVar = (pic) tLObject;
            getMessagesController().q4(picVar.users, false);
            getMessagesController().j4(picVar.chats, false);
            this.y0 = picVar.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (P0 = getMessagesController().P0(chat.id)) != null && P0.antispam) {
                ii1 ii1Var = new ii1();
                ii1Var.user_id = getMessagesController().R3;
                ii1Var.peer = getMessagesController().C1(ii1Var.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().b2(Long.valueOf(j)) == null) {
                    ujd ujdVar = new ujd();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    ujdVar.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(ujdVar, new zh1(this, (byte) 1));
                }
                this.y0.add(0, ii1Var);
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
                arrayList.add(new wf2(context, this.currentAccount));
            }
        }
        this.Y = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        ord.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!an.S1());
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        wb2 wb2Var = new wb2(context, null, false, null);
        this.M = wb2Var;
        dv1 dv1Var = wb2Var.h;
        if (dv1Var != null) {
            dv1Var.setTextSizePx(an.M(17.5f));
        }
        dv1 dv1Var2 = wb2Var.r;
        if (dv1Var2 != null) {
            dv1Var2.setTextSizePx(an.M(13.5f));
        }
        wb2Var.p0 = true;
        this.M.setOccupyStatusBar(!an.S1());
        this.actionBar.addView(this.M, 0, tzg.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new h40(this, b2);
        this.R = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        wb2 wb2Var2 = this.M;
        TLRPC.Chat chat = this.f;
        wb2Var2.setTitle(chat.title);
        this.M.setSubtitle(qo6.M0(2131750997, null));
        this.M.setChatAvatar(chat);
        li1 li1Var = new li1(this, context);
        this.fragmentView = li1Var;
        this.b0 = li1Var;
        li1Var.setOccupyStatusBar(!an.S1());
        this.b0.O(ord.q0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        mo0 p = r1g.p(this.resourceProvider);
        go0 go0Var = this.c;
        aVar.U(go0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, tzg.e(-1, -2, 17));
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
        this.N.addView(this.O, tzg.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new ac(context, (byte) 14);
        this.N.setBackground(ord.f0(an.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        ac acVar = this.P;
        int i2 = ord.Tc;
        qsd.X(acVar, i2, null);
        this.P.setPadding(an.M(8.0f), an.M(5.0f), an.M(8.0f), an.M(5.0f));
        this.N.addView(this.P, tzg.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, tzg.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        cw cwVar = new cw((byte) 5, context, (Object) this);
        this.w = cwVar;
        cwVar.setOnItemClickListener(new xv6(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        cw cwVar2 = this.w;
        ri1 ri1Var = new ri1(this, context);
        this.I = ri1Var;
        cwVar2.setAdapter(ri1Var);
        this.w.setClipToPadding(false);
        cw cwVar3 = this.w;
        int i3 = an.m;
        int i4 = this.e;
        cwVar3.setPadding(0, an.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, an.M(60.0f) + i4 + an.n);
        cw cwVar4 = this.w;
        mi1 mi1Var = new mi1(this, this.w, this.resourceProvider);
        this.H0 = mi1Var;
        cwVar4.setItemAnimator(mi1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        yt ytVar = new yt(this);
        this.y = ytVar;
        ytVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        j97 j97Var = new j97(this.w, this.y);
        this.H = j97Var;
        j97Var.h = new ai1(this);
        j97Var.i = this.P0;
        this.b0.addView(this.w, tzg.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        i22 i22Var = new i22(context);
        this.a0 = i22Var;
        i22Var.setup(this.b);
        this.a0.setFadeZoneTop(an.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + an.m);
        this.a0.setFadeHeightTop(an.M(60.0f));
        this.a0.setFadeZoneBottom(an.M(7.0f) + an.M(44.0f) + an.M(9.0f) + an.n);
        this.a0.setFadeHeightBottom(an.M(60.0f));
        this.b0.addView(this.a0, tzg.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, tzg.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(ord.f0(an.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, tzg.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(an.M(28.0f));
        this.s.setProgressColor(ord.v0(null, i2, false));
        this.n.addView(this.s, tzg.e(32, 32, 17));
        zn1 zn1Var = new zn1(context);
        this.Q = zn1Var;
        zn1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, tzg.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        krd krdVar = this.resourceProvider;
        yx1 yx1Var = new yx1(context, krdVar, r1g.b(krdVar), go0Var);
        this.K = yx1Var;
        yx1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-an.n);
        this.K.c(4, true, false);
        yx1 yx1Var2 = this.K;
        eo0 c = yx1Var2.n.c(yx1Var2, null, false);
        c.q(yx1Var2.r);
        g19.s(c, an.M(22.0f), 6.0f);
        yx1Var2.w = c;
        this.b0.addView(this.K, tzg.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: ei1
            public final /* synthetic */ ui1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                ui1 ui1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ui1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ui1Var, ui1Var.z0, ui1Var.B0, ui1Var.f.megagroup);
                            mbVar.V0(ui1Var.y0);
                            mbVar.a2 = new ai1(ui1Var);
                            ui1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ui1Var.getParentActivity());
                        boolean z = ui1Var.f.megagroup;
                        df dfVar = alertDialog$Builder.a;
                        if (z) {
                            dfVar.X = an.X2(qo6.M0(2131750900, null));
                        } else {
                            dfVar.X = an.X2(qo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        dfVar.V = qo6.M0(2131750898, null);
                        ui1Var.showDialog(dfVar);
                        break;
                    default:
                        if (ui1Var.getParentActivity() != null) {
                            an.x1(ui1Var.R.getSearchField());
                            ui1Var.showDialog((d01) dl.o(ui1Var.getParentActivity(), new yh1(ui1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(an.o());
        qsd.X(this.J, ord.mf, null);
        this.J.setText(qo6.M0(2131745545, null));
        this.J.setPadding(an.M(24.0f), 0, an.M(24.0f), 0);
        this.K.getContainer().addView(this.J, tzg.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) { // from class: ei1
            public final /* synthetic */ ui1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                ui1 ui1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ui1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ui1Var, ui1Var.z0, ui1Var.B0, ui1Var.f.megagroup);
                            mbVar.V0(ui1Var.y0);
                            mbVar.a2 = new ai1(ui1Var);
                            ui1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ui1Var.getParentActivity());
                        boolean z = ui1Var.f.megagroup;
                        df dfVar = alertDialog$Builder.a;
                        if (z) {
                            dfVar.X = an.X2(qo6.M0(2131750900, null));
                        } else {
                            dfVar.X = an.X2(qo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        dfVar.V = qo6.M0(2131750898, null);
                        ui1Var.showDialog(dfVar);
                        break;
                    default:
                        if (ui1Var.getParentActivity() != null) {
                            an.x1(ui1Var.R.getSearchField());
                            ui1Var.showDialog((d01) dl.o(ui1Var.getParentActivity(), new yh1(ui1Var, (byte) 0), null).b);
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
        this.b0.addView(this.e0, tzg.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(R.drawable.msg_calendar);
        qsd.s(this.f0, ord.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, tzg.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: ei1
            public final /* synthetic */ ui1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                ui1 ui1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ui1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ui1Var, ui1Var.z0, ui1Var.B0, ui1Var.f.megagroup);
                            mbVar.V0(ui1Var.y0);
                            mbVar.a2 = new ai1(ui1Var);
                            ui1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ui1Var.getParentActivity());
                        boolean z = ui1Var.f.megagroup;
                        df dfVar = alertDialog$Builder.a;
                        if (z) {
                            dfVar.X = an.X2(qo6.M0(2131750900, null));
                        } else {
                            dfVar.X = an.X2(qo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        dfVar.V = qo6.M0(2131750898, null);
                        ui1Var.showDialog(dfVar);
                        break;
                    default:
                        if (ui1Var.getParentActivity() != null) {
                            an.x1(ui1Var.R.getSearchField());
                            ui1Var.showDialog((d01) dl.o(ui1Var.getParentActivity(), new yh1(ui1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        i5b i5bVar = new i5b(context);
        this.g0 = i5bVar;
        qsd.W(i5bVar, ord.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(an.o());
        this.e0.addView(this.g0, tzg.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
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
        this.b0.addView(this.x, tzg.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(nic nicVar) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        vh7 vh7Var;
        byte b = 0;
        this.H0.N = false;
        i1(false);
        kq7.w1(this.currentAccount).q4(nicVar.users, false);
        kq7.w1(this.currentAccount).j4(nicVar.chats, false);
        ArrayList arrayList = this.s0;
        boolean z = false;
        for (int i = 0; i < nicVar.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = nicVar.events.get(i);
            long j = tL_channelAdminLogEvent.id;
            fv6 fv6Var = this.p0;
            if (fv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent.id);
                vh7 vh7Var2 = new vh7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.r0, this.f, this.X, false);
                if (vh7Var2.U != xd2.y) {
                    fv6Var.k(tL_channelAdminLogEvent.id, vh7Var2);
                }
                z = true;
            }
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            vh7 vh7Var3 = (vh7) arrayList.get(size);
            if (vh7Var3 != null && vh7Var3.U != xd2.a && vh7Var3.P1() >= 0) {
                this.q0.k(vh7Var3.P1(), vh7Var3);
            }
            if (vh7Var3 != null && (message = vh7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            vh7Var = null;
                            break;
                        }
                        if (size != i2) {
                            vh7Var = (vh7) arrayList.get(i2);
                            if (vh7Var.U != xd2.b && vh7Var.P1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i2++;
                    }
                    if (vh7Var != null) {
                        vh7Var3.C = vh7Var;
                    }
                }
                arrayList2.add(vh7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            q57.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new ci1(this, b), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        an.Y3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        ri1 ri1Var = this.I;
        if (ri1Var != null) {
            ri1Var.f();
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            if (this.t0.isEmpty() && TextUtils.isEmpty(this.A0)) {
                b = 8;
            }
            t7Var.setVisibility(b);
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wf2 wf2Var;
        vh7 messageObject;
        wf2 wf2Var2;
        vh7 messageObject2;
        wf2 wf2Var3;
        vh7 messageObject3;
        boolean z;
        if (i == e38.r4) {
            cw cwVar = this.w;
            if (cwVar != null) {
                cwVar.n1();
                return;
            }
            return;
        }
        if (i != e38.j2) {
            if (i == e38.h2 || i == e38.i2) {
                cw cwVar2 = this.w;
                if (cwVar2 != null) {
                    int childCount = cwVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof wf2) && (messageObject = (wf2Var = (wf2) childAt).getMessageObject()) != null) {
                            if (vh7.d5(messageObject.k) || messageObject.U3()) {
                                wf2Var.i4(false, true, false);
                            } else if (messageObject.s4() && !MediaController.x().H(messageObject)) {
                                wf2Var.p0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != e38.g2) {
                if (i != e38.I4 || this.fragmentView == null) {
                    return;
                }
                this.b0.O(ord.q0());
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
                    if ((childAt2 instanceof wf2) && (messageObject2 = (wf2Var2 = (wf2) childAt2).getMessageObject()) != null && messageObject2.i1() == num.intValue()) {
                        vh7 vh7Var = MediaController.x().y0;
                        if (vh7Var != null) {
                            messageObject2.b0 = vh7Var.b0;
                            messageObject2.i0 = vh7Var.i0;
                            messageObject2.j0 = vh7Var.j0;
                            wf2Var2.o4();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((vh7) objArr[0]).s4()) {
            MediaController.x().o0(V0(true), this.i0, this.h0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof wf2) {
                    wf2 wf2Var4 = (wf2) childAt3;
                    vh7 messageObject4 = wf2Var4.getMessageObject();
                    if (this.h0 != null && messageObject4.s4() && MediaController.x().H(messageObject4)) {
                        ImageReceiver photoImage = wf2Var4.getPhotoImage();
                        this.h0.setTranslationX(photoImage.O0);
                        this.h0.setTranslationY(wf2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
                        this.fragmentView.invalidate();
                        this.h0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.h0 != null) {
                vh7 vh7Var2 = MediaController.x().y0;
                if (z) {
                    MediaController.x().i0(true);
                } else {
                    this.h0.setTranslationY((-an.u) - 100);
                    this.fragmentView.invalidate();
                    if (vh7Var2 != null && vh7Var2.s4() && (this.Z || MediaController.x().L0 != null)) {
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
                if ((childAt4 instanceof wf2) && (messageObject3 = (wf2Var3 = (wf2) childAt4).getMessageObject()) != null) {
                    if (vh7.d5(messageObject3.k) || messageObject3.U3()) {
                        wf2Var3.i4(false, true, false);
                    } else if (messageObject3.s4()) {
                        wf2Var3.p0(null, false);
                        if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.T5();
                            wf2Var3.invalidate();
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

    public final void e1(nic nicVar) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        kq7.w1(this.currentAccount).q4(nicVar.users, false);
        kq7.w1(this.currentAccount).j4(nicVar.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < nicVar.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = nicVar.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            fv6 fv6Var = this.p0;
            if (fv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent2.id);
                vh7 vh7Var = new vh7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.X, false);
                if (vh7Var.U != xd2.y && (((tL_channelAdminLogEvent = vh7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !fv6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.s0.add(0, vh7Var);
                    fv6Var.k(tL_channelAdminLogEvent2.id, vh7Var);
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
        ri1 ri1Var;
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
        oyc oycVar = new oyc();
        oycVar.channel = kq7.k1(this.f);
        oycVar.q = this.A0;
        oycVar.limit = 50;
        if (z || arrayList.isEmpty()) {
            oycVar.max_id = 0L;
        } else {
            oycVar.max_id = this.S;
        }
        oycVar.min_id = 0L;
        z1c z1cVar = this.z0;
        if (z1cVar != null) {
            oycVar.events_filter = z1cVar;
        }
        if (this.B0 != null) {
            oycVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                oycVar.admins.add(kq7.w1(this.currentAccount).u1((TLRPC.User) this.B0.n(i)));
            }
        }
        o1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(oycVar, new zh1(this, (byte) 3));
        if (!z || (ri1Var = this.I) == null) {
            return;
        }
        ri1Var.f();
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
        arrayList.add(new ssd(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.ye));
        arrayList.add(new ssd(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A8));
        arrayList.add(new ssd(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.y8));
        arrayList.add(new ssd(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.z8));
        arrayList.add(new ssd(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.u8));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Mb));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Hd));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Nb));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Pd));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Tb));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Qd));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Ub));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.hc));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.jc));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.ic));
        arrayList.add(new ssd(this.w, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.af));
        arrayList.add(new ssd(this.w, 131072, new Class[]{hj2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (rsd) null, ord.rf));
        View view = this.r;
        int i = ord.Wc;
        arrayList.add(new ssd(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.P, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        oyc oycVar = new oyc();
        oycVar.channel = kq7.k1(this.f);
        oycVar.q = this.A0;
        oycVar.limit = 10;
        oycVar.max_id = 0L;
        oycVar.min_id = 0L;
        z1c z1cVar = this.z0;
        if (z1cVar != null) {
            oycVar.events_filter = z1cVar;
        }
        byte b = 0;
        if (this.B0 != null) {
            oycVar.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                oycVar.admins.add(kq7.w1(this.currentAccount).u1((TLRPC.User) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(oycVar, new zh1(this, b));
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
            this.Q0 = view instanceof wf2 ? ((wf2) view).getMessageObject().T : view instanceof zn1 ? ((zn1) view).getMessageObject().T : 0L;
            this.R0 = i2;
            this.S0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(vh7 vh7Var) {
        wf2 wf2Var = this.N0;
        if (wf2Var != null) {
            wf2Var.ie = 0;
            wf2Var.je = null;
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
    public final void k1(vh7 vh7Var) {
        int i;
        int i2;
        int indexOf;
        int r0;
        vh7 messageObject;
        ArrayList arrayList = this.t0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                ri1 ri1Var = this.I;
                int i3 = ri1Var.f;
                if (K0 >= i3 && K0 < ri1Var.h) {
                    vh7 vh7Var2 = (vh7) arrayList.get(K0 - i3);
                    if (vh7Var2.U != xd2.b && vh7Var2.P1() != 0 && !vh7Var2.C4()) {
                        i2 = K0 - this.I.f;
                        i = (vh7Var2.P1() < vh7Var.P1() ? 1 : 0) ^ 1;
                        this.H.b = i;
                        indexOf = arrayList.indexOf(vh7Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.H.b = i;
                            }
                            ci1 ci1Var = this.M0;
                            if (ci1Var != null) {
                                an.r(ci1Var);
                                this.M0 = null;
                            }
                            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.L0 = vh7Var.P1();
                            int indexOf2 = arrayList.indexOf(vh7Var) + this.I.f;
                            q1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof wf2) {
                                    vh7 messageObject2 = ((wf2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.P1() == vh7Var.P1()) {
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
                                    if ((childAt instanceof zn1) && (messageObject = ((zn1) childAt).getMessageObject()) != null && messageObject.P1() == vh7Var.P1()) {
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
                                wf2 wf2Var = this.N0;
                                if (wf2Var == null) {
                                    wf2Var = new wf2(getParentActivity(), this.currentAccount);
                                    this.N0 = wf2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                wf2Var.l6 = chat != null;
                                wf2Var.q6 = yg2.T(chat) && chat.megagroup;
                                r0 = this.N0.r0(vh7Var, null, false);
                            }
                            int max = Math.max(-an.M(2.0f), (this.w.getMeasuredHeight() - r0) / 2);
                            j1(vh7Var);
                            ti1 ti1Var = this.P0;
                            ti1Var.a = vh7Var;
                            ti1Var.e = max;
                            j97 j97Var = this.H;
                            j97Var.b = i;
                            ti1Var.b = indexOf2;
                            ti1Var.d = max;
                            ti1Var.c = false;
                            j97Var.d(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(vh7Var);
        if (indexOf == -1) {
        }
    }

    public final void m1(slc slcVar, HashMap hashMap) {
        kq7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull P0 = messagesController.P0(chat.id);
        s56 s56Var = new s56(this.b0.getContext(), slcVar.invite, P0, hashMap, this, P0.id, false, yg2.T(chat));
        s56Var.c2 = new ki1(this);
        s56Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(an.M(8.0f), an.M(3.0f), an.M(8.0f), an.M(3.0f));
            this.P.setText(an.X2(qo6.M0(2131747770, null)));
            return;
        }
        if (this.B0 != null || this.z0 != null) {
            this.O.setVisibility(8);
            this.P.setPadding(an.M(8.0f), an.M(3.0f), an.M(8.0f), an.M(3.0f));
            this.P.setText(an.X2(qo6.M0(2131747769, null)));
            return;
        }
        this.O.setVisibility(0);
        this.P.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        boolean z = this.f.megagroup;
        ac acVar = this.P;
        if (z) {
            SpannableStringBuilder X2 = an.X2(qo6.M0(2131750935, null));
            n1(X2);
            acVar.setText(X2);
        } else {
            SpannableStringBuilder X22 = an.X2(qo6.M0(2131750934, null));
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
        e38.e().b(this, e38.r4);
        e38.f(this.currentAccount).b(this, e38.j2);
        e38.f(this.currentAccount).b(this, e38.i2);
        e38.f(this.currentAccount).b(this, e38.h2);
        e38.f(this.currentAccount).b(this, e38.g2);
        e38.e().b(this, e38.I4);
        f1(true);
        wyc wycVar = new wyc();
        wycVar.channel = kq7.k1(this.f);
        wycVar.filter = new TLRPC.TL_channelParticipantsAdmins();
        wycVar.offset = 0;
        wycVar.limit = e38.d3;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(wycVar, new zh1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new d10((byte) 3));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.e().n(this, e38.r4);
        e38.f(this.currentAccount).n(this, e38.j2);
        e38.f(this.currentAccount).n(this, e38.i2);
        e38.f(this.currentAccount).n(this, e38.h2);
        e38.f(this.currentAccount).n(this, e38.g2);
        e38.e().n(this, e38.I4);
        this.C0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        si1 si1Var = this.b0;
        if (si1Var != null) {
            x2f x2fVar = si1Var.w;
            if (x2fVar != null) {
                x2fVar.b(false);
            }
            si1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.n0 = true;
        this.o0 = true;
        mq4 mq4Var = mq4.f;
        if (mq4Var == null || !mq4Var.a) {
            return;
        }
        mq4 p = mq4.p();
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
        si1 si1Var = this.b0;
        if (si1Var != null) {
            x2f x2fVar = si1Var.w;
            if (x2fVar != null) {
                x2fVar.b(true);
            }
            si1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            ri1 ri1Var = this.I;
            if (ri1Var != null) {
                ri1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(ord.v0(null, ord.Tc, false));
            }
        } catch (Exception e) {
            mk4.g(e, true);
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
            if (childAt instanceof eg2) {
                eg2 eg2Var = (eg2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                eg2Var.f = y;
                eg2Var.h = backgroundSizeY;
            } else if (childAt instanceof wf2) {
                wf2 wf2Var = (wf2) childAt;
                int top = wf2Var.getTop();
                wf2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = wf2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                wf2Var.U3(i4, measuredHeight2 - i4, (this.b0.getHeightWithKeyboard() - an.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                vh7 messageObject = wf2Var.getMessageObject();
                if (this.h0 != null && messageObject.s4() && MediaController.x().H(messageObject)) {
                    ImageReceiver photoImage = wf2Var.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof zn1) {
                zn1 zn1Var = (zn1) childAt;
                zn1Var.g0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (zn1Var.T()) {
                    zn1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof wf2) || (childAt instanceof zn1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                mi1 mi1Var = this.H0;
                if ((mi1Var == null || (!mi1Var.a0(childAt) && !this.H0.Z(childAt))) && (childAt instanceof zn1) && ((zn1) childAt).getMessageObject().l0) {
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
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null && vh7Var.s4() && this.Z) {
                    MediaController.x().i0(false);
                }
            }
        }
        if (view != null) {
            this.Q.b0((view instanceof wf2 ? ((wf2) view).getMessageObject() : ((zn1) view).getMessageObject()).k.date, false, true);
        }
        this.T = false;
        if (!(view3 instanceof wf2) && !(view3 instanceof zn1)) {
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
                if (childAt instanceof wf2) {
                    wf2 wf2Var = (wf2) childAt;
                    vh7 messageObject = wf2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.D()) {
                            wf2Var.setDrawSelectionBackground(false);
                            wf2Var.z3(false, true);
                            wf2Var.B3(false, false, true);
                        }
                        wf2Var.setHighlighted(this.L0 != Integer.MAX_VALUE && messageObject.P1() == this.L0);
                        if (this.L0 != Integer.MAX_VALUE) {
                            ci1 ci1Var = this.M0;
                            if (ci1Var != null) {
                                an.r(ci1Var);
                            }
                            ci1 ci1Var2 = new ci1(this, r5 ? (byte) 1 : (byte) 0);
                            this.M0 = ci1Var2;
                            an.i3(ci1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.A0)) {
                            wf2Var.I3(null);
                        } else {
                            wf2Var.I3(this.A0);
                        }
                        wf2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof zn1) {
                    zn1 zn1Var = (zn1) childAt;
                    zn1Var.setMessageObject(zn1Var.getMessageObject());
                    zn1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                }
            }
        }
    }
}
