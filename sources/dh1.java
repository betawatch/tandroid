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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dh1 extends e implements ut7 {
    public static int R0 = 10;
    public static final int[] S0 = {yt7.V, yt7.r, yt7.s, yt7.C, yt7.I0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final rg1 D0;
    public v07 E;
    public ug1 E0;
    public ah1 F;
    public final ArrayList F0;
    public TextView G;
    public final qm6 G0;
    public mw1 H;
    public pg1 H0;
    public FrameLayout I;
    public int I0;
    public y92 J;
    public lg1 J0;
    public LinearLayout K;
    public qd2 K0;
    public ImageView L;
    public int L0;
    public zb M;
    public final ch1 M0;
    public km1 N;
    public long N0;
    public t7 O;
    public int O0;
    public long P;
    public int P0;
    public boolean Q;
    public final RectF Q0;
    public boolean R;
    public AnimatorSet S;
    public boolean T;
    public final int[] U;
    public boolean V;
    public boolean W;
    public p02 X;
    public bh1 Y;
    public k97 Z;
    public final r35 a;
    public TLRPC.ChannelParticipant a0;
    public final nm0 b;
    public FrameLayout b0;
    public final nm0 c;
    public ImageView c0;
    public final at3 d;
    public tta d0;
    public final int e;
    public ld e0;
    public final TLRPC.Chat f;
    public ay f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final qm6 m0;
    public FrameLayout n;
    public final qm6 n0;
    public final HashMap o0;
    public final ArrayList p0;
    public final ArrayList q0;
    public View r;
    public final HashSet r0;
    public RadialProgressView s;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public ArrayList v0;
    public xu w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public rs y;
    public qm6 y0;
    public final io z0;

    public dh1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new qm6();
        this.n0 = new qm6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new io(S0);
        this.A0 = new HashMap();
        this.D0 = new rg1(this);
        this.F0 = new ArrayList();
        this.G0 = new qm6();
        this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.M0 = new ch1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        t25 t25Var = this.glassEngine;
        t25Var.a = new ig1(this);
        r35 r35Var = new r35();
        this.a = r35Var;
        nm0 nm0Var = new nm0(r35Var, r35Var, r35Var);
        this.b = nm0Var;
        nm0Var.j = t25Var;
        if (Build.VERSION.SDK_INT < 31 || !fma.f()) {
            this.d = null;
            this.e = 0;
            nm0 nm0Var2 = new nm0(r35Var, r35Var, r35Var);
            this.c = nm0Var2;
            nm0Var2.j = this.glassEngine;
        } else {
            at3 at3Var = new at3(false);
            this.d = at3Var;
            this.glassEngine.a(at3Var);
            q35 q35Var = new q35(r35Var);
            q35Var.d = at3Var;
            q35Var.e = -3;
            q35Var.f = r35Var;
            if (wc6.e(262144)) {
                q35 q35Var2 = new q35(r35Var);
                q35Var2.d = at3Var;
                q35Var2.e = -2;
                q35Var2.f = r35Var;
                nm0 nm0Var3 = new nm0(q35Var2, q35Var2, q35Var2);
                this.c = nm0Var3;
                nm0Var3.j = this.glassEngine;
                int M = wc6.e(262144) ? ul.M(8.0f) : ul.M(48.0f);
                nm0Var3.d = M;
                nm0Var3.e = M;
                nm0Var3.k = true;
                this.e = 0;
            } else {
                nm0 nm0Var4 = new nm0(q35Var, q35Var, q35Var);
                this.c = nm0Var4;
                nm0Var4.j = this.glassEngine;
                int M2 = wc6.e(262144) ? ul.M(8.0f) : ul.M(48.0f);
                nm0Var4.d = M2;
                nm0Var4.e = M2;
                this.e = ul.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static hz8 P0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (ro2 ro2Var : (ro2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), ro2.class)) {
            if (ro2Var != null) {
                Drawable drawable = ro2Var.c;
                if (drawable instanceof hz8) {
                    return (hz8) drawable;
                }
            }
        }
        return null;
    }

    public static void d1(int i, k97 k97Var) {
        if (k97Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = k97Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = k97Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            k97Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = fg6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        k97Var.j5();
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = ul.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            cm1.j();
            spannableStringBuilder.setSpan(cm1.g(ul.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final k97 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        k97 k97Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            if (i >= arrayList2.size()) {
                k97Var = null;
                break;
            }
            k97Var = (k97) arrayList2.get(i);
            if (k97Var != null && k97Var.U == 1 && k97Var.J0 == j) {
                break;
            }
            i++;
        }
        if (k97Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((k97) arrayList.get(0)).k.date;
            } catch (Exception e) {
                if4.g(e, true);
            }
            k97Var = new k97(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        k97Var.U = 1;
        if (!z2 || arrayList.size() <= 1) {
            k97Var.J0 = -1L;
        } else {
            k97Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k97.F5(fg6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new c10(b2)).distinct().map(new jg1(this, b)).filter(new sh(b2)).limit(4L).toArray())), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            hz8 P0 = P0(k97Var.v);
            if (P0 == null) {
                P0 = new hz8(fg6.M0(z ? 2131750994 : 2131750993, null));
                Typeface o = ul.o();
                zn znVar = P0.a;
                znVar.x(o);
                znVar.w(ul.M(10.0f));
                if (P0.c != -1) {
                    P0.c = -1;
                    P0.invalidateSelf();
                }
                P0.a(503316480);
            } else {
                P0.a.t(fg6.M0(z ? 2131750994 : 2131750993, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), ul.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new ro2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        k97Var.v = spannableStringBuilder;
        k97 k97Var2 = arrayList.size() > 0 ? (k97) f10.g(1, arrayList) : null;
        if (k97Var2 != null) {
            long j3 = k97Var2.T;
            qm6 qm6Var = this.G0;
            if (!qm6Var.d(j3)) {
                long j4 = k97Var2.T;
                int i2 = R0;
                R0 = i2 + 1;
                qm6Var.k(j4, Integer.valueOf(i2));
            }
            k97Var.m1 = ((Integer) qm6Var.f(k97Var2.T)).intValue();
        }
        return k97Var;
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
    public final void J0(Bundle bundle, long j) {
        TLRPC.Chat chat = this.f;
        if (!chat.megagroup || this.v0 == null || !se2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.v0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.v0.get(i);
            if (k97.C1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void K0(k97 k97Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fg6.M0(R.string.AppName, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
        if (k97Var.D == 3) {
            wdVar.U = fg6.M0(2131747857, null);
        } else {
            wdVar.U = fg6.a0(null, null, 2131747884, k97Var.F0().mime_type);
        }
        showDialog(wdVar);
    }

    public final void L0(boolean z) {
        rs rsVar = this.y;
        if (rsVar == null || this.k0) {
            return;
        }
        int K0 = rsVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.F.getClass();
            if (K0 > (z ? 4 : 1) || this.t0 || this.s0) {
                return;
            }
            X0(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (yw6.d0(r1.currentAccount).D0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (yw6.d0(r1.currentAccount).O.containsKey(r10.short_name) == false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean M0(View view, float f, float f2) {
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
        TLRPC.User X1;
        dh1 dh1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        k97 messageObject = view instanceof qd2 ? ((qd2) view).getMessageObject() : view instanceof km1 ? ((km1) view).getMessageObject() : null;
        if (messageObject == null) {
            return false;
        }
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = messageObject.L1;
        int i = messageObject.D;
        if (i != 6) {
            if (i == 10 || i == 11 || i == 16) {
                num = 5;
                num2 = 10;
                if (messageObject.f1() != 0) {
                    c = 1;
                }
            } else {
                if (k97.R4(messageObject.k)) {
                    num = 5;
                } else if (messageObject.t4() || messageObject.K2()) {
                    num = 5;
                    TLRPC.InputStickerSet k1 = k97.k1(messageObject.k);
                    if (k1 instanceof TLRPC.TL_inputStickerSetID) {
                        num2 = 10;
                    } else {
                        num2 = 10;
                        if (k1 instanceof TLRPC.TL_inputStickerSetShortName) {
                        }
                        c = 2;
                    }
                } else {
                    if (messageObject.h4()) {
                        if (messageObject.h4()) {
                            boolean z2 = j21.a;
                        }
                        if (messageObject.D != 12) {
                            num = 5;
                            num2 = 10;
                            c = '\b';
                        } else {
                            num = 5;
                            num2 = 10;
                            if (messageObject.G3()) {
                                c = 3;
                            }
                            c = 2;
                        }
                    }
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.F0() != null || messageObject.J3() || k97.L4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            df4 fileLoader = dh1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (df4.O(message2, false, true).exists()) {
                                z = true;
                            }
                        }
                        if (z) {
                            if (messageObject.F0() != null && (str = messageObject.F0().mime_type) != null) {
                                if (messageObject.J0().toLowerCase().endsWith("attheme")) {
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
            dh1Var.Z = messageObject;
            if (dh1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            k97 k97Var = messageObject;
            TLRPC.Chat chat = dh1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        lx5 lx5Var = new lx5(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().N0(chat.id), null, this, chat.id, false, se2.V(chat));
                        lx5Var.a2 = false;
                        lx5Var.show();
                        return true;
                    }
                }
                dh1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != dh1Var.getMessagesController().O3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof km1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = dh1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(dh1Var.getThemedColor(svb.vj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, ul.M(10.0f), ul.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) fg6.M0(2131750953, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) fg6.M0(2131752485, null));
                        spannableStringBuilder.setSpan(new e41(dh1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        z31 I = h41.b0(dh1Var).I(R.raw.msg_antispam, fg6.M0(2131752428, null), ul.I2(fg6.M0(2131752429, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    f10.s(null, 2131745892, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            k97 k97Var2 = dh1Var.Z;
            if (k97Var2.D == 0 || k97Var2.z != null) {
                f10.t(null, 2131751725, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = dh1Var.Z.L1;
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
                            showDialog(new icb(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        wh5 wh5Var = new wh5(chat.id, 0);
                        TLRPC.ChatFull N0 = dh1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            wh5Var.j0(N0);
                            dh1Var.presentFragment(wh5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && se2.y(13, chat)) {
                        tk2 tk2Var = new tk2(dh1Var.getParentActivity(), chat);
                        tk2Var.r1 = new ng1(dh1Var);
                        dh1Var.showDialog(tk2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = dh1Var.Z.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && k97.N3(messageMedia.webpage.document)) {
                    f10.t(null, 2131745603, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    f10.s(null, 2131754202, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(fg6.M0(2131745604, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(fg6.M0(2131745132, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        f10.s(null, 2131754200, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(fg6.M0(2131745604, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(fg6.M0(2131745132, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        f10.t(null, 2131745602, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(fg6.M0(2131745604, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(fg6.M0(2131745132, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = dh1Var.Z.k;
                        if (k97.o1(message3) == null || !k97.F3(k97.o1(message3).document)) {
                            arrayList.add(fg6.M0(2131754362, null));
                        } else {
                            arrayList.add(fg6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = dh1Var.Z.k.media.user_id;
                        TLRPC.User X12 = j != 0 ? qh7.s1(dh1Var.currentAccount).X1(Long.valueOf(j)) : null;
                        if (X12 != null && X12.id != uic.h(dh1Var.currentAccount).e() && nx2.r(dh1Var.currentAccount).g0.get(Long.valueOf(X12.id)) == null) {
                            f10.s(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(dh1Var.Z.k.media.phone_number)) {
                            f10.t(null, 2131751725, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(fg6.M0(2131752608, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (k97.L4(dh1Var.Z.k)) {
                f10.t(null, 2131745602, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(fg6.M0(2131745132, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (dh1Var.Z.J3()) {
                    f10.t(null, 2131745584, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(fg6.M0(2131745132, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (dh1Var.Z.F0() != null) {
                        if (k97.N3(dh1Var.Z.F0())) {
                            str2 = null;
                            f10.t(null, 2131745603, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        f10.t(str2, 2131745604, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(fg6.M0(2131745132, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        f10.t(null, 2131745602, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            kg1 kg1Var = new kg1(dh1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (se2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = k97Var.k) != null && message.from_id != null && (X1 = dh1Var.getMessagesController().X1(Long.valueOf(dh1Var.Z.k.from_id.user_id))) != null && !ijc.D(X1)) {
                    dh1Var.getMessagesController().K0(chat, X1, new lv0(dh1Var, arrayList, arrayList3, arrayList2, kg1Var, (byte) 2));
                    return true;
                }
            }
            kg1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        dh1Var.Z = messageObject;
        if (dh1Var.getParentActivity() != null) {
        }
    }

    public final TextureView N0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            ld ldVar = new ld((byte) 7, (Context) getParentActivity(), (Object) this);
            this.e0 = ldVar;
            ldVar.setOutlineProvider(new mj((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            ay ayVar = new ay(getParentActivity());
            this.f0 = ayVar;
            ayVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, n0f.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, n0f.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            bh1 bh1Var = this.Y;
            ld ldVar2 = this.e0;
            int i = ul.u;
            bh1Var.addView(ldVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void O0() {
        ArrayList arrayList;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.F0.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList4 = this.p0;
            if (i >= arrayList4.size()) {
                ArrayList arrayList5 = this.q0;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                return;
            }
            k97 k97Var = (k97) arrayList4.get(i);
            long j = (k97Var == null || (tL_channelAdminLogEvent2 = k97Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (k97Var.m1 <= 0) {
                int i2 = R0;
                R0 = i2 + 1;
                k97Var.m1 = i2;
            }
            int i3 = i + 1;
            k97 k97Var2 = i3 < arrayList4.size() ? (k97) arrayList4.get(i3) : null;
            long j2 = (k97Var2 == null || (tL_channelAdminLogEvent = k97Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(k97Var);
            } else {
                arrayList2.add(k97Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = k97Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((k97) arrayList3.get(size2)).U == 1; size2--) {
                    arrayList6.add((k97) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    k97 k97Var3 = (k97) f10.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.x0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(k97Var3.T);
                    HashSet hashSet = this.r0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            d1(0, (k97) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        d1(arrayList3.size() - 1, k97Var3);
                        arrayList2.add(k97Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = k97Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        k97Var3.M1 = true;
                        this.F.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.F.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = k97Var.T;
                    k97 I0 = I0(j3, k97Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(I0);
                }
                if (!arrayList6.isEmpty()) {
                    k97 k97Var4 = (k97) f10.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(I0(k97Var4.T, k97Var4.L1.user_id, arrayList6, true, false));
                }
                arrayList.clear();
            }
            i = i3;
            arrayList3 = arrayList;
        }
    }

    public final void Q0(boolean z) {
        if (this.N.getTag() == null || this.Q) {
            return;
        }
        if (!this.T || this.R) {
            this.N.setTag(null);
            if (!z) {
                AnimatorSet animatorSet = this.S;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    this.S = null;
                }
                this.N.setAlpha(0.0f);
                return;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.S = animatorSet2;
            animatorSet2.setDuration(150L);
            this.S.playTogether(ObjectAnimator.ofFloat(this.N, "alpha", 0.0f));
            this.S.addListener(new f91((Object) this, (byte) 4));
            this.S.setStartDelay(500L);
            this.S.start();
        }
    }

    public final void R0(int i) {
        at3 at3Var;
        if (Build.VERSION.SDK_INT < 31 || (at3Var = this.d) == null) {
            return;
        }
        if (v1e.a(i, 4)) {
            d35 e = this.glassEngine.e();
            e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
            at3Var.h(e);
        }
        bh1 bh1Var = this.Y;
        Objects.requireNonNull(bh1Var);
        at3Var.e(new ps0(bh1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [k97, org.telegram.tgnet.TLRPC$ChannelParticipant] */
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
    public final void S0(int i, ArrayList arrayList, Integer num) {
        TLRPC.Chat M0;
        File file;
        TLRPC.User X1;
        if (this.Z == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        pg1 pg1Var = this.H0;
        if (pg1Var != null) {
            pg1Var.dismiss();
        }
        k97 k97Var = this.Z;
        if (k97Var != null) {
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
                    String str = k97Var.k.attachPath;
                    if (str != null && str.length() > 0 && !iq1.u(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        df4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.Z.k;
                        fileLoader.getClass();
                        str = df4.O(message, false, true).toString();
                    }
                    int i2 = this.Z.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || j21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.Z = null;
                            this.a0 = null;
                            return;
                        }
                        MediaController.g0(str, getParentActivity(), this.Z.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = k97Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.Z.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        df4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.Z.k;
                        fileLoader2.getClass();
                        File O = df4.O(message2, false, true);
                        if (O.exists()) {
                            file = O;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            rs rsVar = this.y;
                            if (rsVar != null) {
                                if (rsVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.i0 = K0;
                                    md9 md9Var = (md9) this.w.L(K0);
                                    if (md9Var != null) {
                                        this.j0 = md9Var.a.getTop();
                                    } else {
                                        this.i0 = -1;
                                    }
                                } else {
                                    this.i0 = -1;
                                }
                            }
                            rvb u = svb.u(file, this.Z.J0(), null, true);
                            if (u != null) {
                                presentFragment(new jyb(u));
                            } else {
                                this.i0 = -1;
                                if (getParentActivity() == null) {
                                    this.Z = null;
                                    this.a0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M02 = fg6.M0(R.string.AppName, null);
                                wd wdVar = alertDialog$Builder.a;
                                wdVar.S = M02;
                                wdVar.U = fg6.M0(2131748947, null);
                                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                showDialog(wdVar);
                            }
                        } else if (fg6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M03 = fg6.M0(R.string.AppName, null);
                            wd wdVar2 = alertDialog$Builder2.a;
                            wdVar2.S = M03;
                            wdVar2.U = fg6.M0(2131748948, null);
                            alertDialog$Builder2.j(fg6.M0(2131747506, null), null);
                            showDialog(wdVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = k97Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !iq1.u(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        df4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.Z.k;
                        fileLoader3.getClass();
                        str3 = df4.O(message3, false, true).toString();
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(this.Z.F0().mime_type);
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, fg6.M0(2131745132, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new icb(getParentActivity(), this, k97.k1(this.Z.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !j21.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String C = df4.C(this.Z.F0());
                                if (TextUtils.isEmpty(C)) {
                                    C = this.Z.T0();
                                }
                                String str4 = C;
                                String str5 = this.Z.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !iq1.u(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    df4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.Z.k;
                                    fileLoader4.getClass();
                                    str5 = df4.O(message4, false, true).toString();
                                }
                                MediaController.g0(str5, getParentActivity(), this.Z.J3() ? 3 : 2, str4, this.Z.F0() != null ? this.Z.F0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            break;
                        case 11:
                            qh7.s1(this.currentAccount).F4(this.Z, k97Var.F0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.Z.k.media.user_id);
                                    bundle.putString("phone", this.Z.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new dw2(bundle));
                                    break;
                                case 16:
                                    ul.g(k97Var.k.media.phone_number);
                                    h41.b0(this).i(fg6.M0(2131746970, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.Z.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.a0 != null) {
                                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(ai3.n(this.a0.peer)));
                                                TLRPC.ChannelParticipant channelParticipant = this.a0;
                                                if (channelParticipant.banned_rights == null) {
                                                    channelParticipant.banned_rights = new TLRPC.TL_chatBannedRights();
                                                }
                                                TLRPC.TL_chatBannedRights tL_chatBannedRights = this.a0.banned_rights;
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
                                                getMessagesController().b5(chat.id, X12, null, this.a0.banned_rights, true, getFragmentForAlert(1), new d41(this, X12, (byte) 18));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            TLRPC.TL_channels_reportAntiSpamFalsePositive tL_channels_reportAntiSpamFalsePositive = new TLRPC.TL_channels_reportAntiSpamFalsePositive();
                                            tL_channels_reportAntiSpamFalsePositive.channel = getMessagesController().h1(chat.id);
                                            tL_channels_reportAntiSpamFalsePositive.msg_id = this.Z.M1();
                                            getConnectionsManager().sendRequest(tL_channels_reportAntiSpamFalsePositive, new hg1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().c0(chat.id, getMessagesController().m1(this.Z.k.from_id), false, new lg1(this, b));
                                            if ((this.Z.k.from_id instanceof TLRPC.TL_peerUser) && h41.a(this) && (X1 = getMessagesController().X1(Long.valueOf(this.Z.k.from_id.user_id))) != null) {
                                                h41.D(this, X1, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = k97Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !iq1.u(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        df4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.Z.k;
                        fileLoader5.getClass();
                        str6 = df4.O(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || j21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.Z = null;
                        this.a0 = null;
                        return;
                    }
                    MediaController.g0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long a1 = k97Var.a1();
                if (0 != a1) {
                    if (a1 > 0) {
                        TLRPC.User X13 = qh7.s1(this.currentAccount).X1(Long.valueOf(a1));
                        if (X13 != null) {
                            spannableStringBuilder.append((CharSequence) nx2.m(0, X13.first_name, X13.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (a1 < 0 && (M0 = qh7.s1(this.currentAccount).M0(Long.valueOf(-a1))) != null) {
                        spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(k97Var.v)) {
                    spannableStringBuilder.append((CharSequence) k97Var.k.message);
                } else {
                    spannableStringBuilder.append(k97Var.v);
                }
                ul.g(spannableStringBuilder);
                h41.b0(this).i(fg6.M0(2131748333, null)).j();
            }
            this.Z = r8;
            this.a0 = r8;
        }
    }

    public final void T0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        ArrayList arrayList4 = arrayList;
        if (arrayList4.isEmpty() || getParentActivity() == null) {
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, getResourceProvider(), getParentActivity());
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(ul.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        qwb.h(svb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), n0f.o(-1, 8));
            } else {
                c8 c8Var = new c8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                c8Var.setMinimumWidth(ul.M(200.0f));
                c8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    c8Var.d(getThemedColor(svb.q7), getThemedColor(svb.p7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8Var.setOnClickListener(new xf((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        og1 og1Var = new og1(this, this.Y.getContext(), (byte) 0);
        og1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, n0f.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        og1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        pg1 pg1Var = new pg1(this, og1Var);
        this.H0 = pg1Var;
        pg1Var.e = true;
        pg1Var.c = (short) 220;
        pg1Var.setOutsideTouchable(true);
        this.H0.setClippingEnabled(true);
        this.H0.setAnimationStyle(R.style.PopupContextAnimation);
        this.H0.setFocusable(true);
        og1Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
        this.H0.setInputMethodMode(2);
        this.H0.setSoftInputMode(48);
        this.H0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - og1Var.getMeasuredWidth()) + rect.left) - ul.M(28.0f);
        if (left < ul.M(6.0f)) {
            left = ul.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - ul.M(6.0f)) - og1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - ul.M(6.0f)) - og1Var.getMeasuredWidth();
        }
        if (ul.Q1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.Y.getHeight();
        int M = ul.M(48.0f) + og1Var.getMeasuredHeight();
        int J = this.Y.J();
        if (J > ul.M(20.0f)) {
            height += J;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > ul.M(240.0f)) {
                i += ul.M(240.0f) - M;
            }
            if (i < this.w.getY() + ul.M(24.0f)) {
                i = (int) (this.w.getY() + ul.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - ul.M(8.0f)) {
                    i = i3 - ul.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : ul.m;
        }
        og1Var.setMaxHeight(height - i);
        this.H0.showAtLocation(this.w, 51, left, i);
        this.H0.b();
    }

    public final void U0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().k4(tL_channels_channelParticipants.users, false);
            getMessagesController().d4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                qg1 qg1Var = new qg1();
                qg1Var.user_id = getMessagesController().O3;
                qg1Var.peer = getMessagesController().y1(qg1Var.user_id);
                long j = getMessagesController().O3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new hg1(this, (byte) 1));
                }
                this.v0.add(0, qg1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof lb) {
                ((lb) dialog).U0(this.v0);
            }
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        k97 k97Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        qh7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        qh7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.p0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            b = 1;
            if (i2 >= tL_channels_adminLogResults.events.size()) {
                break;
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            qm6 qm6Var = this.m0;
            if (qm6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                k97 k97Var2 = new k97(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (k97Var2.U >= 0) {
                    qm6Var.k(tL_channelAdminLogEvent.id, k97Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            k97 k97Var3 = (k97) arrayList.get(size);
            if (k97Var3 != null && k97Var3.U != 0 && k97Var3.M1() >= 0) {
                this.n0.k(k97Var3.M1(), k97Var3);
            }
            if (k97Var3 != null && (message = k97Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            k97Var = null;
                            break;
                        }
                        if (size != i3) {
                            k97Var = (k97) arrayList.get(i3);
                            if (k97Var.U != 1 && k97Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (k97Var != null) {
                        k97Var3.C = k97Var;
                    }
                }
                arrayList2.add(k97Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            yw6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new lg1(this, b), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        ul.V3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        ah1 ah1Var = this.F;
        if (ah1Var != null) {
            ah1Var.f();
        }
        t7 t7Var = this.O;
        if (t7Var != null) {
            if (this.q0.isEmpty() && TextUtils.isEmpty(this.x0)) {
                i = 8;
            }
            t7Var.setVisibility(i);
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.u0 = false;
        this.E0.N = false;
        a1(false);
        qh7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        qh7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            qm6 qm6Var = this.m0;
            if (qm6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                k97 k97Var = new k97(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (k97Var.U >= 0 && (((tL_channelAdminLogEvent = k97Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !qm6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, k97Var);
                    qm6Var.k(tL_channelAdminLogEvent2.id, k97Var);
                    z = true;
                }
            }
        }
        if (this.F == null || !z) {
            return;
        }
        O0();
        this.F.f();
    }

    public final void X0(boolean z) {
        ah1 ah1Var;
        if (this.t0) {
            return;
        }
        ArrayList arrayList = this.p0;
        if (z) {
            this.P = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                ul.V3(frameLayout, true, 0.3f, true, true);
                this.I.setVisibility(4);
                this.w.setEmptyView(null);
            }
            this.m0.b();
            arrayList.clear();
            this.o0.clear();
            O0();
        }
        this.t0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = qh7.i1(this.f);
        tL_channels_getAdminLog.q = this.x0;
        tL_channels_getAdminLog.limit = 50;
        if (z || arrayList.isEmpty()) {
            tL_channels_getAdminLog.max_id = 0L;
        } else {
            tL_channels_getAdminLog.max_id = this.P;
        }
        tL_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
        if (tL_channelAdminLogEventsFilter != null) {
            tL_channels_getAdminLog.flags |= 1;
            tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        if (this.y0 != null) {
            tL_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.y0.m(); i++) {
                tL_channels_getAdminLog.admins.add(qh7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        g1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new hg1(this, (byte) 3));
        if (!z || (ah1Var = this.F) == null) {
            return;
        }
        ah1Var.f();
    }

    public final void Y0() {
        if (this.w == null || this.p0.isEmpty()) {
            return;
        }
        this.y.g1(this.q0.size() - 1, (-100000) - this.w.getPaddingTop());
    }

    public final void Z0() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = qh7.i1(this.f);
        tL_channels_getAdminLog.q = this.x0;
        tL_channels_getAdminLog.limit = 10;
        tL_channels_getAdminLog.max_id = 0L;
        tL_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
        if (tL_channelAdminLogEventsFilter != null) {
            tL_channels_getAdminLog.flags |= 1;
            tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        byte b = 0;
        if (this.y0 != null) {
            tL_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.y0.m(); i++) {
                tL_channels_getAdminLog.admins.add(qh7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new hg1(this, b));
    }

    public final void a1(boolean z) {
        xu xuVar = this.w;
        if (xuVar == null || this.y == null || xuVar.getChildCount() <= 0) {
            return;
        }
        int i = z ? ConnectionsManager.DEFAULT_DATACENTER_ID : TLObject.FLAG_31;
        View view = null;
        int i2 = -1;
        for (int i3 = 0; i3 < this.w.getChildCount(); i3++) {
            View childAt = this.w.getChildAt(i3);
            this.w.getClass();
            int S = RecyclerView.S(childAt);
            if (S >= 0) {
                int top = childAt.getTop();
                if (z) {
                    if (top >= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = S;
                } else {
                    if (top <= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = S;
                }
            }
        }
        if (view != null) {
            this.N0 = view instanceof qd2 ? ((qd2) view).getMessageObject().T : view instanceof km1 ? ((km1) view).getMessageObject().T : 0L;
            this.O0 = i2;
            this.P0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.vj));
        hashSet.add(Integer.valueOf(svb.uj));
        hashSet.add(Integer.valueOf(svb.wf));
        hashSet.add(Integer.valueOf(svb.vf));
        hashSet.add(Integer.valueOf(svb.Gc));
        hashSet.add(Integer.valueOf(svb.hf));
        hashSet.add(Integer.valueOf(svb.Ic));
        hashSet.add(Integer.valueOf(svb.Hc));
        hashSet.add(Integer.valueOf(svb.kf));
        hashSet.add(Integer.valueOf(svb.jf));
        hashSet.add(Integer.valueOf(svb.md));
        hashSet.add(Integer.valueOf(svb.af));
        hashSet.add(Integer.valueOf(svb.ld));
        hashSet.add(Integer.valueOf(svb.Ze));
        hashSet.add(Integer.valueOf(svb.Hb));
        hashSet.add(Integer.valueOf(svb.Fc));
        hashSet.add(Integer.valueOf(svb.Gb));
        hashSet.add(Integer.valueOf(svb.Ec));
        hashSet.add(Integer.valueOf(svb.Rb));
        hashSet.add(Integer.valueOf(svb.Ld));
        hashSet.add(Integer.valueOf(svb.Be));
        hashSet.add(Integer.valueOf(svb.Cc));
        hashSet.add(Integer.valueOf(svb.Ae));
        hashSet.add(Integer.valueOf(svb.Bc));
        hashSet.add(Integer.valueOf(svb.ze));
        hashSet.add(Integer.valueOf(svb.Ac));
        hashSet.add(Integer.valueOf(svb.ye));
        hashSet.add(Integer.valueOf(svb.zc));
        hashSet.add(Integer.valueOf(svb.xe));
        hashSet.add(Integer.valueOf(svb.yc));
        hashSet.add(Integer.valueOf(svb.we));
        hashSet.add(Integer.valueOf(svb.xc));
        hashSet.add(Integer.valueOf(svb.ve));
        hashSet.add(Integer.valueOf(svb.wc));
        hashSet.add(Integer.valueOf(svb.ue));
        hashSet.add(Integer.valueOf(svb.vc));
        hashSet.add(Integer.valueOf(svb.te));
        hashSet.add(Integer.valueOf(svb.uc));
        hashSet.add(Integer.valueOf(svb.se));
        hashSet.add(Integer.valueOf(svb.tc));
        hashSet.add(Integer.valueOf(svb.re));
        hashSet.add(Integer.valueOf(svb.sc));
        hashSet.add(Integer.valueOf(svb.qe));
        hashSet.add(Integer.valueOf(svb.rc));
        hashSet.add(Integer.valueOf(svb.pe));
        hashSet.add(Integer.valueOf(svb.qc));
        hashSet.add(Integer.valueOf(svb.me));
        hashSet.add(Integer.valueOf(svb.oe));
        hashSet.add(Integer.valueOf(svb.ne));
        hashSet.add(Integer.valueOf(svb.le));
        hashSet.add(Integer.valueOf(svb.mc));
        hashSet.add(Integer.valueOf(svb.ke));
        hashSet.add(Integer.valueOf(svb.lc));
        hashSet.add(Integer.valueOf(svb.je));
        hashSet.add(Integer.valueOf(svb.kc));
        hashSet.add(Integer.valueOf(svb.ie));
        hashSet.add(Integer.valueOf(svb.cc));
        hashSet.add(Integer.valueOf(svb.ge));
        hashSet.add(Integer.valueOf(svb.ec));
        hashSet.add(Integer.valueOf(svb.fe));
        hashSet.add(Integer.valueOf(svb.jc));
        hashSet.add(Integer.valueOf(svb.ee));
        hashSet.add(Integer.valueOf(svb.be));
        hashSet.add(Integer.valueOf(svb.ic));
        hashSet.add(Integer.valueOf(svb.ae));
        hashSet.add(Integer.valueOf(svb.hc));
        hashSet.add(Integer.valueOf(svb.Zd));
        hashSet.add(Integer.valueOf(svb.Yd));
        hashSet.add(Integer.valueOf(svb.Yb));
        hashSet.add(Integer.valueOf(svb.Ud));
        hashSet.add(Integer.valueOf(svb.Xb));
        hashSet.add(Integer.valueOf(svb.Td));
        hashSet.add(Integer.valueOf(svb.Sd));
        hashSet.add(Integer.valueOf(svb.Wb));
        hashSet.add(Integer.valueOf(svb.Rd));
        hashSet.add(Integer.valueOf(svb.Vb));
        hashSet.add(Integer.valueOf(svb.Qd));
        hashSet.add(Integer.valueOf(svb.Ub));
        hashSet.add(Integer.valueOf(svb.Pd));
        hashSet.add(Integer.valueOf(svb.Od));
        hashSet.add(Integer.valueOf(svb.Md));
        hashSet.add(Integer.valueOf(svb.Id));
        hashSet.add(Integer.valueOf(svb.Qb));
        hashSet.add(Integer.valueOf(svb.Hd));
        hashSet.add(Integer.valueOf(svb.Pb));
        hashSet.add(Integer.valueOf(svb.Fd));
        hashSet.add(Integer.valueOf(svb.Ed));
        hashSet.add(Integer.valueOf(svb.Dd));
        hashSet.add(Integer.valueOf(svb.Cd));
        hashSet.add(Integer.valueOf(svb.Ob));
        hashSet.add(Integer.valueOf(svb.Bd));
        hashSet.add(Integer.valueOf(svb.Ad));
        hashSet.add(Integer.valueOf(svb.zd));
        hashSet.add(Integer.valueOf(svb.xd));
        hashSet.add(Integer.valueOf(svb.wd));
        hashSet.add(Integer.valueOf(svb.qa));
        hashSet.add(Integer.valueOf(svb.r7));
        hashSet.add(Integer.valueOf(svb.zb));
        hashSet.add(Integer.valueOf(svb.vd));
        hashSet.add(Integer.valueOf(svb.ud));
        hashSet.add(Integer.valueOf(svb.Nb));
        hashSet.add(Integer.valueOf(svb.Mb));
        hashSet.add(Integer.valueOf(svb.td));
        hashSet.add(Integer.valueOf(svb.sd));
        hashSet.add(Integer.valueOf(svb.rd));
        hashSet.add(Integer.valueOf(svb.Lb));
        hashSet.add(Integer.valueOf(svb.Kb));
        hashSet.add(Integer.valueOf(svb.qd));
        hashSet.add(Integer.valueOf(svb.pd));
        hashSet.add(Integer.valueOf(svb.od));
        hashSet.add(Integer.valueOf(svb.Jb));
        hashSet.add(Integer.valueOf(svb.Ib));
        hashSet.add(Integer.valueOf(svb.jd));
        hashSet.add(Integer.valueOf(svb.Db));
        hashSet.add(Integer.valueOf(svb.Cb));
        hashSet.add(Integer.valueOf(svb.Bb));
        hashSet.add(Integer.valueOf(svb.Ab));
        hashSet.add(Integer.valueOf(svb.Yc));
        hashSet.add(Integer.valueOf(svb.Xc));
        hashSet.add(Integer.valueOf(svb.Wc));
        hashSet.add(Integer.valueOf(svb.Vc));
        hashSet.add(Integer.valueOf(svb.dd));
        hashSet.add(Integer.valueOf(svb.cd));
        hashSet.add(Integer.valueOf(svb.bd));
        hashSet.add(Integer.valueOf(svb.ad));
        hashSet.add(Integer.valueOf(svb.sb));
        hashSet.add(Integer.valueOf(svb.wb));
        hashSet.add(Integer.valueOf(svb.vb));
        hashSet.add(Integer.valueOf(svb.ub));
        hashSet.add(Integer.valueOf(svb.rb));
        hashSet.add(Integer.valueOf(svb.tb));
        hashSet.add(Integer.valueOf(svb.ta));
        hashSet.add(Integer.valueOf(svb.Uc));
        hashSet.add(Integer.valueOf(svb.ra));
        hashSet.add(Integer.valueOf(svb.o8));
        hashSet.add(Integer.valueOf(svb.n8));
        hashSet.add(Integer.valueOf(svb.m8));
        hashSet.add(Integer.valueOf(svb.l8));
        hashSet.add(Integer.valueOf(svb.k8));
        hashSet.add(Integer.valueOf(svb.j8));
        hashSet.add(Integer.valueOf(svb.i8));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.B8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    public final int b1(k97 k97Var) {
        qd2 qd2Var = this.K0;
        if (qd2Var != null) {
            qd2Var.vd = 0;
            qd2Var.wd = null;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011f A[LOOP:1: B:31:0x0096->B:42:0x011f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(k97 k97Var) {
        int i;
        int i2;
        int indexOf;
        int q0;
        k97 messageObject;
        ArrayList arrayList = this.q0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                ah1 ah1Var = this.F;
                int i3 = ah1Var.f;
                if (K0 >= i3 && K0 < ah1Var.h) {
                    k97 k97Var2 = (k97) arrayList.get(K0 - i3);
                    if (k97Var2.U != 1 && k97Var2.M1() != 0 && !k97Var2.r4()) {
                        i2 = K0 - this.F.f;
                        i = (k97Var2.M1() < k97Var.M1() ? 1 : 0) ^ 1;
                        this.E.b = i;
                        indexOf = arrayList.indexOf(k97Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.E.b = i;
                            }
                            lg1 lg1Var = this.J0;
                            if (lg1Var != null) {
                                ul.r(lg1Var);
                                this.J0 = null;
                            }
                            this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.I0 = k97Var.M1();
                            int indexOf2 = arrayList.indexOf(k97Var) + this.F.f;
                            i1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof qd2) {
                                    k97 messageObject2 = ((qd2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.M1() == k97Var.M1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        b1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-ul.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
                                        int computeVerticalScrollRange = (this.w.computeVerticalScrollRange() - this.w.computeVerticalScrollOffset()) - this.w.computeVerticalScrollExtent();
                                        if (computeVerticalScrollRange < 0) {
                                            computeVerticalScrollRange = 0;
                                        }
                                        if (top > computeVerticalScrollRange) {
                                            top = computeVerticalScrollRange;
                                        }
                                        if (top != 0) {
                                            this.w.A0(0, top, null);
                                            this.w.setOverScrollMode(2);
                                        }
                                    }
                                } else {
                                    if ((childAt instanceof km1) && (messageObject = ((km1) childAt).getMessageObject()) != null && messageObject.M1() == k97Var.M1()) {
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
                                q0 = 0;
                            } else {
                                qd2 qd2Var = this.K0;
                                if (qd2Var == null) {
                                    qd2Var = new qd2(getParentActivity(), this.currentAccount);
                                    this.K0 = qd2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                qd2Var.h6 = chat != null;
                                qd2Var.m6 = se2.T(chat) && chat.megagroup;
                                q0 = this.K0.q0(k97Var, null, false);
                            }
                            int max = Math.max(-ul.M(2.0f), (this.w.getMeasuredHeight() - q0) / 2);
                            b1(k97Var);
                            ch1 ch1Var = this.M0;
                            ch1Var.a = k97Var;
                            ch1Var.e = max;
                            v07 v07Var = this.E;
                            v07Var.b = i;
                            ch1Var.b = indexOf2;
                            ch1Var.d = max;
                            ch1Var.c = false;
                            v07Var.o(indexOf2, max, false, false);
                            return;
                        }
                        return;
                    }
                }
            }
        }
        i = -1;
        i2 = 0;
        this.E.b = i;
        indexOf = arrayList.indexOf(k97Var);
        if (indexOf == -1) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new qd2(context, this.currentAccount));
            }
        }
        this.V = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        svb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!ul.Q1());
        this.actionBar.setBackButtonDrawable(new je0(false));
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 20));
        y92 y92Var = new y92(context, null, false, null);
        this.J = y92Var;
        tt1 tt1Var = y92Var.h;
        if (tt1Var != null) {
            tt1Var.setTextSizePx(ul.M(17.5f));
        }
        tt1 tt1Var2 = y92Var.r;
        if (tt1Var2 != null) {
            tt1Var2.setTextSizePx(ul.M(13.5f));
        }
        y92Var.m0 = true;
        this.J.setOccupyStatusBar(!ul.Q1());
        this.actionBar.addView(this.J, 0, n0f.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new u20(this, b2);
        this.O = a;
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        y92 y92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        y92Var2.setTitle(chat.title);
        this.J.setSubtitle(fg6.M0(2131751032, null));
        this.J.setChatAvatar(chat);
        tg1 tg1Var = new tg1(this, context);
        this.fragmentView = tg1Var;
        this.Y = tg1Var;
        tg1Var.setOccupyStatusBar(!ul.Q1());
        this.Y.P(svb.r0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        tm0 o = c2e.o(this.resourceProvider);
        nm0 nm0Var = this.c;
        aVar.T(nm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, n0f.e(-1, -2, 17));
        this.I.setOnTouchListener(new r8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new m1a(this.M, this.Y, ul.M(12.0f), svb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(R.drawable.large_log_actions);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, n0f.t(54, 54, 17, 16, 20, 16, -4));
        zb zbVar = new zb(context, (byte) 14);
        this.M = zbVar;
        zbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        zb zbVar2 = this.M;
        int i2 = svb.Zc;
        qwb.X(zbVar2, i2, null);
        this.M.setPadding(ul.M(8.0f), ul.M(5.0f), ul.M(8.0f), ul.M(5.0f));
        this.K.addView(this.M, n0f.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, n0f.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        xu xuVar = new xu((byte) 5, context, (Object) this);
        this.w = xuVar;
        xuVar.setOnItemClickListener(new v35(this, (byte) 13));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        xu xuVar2 = this.w;
        ah1 ah1Var = new ah1(this, context);
        this.F = ah1Var;
        xuVar2.setAdapter(ah1Var);
        this.w.setClipToPadding(false);
        xu xuVar3 = this.w;
        int i3 = ul.m;
        int i4 = this.e;
        xuVar3.setPadding(0, ul.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, ul.M(60.0f) + i4 + ul.n);
        xu xuVar4 = this.w;
        ug1 ug1Var = new ug1(this, this.w, this.resourceProvider);
        this.E0 = ug1Var;
        xuVar4.setItemAnimator(ug1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        rs rsVar = new rs(this);
        this.y = rsVar;
        rsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        v07 v07Var = new v07(this.w, this.y);
        this.E = v07Var;
        v07Var.n = new ig1(this);
        v07Var.r = this.M0;
        this.Y.addView(this.w, n0f.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        p02 p02Var = new p02(context);
        this.X = p02Var;
        p02Var.setup(this.b);
        this.X.setFadeZoneTop(ul.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + ul.m);
        this.X.setFadeHeightTop(ul.M(60.0f));
        this.X.setFadeZoneBottom(ul.M(7.0f) + ul.M(44.0f) + ul.M(9.0f) + ul.n);
        this.X.setFadeHeightBottom(ul.M(60.0f));
        this.Y.addView(this.X, n0f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, n0f.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new m1a(this.r, this.Y, ul.M(18.0f), svb.f2));
        this.n.addView(this.r, n0f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(ul.M(28.0f));
        this.s.setProgressColor(svb.x0(null, i2, false));
        this.n.addView(this.s, n0f.e(32, 32, 17));
        km1 km1Var = new km1(context);
        this.N = km1Var;
        km1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, n0f.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        nvb nvbVar = this.resourceProvider;
        mw1 mw1Var = new mw1(context, nvbVar, c2e.b(nvbVar), nm0Var);
        this.H = mw1Var;
        mw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-ul.n);
        this.H.c(4, true, false);
        mw1 mw1Var2 = this.H;
        lm0 c = mw1Var2.n.c(mw1Var2, null, false);
        c.q(mw1Var2.r);
        er8.r(c, ul.M(22.0f), 6.0f);
        mw1Var2.w = c;
        this.Y.addView(this.H, n0f.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: mg1
            public final /* synthetic */ dh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                dh1 dh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (dh1Var.getParentActivity() != null) {
                            lb lbVar = new lb(dh1Var, dh1Var.w0, dh1Var.y0, dh1Var.f.megagroup);
                            lbVar.U0(dh1Var.v0);
                            lbVar.X1 = new ig1(dh1Var);
                            dh1Var.showDialog(lbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dh1Var.getParentActivity());
                        boolean z = dh1Var.f.megagroup;
                        wd wdVar = alertDialog$Builder.a;
                        if (z) {
                            wdVar.U = ul.U2(fg6.M0(2131750935, null));
                        } else {
                            wdVar.U = ul.U2(fg6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        wdVar.S = fg6.M0(2131750933, null);
                        dh1Var.showDialog(wdVar);
                        break;
                    default:
                        if (dh1Var.getParentActivity() != null) {
                            ul.v1(dh1Var.O.getSearchField());
                            dh1Var.showDialog((qy0) xj.o(dh1Var.getParentActivity(), new gg1(dh1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(ul.o());
        qwb.X(this.G, svb.sf, null);
        this.G.setText(fg6.M0(2131745656, null));
        this.G.setPadding(ul.M(24.0f), 0, ul.M(24.0f), 0);
        this.H.getContainer().addView(this.G, n0f.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) { // from class: mg1
            public final /* synthetic */ dh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                dh1 dh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (dh1Var.getParentActivity() != null) {
                            lb lbVar = new lb(dh1Var, dh1Var.w0, dh1Var.y0, dh1Var.f.megagroup);
                            lbVar.U0(dh1Var.v0);
                            lbVar.X1 = new ig1(dh1Var);
                            dh1Var.showDialog(lbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dh1Var.getParentActivity());
                        boolean z = dh1Var.f.megagroup;
                        wd wdVar = alertDialog$Builder.a;
                        if (z) {
                            wdVar.U = ul.U2(fg6.M0(2131750935, null));
                        } else {
                            wdVar.U = ul.U2(fg6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        wdVar.S = fg6.M0(2131750933, null);
                        dh1Var.showDialog(wdVar);
                        break;
                    default:
                        if (dh1Var.getParentActivity() != null) {
                            ul.v1(dh1Var.O.getSearchField());
                            dh1Var.showDialog((qy0) xj.o(dh1Var.getParentActivity(), new gg1(dh1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        };
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b0 = frameLayout3;
        frameLayout3.setWillNotDraw(false);
        this.b0.setVisibility(4);
        this.b0.setFocusable(true);
        this.b0.setFocusableInTouchMode(true);
        this.b0.setClickable(true);
        this.b0.setPadding(0, ul.M(3.0f), 0, 0);
        this.Y.addView(this.b0, n0f.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(R.drawable.msg_calendar);
        qwb.s(this.c0, svb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, n0f.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: mg1
            public final /* synthetic */ dh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                dh1 dh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (dh1Var.getParentActivity() != null) {
                            lb lbVar = new lb(dh1Var, dh1Var.w0, dh1Var.y0, dh1Var.f.megagroup);
                            lbVar.U0(dh1Var.v0);
                            lbVar.X1 = new ig1(dh1Var);
                            dh1Var.showDialog(lbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dh1Var.getParentActivity());
                        boolean z = dh1Var.f.megagroup;
                        wd wdVar = alertDialog$Builder.a;
                        if (z) {
                            wdVar.U = ul.U2(fg6.M0(2131750935, null));
                        } else {
                            wdVar.U = ul.U2(fg6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                        wdVar.S = fg6.M0(2131750933, null);
                        dh1Var.showDialog(wdVar);
                        break;
                    default:
                        if (dh1Var.getParentActivity() != null) {
                            ul.v1(dh1Var.O.getSearchField());
                            dh1Var.showDialog((qy0) xj.o(dh1Var.getParentActivity(), new gg1(dh1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        tta ttaVar = new tta(context);
        this.d0 = ttaVar;
        qwb.W(ttaVar, svb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(ul.o());
        this.b0.addView(this.d0, n0f.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            ul.V3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            ul.V3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        xu xuVar5 = this.w;
        xuVar5.X1 = true;
        xuVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(ul.M(51.0f));
        this.Y.addView(this.x, n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qd2 qd2Var;
        k97 messageObject;
        qd2 qd2Var2;
        k97 messageObject2;
        qd2 qd2Var3;
        k97 messageObject3;
        boolean z;
        if (i == yt7.n4) {
            xu xuVar = this.w;
            if (xuVar != null) {
                xuVar.m1();
                return;
            }
            return;
        }
        if (i != yt7.j2) {
            if (i == yt7.h2 || i == yt7.i2) {
                xu xuVar2 = this.w;
                if (xuVar2 != null) {
                    int childCount = xuVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof qd2) && (messageObject = (qd2Var = (qd2) childAt).getMessageObject()) != null) {
                            if (k97.R4(messageObject.k) || messageObject.J3()) {
                                qd2Var.P3(false, true, false);
                            } else if (messageObject.h4() && !MediaController.z().H(messageObject)) {
                                qd2Var.o0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != yt7.g2) {
                if (i != yt7.E4 || this.fragmentView == null) {
                    return;
                }
                this.Y.P(svb.r0());
                this.r.invalidate();
                zb zbVar = this.M;
                if (zbVar != null) {
                    zbVar.invalidate();
                }
                this.w.m1();
                return;
            }
            Integer num = (Integer) objArr[0];
            xu xuVar3 = this.w;
            if (xuVar3 != null) {
                int childCount2 = xuVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof qd2) && (messageObject2 = (qd2Var2 = (qd2) childAt2).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                        k97 k97Var = MediaController.z().v0;
                        if (k97Var != null) {
                            messageObject2.b0 = k97Var.b0;
                            messageObject2.i0 = k97Var.i0;
                            messageObject2.j0 = k97Var.j0;
                            qd2Var2.U3();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((k97) objArr[0]).h4()) {
            MediaController.z().s0(N0(true), this.f0, this.e0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof qd2) {
                    qd2 qd2Var4 = (qd2) childAt3;
                    k97 messageObject4 = qd2Var4.getMessageObject();
                    if (this.e0 != null && messageObject4.h4() && MediaController.z().H(messageObject4)) {
                        ImageReceiver photoImage = qd2Var4.getPhotoImage();
                        this.e0.setTranslationX(photoImage.L0);
                        this.e0.setTranslationY(qd2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
                        this.fragmentView.invalidate();
                        this.e0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.e0 != null) {
                k97 k97Var2 = MediaController.z().v0;
                if (z) {
                    MediaController.z().m0(true);
                } else {
                    this.e0.setTranslationY((-ul.u) - 100);
                    this.fragmentView.invalidate();
                    if (k97Var2 != null && k97Var2.h4() && (this.W || MediaController.z().I0 != null)) {
                        MediaController.z().m0(false);
                    }
                }
            }
        }
        xu xuVar4 = this.w;
        if (xuVar4 != null) {
            int childCount4 = xuVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof qd2) && (messageObject3 = (qd2Var3 = (qd2) childAt4).getMessageObject()) != null) {
                    if (k97.R4(messageObject3.k) || messageObject3.J3()) {
                        qd2Var3.P3(false, true, false);
                    } else if (messageObject3.h4()) {
                        qd2Var3.o0(null, false);
                        if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.H5();
                            qd2Var3.invalidate();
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

    public final void e1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        qh7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        lx5 lx5Var = new lx5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, se2.T(chat));
        lx5Var.Z1 = new sg1(this);
        lx5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(ul.M(8.0f), ul.M(3.0f), ul.M(8.0f), ul.M(3.0f));
            this.M.setText(ul.U2(fg6.M0(2131747880, null)));
            return;
        }
        if (this.y0 != null || this.w0 != null) {
            this.L.setVisibility(8);
            this.M.setPadding(ul.M(8.0f), ul.M(3.0f), ul.M(8.0f), ul.M(3.0f));
            this.M.setText(ul.U2(fg6.M0(2131747879, null)));
            return;
        }
        this.L.setVisibility(0);
        this.M.setPadding(ul.M(16.0f), ul.M(16.0f), ul.M(16.0f), ul.M(16.0f));
        boolean z = this.f.megagroup;
        zb zbVar = this.M;
        if (z) {
            SpannableStringBuilder U2 = ul.U2(fg6.M0(2131750970, null));
            f1(U2);
            zbVar.setText(U2);
        } else {
            SpannableStringBuilder U22 = ul.U2(fg6.M0(2131750969, null));
            f1(U22);
            zbVar.setText(U22);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.Ee));
        arrayList.add(new swb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G8));
        arrayList.add(new swb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.E8));
        arrayList.add(new swb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.F8));
        arrayList.add(new swb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.A8));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Sb));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Nd));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Tb));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Vd));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Zb));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.Wd));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.ac));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.nc));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.pc));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.oc));
        arrayList.add(new swb(this.w, 0, new Class[]{qd2.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.gf));
        arrayList.add(new swb(this.w, 131072, new Class[]{wg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (rwb) null, svb.xf));
        View view = this.r;
        int i = svb.cd;
        arrayList.add(new swb(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.M, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        return arrayList;
    }

    public final void h1() {
        xu xuVar = this.w;
        if (xuVar == null) {
            return;
        }
        int childCount = xuVar.getChildCount();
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
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                yd2Var.f = y;
                yd2Var.h = backgroundSizeY;
            } else if (childAt instanceof qd2) {
                qd2 qd2Var = (qd2) childAt;
                int top = qd2Var.getTop();
                qd2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = qd2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                qd2Var.B3(i4, measuredHeight2 - i4, (this.Y.getHeightWithKeyboard() - ul.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                k97 messageObject = qd2Var.getMessageObject();
                if (this.e0 != null && messageObject.h4() && MediaController.z().H(messageObject)) {
                    ImageReceiver photoImage = qd2Var.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof km1) {
                km1 km1Var = (km1) childAt;
                km1Var.j0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (km1Var.S()) {
                    km1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof qd2) || (childAt instanceof km1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                ug1 ug1Var = this.E0;
                if ((ug1Var == null || (!ug1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof km1) && ((km1) childAt).getMessageObject().l0) {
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
        ld ldVar = this.e0;
        if (ldVar != null) {
            if (z2) {
                MediaController.z().m0(true);
            } else {
                ldVar.setTranslationY((-ul.u) - 100);
                this.fragmentView.invalidate();
                k97 k97Var = MediaController.z().v0;
                if (k97Var != null && k97Var.h4() && this.W) {
                    MediaController.z().m0(false);
                }
            }
        }
        if (view != null) {
            this.N.h0((view instanceof qd2 ? ((qd2) view).getMessageObject() : ((km1) view).getMessageObject()).k.date, false, true);
        }
        this.Q = false;
        if (!(view3 instanceof qd2) && !(view3 instanceof km1)) {
            z = true;
        }
        this.R = z;
        if (view2 == null) {
            Q0(true);
            this.N.setTranslationY(0.0f);
            return;
        }
        if (view2.getTop() > this.w.getPaddingTop() || this.R) {
            if (view2.getAlpha() != 1.0f) {
                view2.setAlpha(1.0f);
            }
            Q0(!this.R);
        } else {
            if (view2.getAlpha() != 0.0f) {
                view2.setAlpha(0.0f);
            }
            AnimatorSet animatorSet = this.S;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.S = null;
            }
            if (this.N.getTag() == null) {
                this.N.setTag(1);
            }
            if (this.N.getAlpha() != 1.0f) {
                this.N.setAlpha(1.0f);
            }
            this.Q = true;
        }
        int bottom2 = view2.getBottom() - this.w.getPaddingTop();
        if (bottom2 <= this.N.getMeasuredHeight() || bottom2 >= (this.N.getMeasuredHeight() << 1)) {
            this.N.setTranslationY(0.0f);
        } else {
            this.N.setTranslationY(((-r0.getMeasuredHeight()) << 1) + bottom2);
        }
    }

    public final void i1() {
        xu xuVar = this.w;
        if (xuVar != null) {
            int childCount = xuVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof qd2) {
                    qd2 qd2Var = (qd2) childAt;
                    k97 messageObject = qd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            qd2Var.setDrawSelectionBackground(false);
                            qd2Var.j3(false, true);
                            qd2Var.l3(false, false, true);
                        }
                        qd2Var.setHighlighted(this.I0 != Integer.MAX_VALUE && messageObject.M1() == this.I0);
                        if (this.I0 != Integer.MAX_VALUE) {
                            lg1 lg1Var = this.J0;
                            if (lg1Var != null) {
                                ul.r(lg1Var);
                            }
                            lg1 lg1Var2 = new lg1(this, b);
                            this.J0 = lg1Var2;
                            ul.f3(lg1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.x0)) {
                            qd2Var.s3(null);
                        } else {
                            qd2Var.s3(this.x0);
                        }
                        qd2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof km1) {
                    km1 km1Var = (km1) childAt;
                    km1Var.setMessageObject(km1Var.getMessageObject());
                    km1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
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
        yt7.e().b(this, yt7.n4);
        yt7.f(this.currentAccount).b(this, yt7.j2);
        yt7.f(this.currentAccount).b(this, yt7.i2);
        yt7.f(this.currentAccount).b(this, yt7.h2);
        yt7.f(this.currentAccount).b(this, yt7.g2);
        yt7.e().b(this, yt7.E4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = qh7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = yt7.d3;
        byte b = 4;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new hg1(this, b)), this.classGuid);
        setBulletinDelegate(new tz(b));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.e().n(this, yt7.n4);
        yt7.f(this.currentAccount).n(this, yt7.j2);
        yt7.f(this.currentAccount).n(this, yt7.i2);
        yt7.f(this.currentAccount).n(this, yt7.h2);
        yt7.f(this.currentAccount).n(this, yt7.g2);
        yt7.e().n(this, yt7.E4);
        this.z0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bh1 bh1Var = this.Y;
        if (bh1Var != null) {
            b4d b4dVar = bh1Var.w;
            if (b4dVar != null) {
                b4dVar.b(false);
            }
            bh1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        dl4 dl4Var = dl4.f;
        if (dl4Var == null || !dl4Var.a) {
            return;
        }
        dl4 t = dl4.t();
        if (t.a) {
            wc0 wc0Var = (wc0) t.d;
            int i = gd0.G;
            wc0Var.b(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRemoveFromParent() {
        MediaController.z().s0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        bh1 bh1Var = this.Y;
        if (bh1Var != null) {
            b4d b4dVar = bh1Var.w;
            if (b4dVar != null) {
                b4dVar.b(true);
            }
            bh1Var.G = false;
        }
        this.k0 = false;
        L0(false);
        if (this.l0) {
            this.l0 = false;
            ah1 ah1Var = this.F;
            if (ah1Var != null) {
                ah1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(svb.x0(null, svb.Zc, false));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.z0.e();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        if (z) {
            this.z0.d();
        }
    }
}
