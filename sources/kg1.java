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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class kg1 extends e implements kr7 {
    public static int R0 = 10;
    public static final int[] S0 = {or7.T, or7.r, or7.s, or7.C, or7.G0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final yf1 D0;
    public kz6 E;
    public bg1 E0;
    public hg1 F;
    public final ArrayList F0;
    public TextView G;
    public final fl6 G0;
    public uv1 H;
    public wf1 H0;
    public FrameLayout I;
    public int I0;
    public g92 J;
    public sf1 J0;
    public LinearLayout K;
    public yc2 K0;
    public ImageView L;
    public int L0;
    public wb M;
    public final jg1 M0;
    public rl1 N;
    public long N0;
    public r7 O;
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
    public xz1 X;
    public ig1 Y;
    public z77 Z;
    public final h25 a;
    public TLRPC.ChannelParticipant a0;
    public final wl0 b;
    public FrameLayout b0;
    public final wl0 c;
    public ImageView c0;
    public final as3 d;
    public era d0;
    public final int e;
    public yc e0;
    public final TLRPC.Chat f;
    public hx f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final fl6 m0;
    public FrameLayout n;
    public final fl6 n0;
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
    public eu w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public yr y;
    public fl6 y0;
    public final on z0;

    public kg1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new fl6();
        this.n0 = new fl6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new on(S0);
        this.A0 = new HashMap();
        this.D0 = new yf1(this);
        this.F0 = new ArrayList();
        this.G0 = new fl6();
        this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.M0 = new jg1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        j15 j15Var = this.glassEngine;
        j15Var.a = new pf1(this);
        h25 h25Var = new h25();
        this.a = h25Var;
        wl0 wl0Var = new wl0(h25Var, h25Var, h25Var);
        this.b = wl0Var;
        wl0Var.j = j15Var;
        if (Build.VERSION.SDK_INT < 31 || !wja.f()) {
            this.d = null;
            this.e = 0;
            wl0 wl0Var2 = new wl0(h25Var, h25Var, h25Var);
            this.c = wl0Var2;
            wl0Var2.j = this.glassEngine;
        } else {
            as3 as3Var = new as3(false);
            this.d = as3Var;
            this.glassEngine.a(as3Var);
            g25 g25Var = new g25(h25Var);
            g25Var.d = as3Var;
            g25Var.e = -3;
            g25Var.f = h25Var;
            if (mb6.e(262144)) {
                g25 g25Var2 = new g25(h25Var);
                g25Var2.d = as3Var;
                g25Var2.e = -2;
                g25Var2.f = h25Var;
                wl0 wl0Var3 = new wl0(g25Var2, g25Var2, g25Var2);
                this.c = wl0Var3;
                wl0Var3.j = this.glassEngine;
                int M = mb6.e(262144) ? gl.M(8.0f) : gl.M(48.0f);
                wl0Var3.d = M;
                wl0Var3.e = M;
                wl0Var3.k = true;
                this.e = 0;
            } else {
                wl0 wl0Var4 = new wl0(g25Var, g25Var, g25Var);
                this.c = wl0Var4;
                wl0Var4.j = this.glassEngine;
                int M2 = mb6.e(262144) ? gl.M(8.0f) : gl.M(48.0f);
                wl0Var4.d = M2;
                wl0Var4.e = M2;
                this.e = gl.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static zw8 P0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (zn2 zn2Var : (zn2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), zn2.class)) {
            if (zn2Var != null) {
                Drawable drawable = zn2Var.c;
                if (drawable instanceof zw8) {
                    return (zw8) drawable;
                }
            }
        }
        return null;
    }

    public static void d1(int i, z77 z77Var) {
        if (z77Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = z77Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = z77Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            z77Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = ue6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        z77Var.h5();
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = gl.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            jl1.j();
            spannableStringBuilder.setSpan(jl1.g(gl.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final z77 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        z77 z77Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            if (i >= arrayList2.size()) {
                z77Var = null;
                break;
            }
            z77Var = (z77) arrayList2.get(i);
            if (z77Var != null && z77Var.U == 1 && z77Var.J0 == j) {
                break;
            }
            i++;
        }
        if (z77Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((z77) arrayList.get(0)).k.date;
            } catch (Exception e) {
                zd4.g(e, true);
            }
            z77Var = new z77(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        z77Var.U = 1;
        if (!z2 || arrayList.size() <= 1) {
            z77Var.J0 = -1L;
        } else {
            z77Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z77.D5(ue6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new j00(b2)).distinct().map(new qf1(this, b)).filter(new dh(b2)).limit(4L).toArray())), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            zw8 P0 = P0(z77Var.v);
            if (P0 == null) {
                P0 = new zw8(ue6.M0(z ? 2131750993 : 2131750992, null));
                Typeface o = gl.o();
                gn gnVar = P0.a;
                gnVar.x(o);
                gnVar.w(gl.M(10.0f));
                if (P0.c != -1) {
                    P0.c = -1;
                    P0.invalidateSelf();
                }
                P0.a(503316480);
            } else {
                P0.a.t(ue6.M0(z ? 2131750993 : 2131750992, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), gl.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new zn2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        z77Var.v = spannableStringBuilder;
        z77 z77Var2 = arrayList.size() > 0 ? (z77) m00.g(1, arrayList) : null;
        if (z77Var2 != null) {
            long j3 = z77Var2.T;
            fl6 fl6Var = this.G0;
            if (!fl6Var.d(j3)) {
                long j4 = z77Var2.T;
                int i2 = R0;
                R0 = i2 + 1;
                fl6Var.k(j4, Integer.valueOf(i2));
            }
            z77Var.m1 = ((Integer) fl6Var.f(z77Var2.T)).intValue();
        }
        return z77Var;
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
        if (!chat.megagroup || this.v0 == null || !ae2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.v0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.v0.get(i);
            if (z77.B1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void K0(z77 z77Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ue6.M0(R.string.AppName, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
        if (z77Var.D == 3) {
            hdVar.U = ue6.M0(2131747896, null);
        } else {
            hdVar.U = ue6.a0(null, null, 2131747923, z77Var.F0().mime_type);
        }
        showDialog(hdVar);
    }

    public final void L0(boolean z) {
        yr yrVar = this.y;
        if (yrVar == null || this.k0) {
            return;
        }
        int K0 = yrVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.F.getClass();
            if (K0 > (z ? 4 : 1) || this.t0 || this.s0) {
                return;
            }
            X0(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (nv6.d0(r1.currentAccount).D0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (nv6.d0(r1.currentAccount).O.containsKey(r10.short_name) == false) goto L89;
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
        kg1 kg1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        z77 messageObject = view instanceof yc2 ? ((yc2) view).getMessageObject() : view instanceof rl1 ? ((rl1) view).getMessageObject() : null;
        if (messageObject == null) {
            return false;
        }
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = messageObject.L1;
        int i = messageObject.D;
        if (i != 6) {
            if (i == 10 || i == 11 || i == 16) {
                num = 5;
                num2 = 10;
                if (messageObject.e1() != 0) {
                    c = 1;
                }
            } else {
                if (z77.Q4(messageObject.k)) {
                    num = 5;
                } else if (messageObject.s4() || messageObject.J2()) {
                    num = 5;
                    TLRPC.InputStickerSet j1 = z77.j1(messageObject.k);
                    if (j1 instanceof TLRPC.TL_inputStickerSetID) {
                        num2 = 10;
                    } else {
                        num2 = 10;
                        if (j1 instanceof TLRPC.TL_inputStickerSetShortName) {
                        }
                        c = 2;
                    }
                } else {
                    if (messageObject.g4()) {
                        if (messageObject.g4()) {
                            boolean z2 = r11.a;
                        }
                        if (messageObject.D != 12) {
                            num = 5;
                            num2 = 10;
                            c = '\b';
                        } else {
                            num = 5;
                            num2 = 10;
                            if (messageObject.F3()) {
                                c = 3;
                            }
                            c = 2;
                        }
                    }
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.F0() != null || messageObject.I3() || z77.K4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            ud4 fileLoader = kg1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (ud4.O(message2, false, true).exists()) {
                                z = true;
                            }
                        }
                        if (z) {
                            if (messageObject.F0() != null && (str = messageObject.F0().mime_type) != null) {
                                if (messageObject.I0().toLowerCase().endsWith("attheme")) {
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
            kg1Var.Z = messageObject;
            if (kg1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            z77 z77Var = messageObject;
            TLRPC.Chat chat = kg1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        cw5 cw5Var = new cw5(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().N0(chat.id), null, this, chat.id, false, ae2.V(chat));
                        cw5Var.a2 = false;
                        cw5Var.show();
                        return true;
                    }
                }
                kg1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != kg1Var.getMessagesController().M3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof rl1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = kg1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(kg1Var.getThemedColor(etb.xj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, gl.M(10.0f), gl.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) ue6.M0(2131750952, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) ue6.M0(2131752484, null));
                        spannableStringBuilder.setSpan(new m31(kg1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        h31 I = p31.b0(kg1Var).I(R.raw.msg_antispam, ue6.M0(2131752427, null), gl.H2(ue6.M0(2131752428, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    m00.s(null, 2131745933, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            z77 z77Var2 = kg1Var.Z;
            if (z77Var2.D == 0 || z77Var2.z != null) {
                m00.t(null, 2131751724, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = kg1Var.Z.L1;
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
                            showDialog(new u9b(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        mg5 mg5Var = new mg5(chat.id, 0);
                        TLRPC.ChatFull N0 = kg1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            mg5Var.j0(N0);
                            kg1Var.presentFragment(mg5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && ae2.y(13, chat)) {
                        bk2 bk2Var = new bk2(kg1Var.getParentActivity(), chat);
                        bk2Var.r1 = new uf1(kg1Var);
                        kg1Var.showDialog(bk2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = kg1Var.Z.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && z77.M3(messageMedia.webpage.document)) {
                    m00.t(null, 2131745645, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    m00.s(null, 2131754202, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(ue6.M0(2131745646, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(ue6.M0(2131745174, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        m00.s(null, 2131754200, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(ue6.M0(2131745646, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(ue6.M0(2131745174, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        m00.t(null, 2131745644, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(ue6.M0(2131745646, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(ue6.M0(2131745174, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = kg1Var.Z.k;
                        if (z77.n1(message3) == null || !z77.E3(z77.n1(message3).document)) {
                            arrayList.add(ue6.M0(2131754362, null));
                        } else {
                            arrayList.add(ue6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = kg1Var.Z.k.media.user_id;
                        TLRPC.User X12 = j != 0 ? fg7.s1(kg1Var.currentAccount).X1(Long.valueOf(j)) : null;
                        if (X12 != null && X12.id != dgc.h(kg1Var.currentAccount).e() && pw2.r(kg1Var.currentAccount).g0.get(Long.valueOf(X12.id)) == null) {
                            m00.s(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(kg1Var.Z.k.media.phone_number)) {
                            m00.t(null, 2131751724, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(ue6.M0(2131752607, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (z77.K4(kg1Var.Z.k)) {
                m00.t(null, 2131745644, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(ue6.M0(2131745174, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (kg1Var.Z.I3()) {
                    m00.t(null, 2131745626, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(ue6.M0(2131745174, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (kg1Var.Z.F0() != null) {
                        if (z77.M3(kg1Var.Z.F0())) {
                            str2 = null;
                            m00.t(null, 2131745645, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        m00.t(str2, 2131745646, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(ue6.M0(2131745174, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        m00.t(null, 2131745644, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            rf1 rf1Var = new rf1(kg1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (ae2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = z77Var.k) != null && message.from_id != null && (X1 = kg1Var.getMessagesController().X1(Long.valueOf(kg1Var.Z.k.from_id.user_id))) != null && !rgc.D(X1)) {
                    kg1Var.getMessagesController().K0(chat, X1, new tu0(kg1Var, arrayList, arrayList3, arrayList2, rf1Var, (byte) 2));
                    return true;
                }
            }
            rf1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        kg1Var.Z = messageObject;
        if (kg1Var.getParentActivity() != null) {
        }
    }

    public final TextureView N0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            yc ycVar = new yc((byte) 7, (Context) getParentActivity(), (Object) this);
            this.e0 = ycVar;
            ycVar.setOutlineProvider(new xi((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            hx hxVar = new hx(getParentActivity());
            this.f0 = hxVar;
            hxVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, vxe.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, vxe.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            ig1 ig1Var = this.Y;
            yc ycVar2 = this.e0;
            int i = gl.u;
            ig1Var.addView(ycVar2, 1, new FrameLayout.LayoutParams(i, i));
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
            z77 z77Var = (z77) arrayList4.get(i);
            long j = (z77Var == null || (tL_channelAdminLogEvent2 = z77Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (z77Var.m1 <= 0) {
                int i2 = R0;
                R0 = i2 + 1;
                z77Var.m1 = i2;
            }
            int i3 = i + 1;
            z77 z77Var2 = i3 < arrayList4.size() ? (z77) arrayList4.get(i3) : null;
            long j2 = (z77Var2 == null || (tL_channelAdminLogEvent = z77Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(z77Var);
            } else {
                arrayList2.add(z77Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = z77Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((z77) arrayList3.get(size2)).U == 1; size2--) {
                    arrayList6.add((z77) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    z77 z77Var3 = (z77) m00.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.x0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(z77Var3.T);
                    HashSet hashSet = this.r0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            d1(0, (z77) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        d1(arrayList3.size() - 1, z77Var3);
                        arrayList2.add(z77Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = z77Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        z77Var3.M1 = true;
                        this.F.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.F.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = z77Var.T;
                    z77 I0 = I0(j3, z77Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(I0);
                }
                if (!arrayList6.isEmpty()) {
                    z77 z77Var4 = (z77) m00.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(I0(z77Var4.T, z77Var4.L1.user_id, arrayList6, true, false));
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
            this.S.addListener(new n81((Object) this, (byte) 4));
            this.S.setStartDelay(500L);
            this.S.start();
        }
    }

    public final void R0(int i) {
        as3 as3Var;
        if (Build.VERSION.SDK_INT < 31 || (as3Var = this.d) == null) {
            return;
        }
        if (bzd.a(i, 4)) {
            t15 e = this.glassEngine.e();
            e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
            as3Var.h(e);
        }
        ig1 ig1Var = this.Y;
        Objects.requireNonNull(ig1Var);
        as3Var.e(new xr0(ig1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [org.telegram.tgnet.TLRPC$ChannelParticipant, z77] */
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
        wf1 wf1Var = this.H0;
        if (wf1Var != null) {
            wf1Var.dismiss();
        }
        z77 z77Var = this.Z;
        if (z77Var != null) {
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
                    String str = z77Var.k.attachPath;
                    if (str != null && str.length() > 0 && !pp1.t(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        ud4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.Z.k;
                        fileLoader.getClass();
                        str = ud4.O(message, false, true).toString();
                    }
                    int i2 = this.Z.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || r11.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.Z = null;
                            this.a0 = null;
                            return;
                        }
                        MediaController.g0(str, getParentActivity(), this.Z.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = z77Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.Z.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        ud4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.Z.k;
                        fileLoader2.getClass();
                        File O = ud4.O(message2, false, true);
                        if (O.exists()) {
                            file = O;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            yr yrVar = this.y;
                            if (yrVar != null) {
                                if (yrVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.i0 = K0;
                                    eb9 eb9Var = (eb9) this.w.L(K0);
                                    if (eb9Var != null) {
                                        this.j0 = eb9Var.a.getTop();
                                    } else {
                                        this.i0 = -1;
                                    }
                                } else {
                                    this.i0 = -1;
                                }
                            }
                            dtb u = etb.u(file, this.Z.I0(), null, true);
                            if (u != null) {
                                presentFragment(new uvb(u));
                            } else {
                                this.i0 = -1;
                                if (getParentActivity() == null) {
                                    this.Z = null;
                                    this.a0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M02 = ue6.M0(R.string.AppName, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M02;
                                hdVar.U = ue6.M0(2131748946, null);
                                alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                                showDialog(hdVar);
                            }
                        } else if (ue6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M03 = ue6.M0(R.string.AppName, null);
                            hd hdVar2 = alertDialog$Builder2.a;
                            hdVar2.S = M03;
                            hdVar2.U = ue6.M0(2131748947, null);
                            alertDialog$Builder2.j(ue6.M0(2131747545, null), null);
                            showDialog(hdVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = z77Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !pp1.t(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        ud4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.Z.k;
                        fileLoader3.getClass();
                        str3 = ud4.O(message3, false, true).toString();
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, ue6.M0(2131745174, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new u9b(getParentActivity(), this, z77.j1(this.Z.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !r11.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String C = ud4.C(this.Z.F0());
                                if (TextUtils.isEmpty(C)) {
                                    C = this.Z.S0();
                                }
                                String str4 = C;
                                String str5 = this.Z.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !pp1.t(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    ud4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.Z.k;
                                    fileLoader4.getClass();
                                    str5 = ud4.O(message4, false, true).toString();
                                }
                                MediaController.g0(str5, getParentActivity(), this.Z.I3() ? 3 : 2, str4, this.Z.F0() != null ? this.Z.F0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            break;
                        case 11:
                            fg7.s1(this.currentAccount).E4(this.Z, z77Var.F0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.Z.k.media.user_id);
                                    bundle.putString("phone", this.Z.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new fv2(bundle));
                                    break;
                                case 16:
                                    gl.g(z77Var.k.media.phone_number);
                                    p31.b0(this).i(ue6.M0(2131747009, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.Z.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.a0 != null) {
                                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(bh3.n(this.a0.peer)));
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
                                                getMessagesController().a5(chat.id, X12, null, this.a0.banned_rights, true, getFragmentForAlert(1), new l31(this, X12, (byte) 18));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            TLRPC.TL_channels_reportAntiSpamFalsePositive tL_channels_reportAntiSpamFalsePositive = new TLRPC.TL_channels_reportAntiSpamFalsePositive();
                                            tL_channels_reportAntiSpamFalsePositive.channel = getMessagesController().h1(chat.id);
                                            tL_channels_reportAntiSpamFalsePositive.msg_id = this.Z.L1();
                                            getConnectionsManager().sendRequest(tL_channels_reportAntiSpamFalsePositive, new of1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().c0(chat.id, getMessagesController().m1(this.Z.k.from_id), false, new sf1(this, b));
                                            if ((this.Z.k.from_id instanceof TLRPC.TL_peerUser) && p31.a(this) && (X1 = getMessagesController().X1(Long.valueOf(this.Z.k.from_id.user_id))) != null) {
                                                p31.D(this, X1, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = z77Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !pp1.t(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        ud4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.Z.k;
                        fileLoader5.getClass();
                        str6 = ud4.O(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || r11.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.Z = null;
                        this.a0 = null;
                        return;
                    }
                    MediaController.g0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long Z0 = z77Var.Z0();
                if (0 != Z0) {
                    if (Z0 > 0) {
                        TLRPC.User X13 = fg7.s1(this.currentAccount).X1(Long.valueOf(Z0));
                        if (X13 != null) {
                            spannableStringBuilder.append((CharSequence) pw2.m(0, X13.first_name, X13.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (Z0 < 0 && (M0 = fg7.s1(this.currentAccount).M0(Long.valueOf(-Z0))) != null) {
                        spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(z77Var.v)) {
                    spannableStringBuilder.append((CharSequence) z77Var.k.message);
                } else {
                    spannableStringBuilder.append(z77Var.v);
                }
                gl.g(spannableStringBuilder);
                p31.b0(this).i(ue6.M0(2131748332, null)).j();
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(gl.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        cub.h(etb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(getParentActivity(), getResourceProvider()), vxe.o(-1, 8));
            } else {
                a8 a8Var = new a8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                a8Var.setMinimumWidth(gl.M(200.0f));
                a8Var.j((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    a8Var.d(getThemedColor(etb.q7), getThemedColor(etb.p7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8Var.setOnClickListener(new hf((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        vf1 vf1Var = new vf1(this, this.Y.getContext(), (byte) 0);
        vf1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, vxe.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        vf1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        wf1 wf1Var = new wf1(this, vf1Var);
        this.H0 = wf1Var;
        wf1Var.e = true;
        wf1Var.c = (short) 220;
        wf1Var.setOutsideTouchable(true);
        this.H0.setClippingEnabled(true);
        this.H0.setAnimationStyle(R.style.PopupContextAnimation);
        this.H0.setFocusable(true);
        vf1Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
        this.H0.setInputMethodMode(2);
        this.H0.setSoftInputMode(48);
        this.H0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - vf1Var.getMeasuredWidth()) + rect.left) - gl.M(28.0f);
        if (left < gl.M(6.0f)) {
            left = gl.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - gl.M(6.0f)) - vf1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - gl.M(6.0f)) - vf1Var.getMeasuredWidth();
        }
        if (gl.P1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.Y.getHeight();
        int M = gl.M(48.0f) + vf1Var.getMeasuredHeight();
        int Q = this.Y.Q();
        if (Q > gl.M(20.0f)) {
            height += Q;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > gl.M(240.0f)) {
                i += gl.M(240.0f) - M;
            }
            if (i < this.w.getY() + gl.M(24.0f)) {
                i = (int) (this.w.getY() + gl.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - gl.M(8.0f)) {
                    i = i3 - gl.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : gl.m;
        }
        vf1Var.setMaxHeight(height - i);
        this.H0.showAtLocation(this.w, 51, left, i);
        this.H0.b();
    }

    public final void U0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().j4(tL_channels_channelParticipants.users, false);
            getMessagesController().c4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                xf1 xf1Var = new xf1();
                xf1Var.user_id = getMessagesController().M3;
                xf1Var.peer = getMessagesController().y1(xf1Var.user_id);
                long j = getMessagesController().M3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new of1(this, (byte) 1));
                }
                this.v0.add(0, xf1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof ib) {
                ((ib) dialog).U0(this.v0);
            }
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        z77 z77Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        fg7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        fg7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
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
            fl6 fl6Var = this.m0;
            if (fl6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                z77 z77Var2 = new z77(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (z77Var2.U >= 0) {
                    fl6Var.k(tL_channelAdminLogEvent.id, z77Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            z77 z77Var3 = (z77) arrayList.get(size);
            if (z77Var3 != null && z77Var3.U != 0 && z77Var3.L1() >= 0) {
                this.n0.k(z77Var3.L1(), z77Var3);
            }
            if (z77Var3 != null && (message = z77Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            z77Var = null;
                            break;
                        }
                        if (size != i3) {
                            z77Var = (z77) arrayList.get(i3);
                            if (z77Var.U != 1 && z77Var.L1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (z77Var != null) {
                        z77Var3.C = z77Var;
                    }
                }
                arrayList2.add(z77Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            nv6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new sf1(this, b), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        gl.U3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        hg1 hg1Var = this.F;
        if (hg1Var != null) {
            hg1Var.f();
        }
        r7 r7Var = this.O;
        if (r7Var != null) {
            if (this.q0.isEmpty() && TextUtils.isEmpty(this.x0)) {
                i = 8;
            }
            r7Var.setVisibility(i);
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.u0 = false;
        this.E0.N = false;
        a1(false);
        fg7.s1(this.currentAccount).j4(tL_channels_adminLogResults.users, false);
        fg7.s1(this.currentAccount).c4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            fl6 fl6Var = this.m0;
            if (fl6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                z77 z77Var = new z77(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (z77Var.U >= 0 && (((tL_channelAdminLogEvent = z77Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !fl6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, z77Var);
                    fl6Var.k(tL_channelAdminLogEvent2.id, z77Var);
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
        hg1 hg1Var;
        if (this.t0) {
            return;
        }
        ArrayList arrayList = this.p0;
        if (z) {
            this.P = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                gl.U3(frameLayout, true, 0.3f, true, true);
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
        tL_channels_getAdminLog.channel = fg7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(fg7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        g1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new of1(this, (byte) 3));
        if (!z || (hg1Var = this.F) == null) {
            return;
        }
        hg1Var.f();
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
        tL_channels_getAdminLog.channel = fg7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(fg7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new of1(this, b));
    }

    public final void a1(boolean z) {
        eu euVar = this.w;
        if (euVar == null || this.y == null || euVar.getChildCount() <= 0) {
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
            this.N0 = view instanceof yc2 ? ((yc2) view).getMessageObject().T : view instanceof rl1 ? ((rl1) view).getMessageObject().T : 0L;
            this.O0 = i2;
            this.P0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.yj));
        hashSet.add(Integer.valueOf(etb.xj));
        hashSet.add(Integer.valueOf(etb.wj));
        hashSet.add(Integer.valueOf(etb.wf));
        hashSet.add(Integer.valueOf(etb.vf));
        hashSet.add(Integer.valueOf(etb.Gc));
        hashSet.add(Integer.valueOf(etb.hf));
        hashSet.add(Integer.valueOf(etb.Ic));
        hashSet.add(Integer.valueOf(etb.Hc));
        hashSet.add(Integer.valueOf(etb.kf));
        hashSet.add(Integer.valueOf(etb.jf));
        hashSet.add(Integer.valueOf(etb.md));
        hashSet.add(Integer.valueOf(etb.af));
        hashSet.add(Integer.valueOf(etb.ld));
        hashSet.add(Integer.valueOf(etb.Ze));
        hashSet.add(Integer.valueOf(etb.Hb));
        hashSet.add(Integer.valueOf(etb.Fc));
        hashSet.add(Integer.valueOf(etb.Gb));
        hashSet.add(Integer.valueOf(etb.Ec));
        hashSet.add(Integer.valueOf(etb.Rb));
        hashSet.add(Integer.valueOf(etb.Ld));
        hashSet.add(Integer.valueOf(etb.Be));
        hashSet.add(Integer.valueOf(etb.Cc));
        hashSet.add(Integer.valueOf(etb.Ae));
        hashSet.add(Integer.valueOf(etb.Bc));
        hashSet.add(Integer.valueOf(etb.ze));
        hashSet.add(Integer.valueOf(etb.Ac));
        hashSet.add(Integer.valueOf(etb.ye));
        hashSet.add(Integer.valueOf(etb.zc));
        hashSet.add(Integer.valueOf(etb.xe));
        hashSet.add(Integer.valueOf(etb.yc));
        hashSet.add(Integer.valueOf(etb.we));
        hashSet.add(Integer.valueOf(etb.xc));
        hashSet.add(Integer.valueOf(etb.ve));
        hashSet.add(Integer.valueOf(etb.wc));
        hashSet.add(Integer.valueOf(etb.ue));
        hashSet.add(Integer.valueOf(etb.vc));
        hashSet.add(Integer.valueOf(etb.te));
        hashSet.add(Integer.valueOf(etb.uc));
        hashSet.add(Integer.valueOf(etb.se));
        hashSet.add(Integer.valueOf(etb.tc));
        hashSet.add(Integer.valueOf(etb.re));
        hashSet.add(Integer.valueOf(etb.sc));
        hashSet.add(Integer.valueOf(etb.qe));
        hashSet.add(Integer.valueOf(etb.rc));
        hashSet.add(Integer.valueOf(etb.pe));
        hashSet.add(Integer.valueOf(etb.qc));
        hashSet.add(Integer.valueOf(etb.me));
        hashSet.add(Integer.valueOf(etb.oe));
        hashSet.add(Integer.valueOf(etb.ne));
        hashSet.add(Integer.valueOf(etb.le));
        hashSet.add(Integer.valueOf(etb.mc));
        hashSet.add(Integer.valueOf(etb.ke));
        hashSet.add(Integer.valueOf(etb.lc));
        hashSet.add(Integer.valueOf(etb.je));
        hashSet.add(Integer.valueOf(etb.kc));
        hashSet.add(Integer.valueOf(etb.ie));
        hashSet.add(Integer.valueOf(etb.cc));
        hashSet.add(Integer.valueOf(etb.ge));
        hashSet.add(Integer.valueOf(etb.ec));
        hashSet.add(Integer.valueOf(etb.fe));
        hashSet.add(Integer.valueOf(etb.jc));
        hashSet.add(Integer.valueOf(etb.ee));
        hashSet.add(Integer.valueOf(etb.be));
        hashSet.add(Integer.valueOf(etb.ic));
        hashSet.add(Integer.valueOf(etb.ae));
        hashSet.add(Integer.valueOf(etb.hc));
        hashSet.add(Integer.valueOf(etb.Zd));
        hashSet.add(Integer.valueOf(etb.Yd));
        hashSet.add(Integer.valueOf(etb.Yb));
        hashSet.add(Integer.valueOf(etb.Ud));
        hashSet.add(Integer.valueOf(etb.Xb));
        hashSet.add(Integer.valueOf(etb.Td));
        hashSet.add(Integer.valueOf(etb.Sd));
        hashSet.add(Integer.valueOf(etb.Wb));
        hashSet.add(Integer.valueOf(etb.Rd));
        hashSet.add(Integer.valueOf(etb.Vb));
        hashSet.add(Integer.valueOf(etb.Qd));
        hashSet.add(Integer.valueOf(etb.Ub));
        hashSet.add(Integer.valueOf(etb.Pd));
        hashSet.add(Integer.valueOf(etb.Od));
        hashSet.add(Integer.valueOf(etb.Md));
        hashSet.add(Integer.valueOf(etb.Id));
        hashSet.add(Integer.valueOf(etb.Qb));
        hashSet.add(Integer.valueOf(etb.Hd));
        hashSet.add(Integer.valueOf(etb.Pb));
        hashSet.add(Integer.valueOf(etb.Fd));
        hashSet.add(Integer.valueOf(etb.Ed));
        hashSet.add(Integer.valueOf(etb.Dd));
        hashSet.add(Integer.valueOf(etb.Cd));
        hashSet.add(Integer.valueOf(etb.Ob));
        hashSet.add(Integer.valueOf(etb.Bd));
        hashSet.add(Integer.valueOf(etb.Ad));
        hashSet.add(Integer.valueOf(etb.zd));
        hashSet.add(Integer.valueOf(etb.xd));
        hashSet.add(Integer.valueOf(etb.wd));
        hashSet.add(Integer.valueOf(etb.qa));
        hashSet.add(Integer.valueOf(etb.r7));
        hashSet.add(Integer.valueOf(etb.zb));
        hashSet.add(Integer.valueOf(etb.vd));
        hashSet.add(Integer.valueOf(etb.ud));
        hashSet.add(Integer.valueOf(etb.Nb));
        hashSet.add(Integer.valueOf(etb.Mb));
        hashSet.add(Integer.valueOf(etb.td));
        hashSet.add(Integer.valueOf(etb.sd));
        hashSet.add(Integer.valueOf(etb.rd));
        hashSet.add(Integer.valueOf(etb.Lb));
        hashSet.add(Integer.valueOf(etb.Kb));
        hashSet.add(Integer.valueOf(etb.qd));
        hashSet.add(Integer.valueOf(etb.pd));
        hashSet.add(Integer.valueOf(etb.od));
        hashSet.add(Integer.valueOf(etb.Jb));
        hashSet.add(Integer.valueOf(etb.Ib));
        hashSet.add(Integer.valueOf(etb.jd));
        hashSet.add(Integer.valueOf(etb.Db));
        hashSet.add(Integer.valueOf(etb.Cb));
        hashSet.add(Integer.valueOf(etb.Bb));
        hashSet.add(Integer.valueOf(etb.Ab));
        hashSet.add(Integer.valueOf(etb.Yc));
        hashSet.add(Integer.valueOf(etb.Xc));
        hashSet.add(Integer.valueOf(etb.Wc));
        hashSet.add(Integer.valueOf(etb.Vc));
        hashSet.add(Integer.valueOf(etb.dd));
        hashSet.add(Integer.valueOf(etb.cd));
        hashSet.add(Integer.valueOf(etb.bd));
        hashSet.add(Integer.valueOf(etb.ad));
        hashSet.add(Integer.valueOf(etb.sb));
        hashSet.add(Integer.valueOf(etb.wb));
        hashSet.add(Integer.valueOf(etb.vb));
        hashSet.add(Integer.valueOf(etb.ub));
        hashSet.add(Integer.valueOf(etb.rb));
        hashSet.add(Integer.valueOf(etb.tb));
        hashSet.add(Integer.valueOf(etb.ta));
        hashSet.add(Integer.valueOf(etb.Uc));
        hashSet.add(Integer.valueOf(etb.ra));
        hashSet.add(Integer.valueOf(etb.o8));
        hashSet.add(Integer.valueOf(etb.n8));
        hashSet.add(Integer.valueOf(etb.m8));
        hashSet.add(Integer.valueOf(etb.l8));
        hashSet.add(Integer.valueOf(etb.k8));
        hashSet.add(Integer.valueOf(etb.j8));
        hashSet.add(Integer.valueOf(etb.i8));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.B8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    public final int b1(z77 z77Var) {
        yc2 yc2Var = this.K0;
        if (yc2Var != null) {
            yc2Var.ud = 0;
            yc2Var.vd = null;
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
    public final void c1(z77 z77Var) {
        int i;
        int i2;
        int indexOf;
        int q0;
        z77 messageObject;
        ArrayList arrayList = this.q0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                hg1 hg1Var = this.F;
                int i3 = hg1Var.f;
                if (K0 >= i3 && K0 < hg1Var.h) {
                    z77 z77Var2 = (z77) arrayList.get(K0 - i3);
                    if (z77Var2.U != 1 && z77Var2.L1() != 0 && !z77Var2.q4()) {
                        i2 = K0 - this.F.f;
                        i = (z77Var2.L1() < z77Var.L1() ? 1 : 0) ^ 1;
                        this.E.b = i;
                        indexOf = arrayList.indexOf(z77Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.E.b = i;
                            }
                            sf1 sf1Var = this.J0;
                            if (sf1Var != null) {
                                gl.r(sf1Var);
                                this.J0 = null;
                            }
                            this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.I0 = z77Var.L1();
                            int indexOf2 = arrayList.indexOf(z77Var) + this.F.f;
                            i1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof yc2) {
                                    z77 messageObject2 = ((yc2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.L1() == z77Var.L1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        b1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-gl.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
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
                                    if ((childAt instanceof rl1) && (messageObject = ((rl1) childAt).getMessageObject()) != null && messageObject.L1() == z77Var.L1()) {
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
                                yc2 yc2Var = this.K0;
                                if (yc2Var == null) {
                                    yc2Var = new yc2(getParentActivity(), this.currentAccount);
                                    this.K0 = yc2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                yc2Var.f6 = chat != null;
                                yc2Var.k6 = ae2.T(chat) && chat.megagroup;
                                q0 = this.K0.q0(z77Var, null, false);
                            }
                            int max = Math.max(-gl.M(2.0f), (this.w.getMeasuredHeight() - q0) / 2);
                            b1(z77Var);
                            jg1 jg1Var = this.M0;
                            jg1Var.a = z77Var;
                            jg1Var.e = max;
                            kz6 kz6Var = this.E;
                            kz6Var.b = i;
                            jg1Var.b = indexOf2;
                            jg1Var.d = max;
                            jg1Var.c = false;
                            kz6Var.o(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(z77Var);
        if (indexOf == -1) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new yc2(context, this.currentAccount));
            }
        }
        this.V = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        etb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!gl.P1());
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 20));
        g92 g92Var = new g92(context, null, false, null);
        this.J = g92Var;
        bt1 bt1Var = g92Var.h;
        if (bt1Var != null) {
            bt1Var.setTextSizePx(gl.M(17.5f));
        }
        bt1 bt1Var2 = g92Var.r;
        if (bt1Var2 != null) {
            bt1Var2.setTextSizePx(gl.M(13.5f));
        }
        g92Var.m0 = true;
        this.J.setOccupyStatusBar(!gl.P1());
        this.actionBar.addView(this.J, 0, vxe.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        r7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new b20(this, b2);
        this.O = a;
        a.setSearchFieldHint(ue6.M0(2131745551, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        g92 g92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        g92Var2.setTitle(chat.title);
        this.J.setSubtitle(ue6.M0(2131751031, null));
        this.J.setChatAvatar(chat);
        ag1 ag1Var = new ag1(this, context);
        this.fragmentView = ag1Var;
        this.Y = ag1Var;
        ag1Var.setOccupyStatusBar(!gl.P1());
        this.Y.U(etb.r0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        bm0 o = izd.o(this.resourceProvider);
        wl0 wl0Var = this.c;
        aVar.T(wl0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, vxe.e(-1, -2, 17));
        this.I.setOnTouchListener(new p8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new ez9(this.M, this.Y, gl.M(12.0f), etb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(R.drawable.large_log_actions);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, vxe.t(54, 54, 17, 16, 20, 16, -4));
        wb wbVar = new wb(context, (byte) 14);
        this.M = wbVar;
        wbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        wb wbVar2 = this.M;
        int i2 = etb.Zc;
        cub.X(wbVar2, i2, null);
        this.M.setPadding(gl.M(8.0f), gl.M(5.0f), gl.M(8.0f), gl.M(5.0f));
        this.K.addView(this.M, vxe.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, vxe.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        eu euVar = new eu((byte) 5, context, (Object) this);
        this.w = euVar;
        euVar.setOnItemClickListener(new xl6(this, (byte) 15));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        eu euVar2 = this.w;
        hg1 hg1Var = new hg1(this, context);
        this.F = hg1Var;
        euVar2.setAdapter(hg1Var);
        this.w.setClipToPadding(false);
        eu euVar3 = this.w;
        int i3 = gl.m;
        int i4 = this.e;
        euVar3.setPadding(0, gl.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, gl.M(60.0f) + i4 + gl.n);
        eu euVar4 = this.w;
        bg1 bg1Var = new bg1(this, this.w, this.resourceProvider);
        this.E0 = bg1Var;
        euVar4.setItemAnimator(bg1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        yr yrVar = new yr(this);
        this.y = yrVar;
        yrVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        kz6 kz6Var = new kz6(this.w, this.y);
        this.E = kz6Var;
        kz6Var.n = new pf1(this);
        kz6Var.r = this.M0;
        this.Y.addView(this.w, vxe.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        xz1 xz1Var = new xz1(context);
        this.X = xz1Var;
        xz1Var.setup(this.b);
        this.X.setFadeZoneTop(gl.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + gl.m);
        this.X.setFadeHeightTop(gl.M(60.0f));
        this.X.setFadeZoneBottom(gl.M(7.0f) + gl.M(44.0f) + gl.M(9.0f) + gl.n);
        this.X.setFadeHeightBottom(gl.M(60.0f));
        this.Y.addView(this.X, vxe.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, vxe.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new ez9(this.r, this.Y, gl.M(18.0f), etb.f2));
        this.n.addView(this.r, vxe.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(gl.M(28.0f));
        this.s.setProgressColor(etb.w0(null, i2, false));
        this.n.addView(this.s, vxe.e(32, 32, 17));
        rl1 rl1Var = new rl1(context);
        this.N = rl1Var;
        rl1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, vxe.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        atb atbVar = this.resourceProvider;
        uv1 uv1Var = new uv1(context, atbVar, izd.b(atbVar), wl0Var);
        this.H = uv1Var;
        uv1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-gl.n);
        this.H.c(4, true, false);
        uv1 uv1Var2 = this.H;
        ul0 c = uv1Var2.n.c(uv1Var2, null, false);
        c.q(uv1Var2.r);
        zo8.r(c, gl.M(22.0f), 6.0f);
        uv1Var2.w = c;
        this.Y.addView(this.H, vxe.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: tf1
            public final /* synthetic */ kg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                kg1 kg1Var = this.b;
                switch (b4) {
                    case 0:
                        if (kg1Var.getParentActivity() != null) {
                            ib ibVar = new ib(kg1Var, kg1Var.w0, kg1Var.y0, kg1Var.f.megagroup);
                            ibVar.U0(kg1Var.v0);
                            ibVar.X1 = new pf1(kg1Var);
                            kg1Var.showDialog(ibVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg1Var.getParentActivity());
                        boolean z = kg1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(ue6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(ue6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                        hdVar.S = ue6.M0(2131750932, null);
                        kg1Var.showDialog(hdVar);
                        break;
                    default:
                        if (kg1Var.getParentActivity() != null) {
                            gl.u1(kg1Var.O.getSearchField());
                            kg1Var.showDialog((yx0) ij.o(kg1Var.getParentActivity(), new nf1(kg1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(gl.o());
        cub.X(this.G, etb.sf, null);
        this.G.setText(ue6.M0(2131745698, null));
        this.G.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        this.H.getContainer().addView(this.G, vxe.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) { // from class: tf1
            public final /* synthetic */ kg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                kg1 kg1Var = this.b;
                switch (b4) {
                    case 0:
                        if (kg1Var.getParentActivity() != null) {
                            ib ibVar = new ib(kg1Var, kg1Var.w0, kg1Var.y0, kg1Var.f.megagroup);
                            ibVar.U0(kg1Var.v0);
                            ibVar.X1 = new pf1(kg1Var);
                            kg1Var.showDialog(ibVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg1Var.getParentActivity());
                        boolean z = kg1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(ue6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(ue6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                        hdVar.S = ue6.M0(2131750932, null);
                        kg1Var.showDialog(hdVar);
                        break;
                    default:
                        if (kg1Var.getParentActivity() != null) {
                            gl.u1(kg1Var.O.getSearchField());
                            kg1Var.showDialog((yx0) ij.o(kg1Var.getParentActivity(), new nf1(kg1Var, (byte) 0), null).a);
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
        this.b0.setPadding(0, gl.M(3.0f), 0, 0);
        this.Y.addView(this.b0, vxe.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(R.drawable.msg_calendar);
        cub.s(this.c0, etb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, vxe.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: tf1
            public final /* synthetic */ kg1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                kg1 kg1Var = this.b;
                switch (b4) {
                    case 0:
                        if (kg1Var.getParentActivity() != null) {
                            ib ibVar = new ib(kg1Var, kg1Var.w0, kg1Var.y0, kg1Var.f.megagroup);
                            ibVar.U0(kg1Var.v0);
                            ibVar.X1 = new pf1(kg1Var);
                            kg1Var.showDialog(ibVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kg1Var.getParentActivity());
                        boolean z = kg1Var.f.megagroup;
                        hd hdVar = alertDialog$Builder.a;
                        if (z) {
                            hdVar.U = gl.T2(ue6.M0(2131750934, null));
                        } else {
                            hdVar.U = gl.T2(ue6.M0(2131750933, null));
                        }
                        alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                        hdVar.S = ue6.M0(2131750932, null);
                        kg1Var.showDialog(hdVar);
                        break;
                    default:
                        if (kg1Var.getParentActivity() != null) {
                            gl.u1(kg1Var.O.getSearchField());
                            kg1Var.showDialog((yx0) ij.o(kg1Var.getParentActivity(), new nf1(kg1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        era eraVar = new era(context);
        this.d0 = eraVar;
        cub.W(eraVar, etb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(gl.o());
        this.b0.addView(this.d0, vxe.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            gl.U3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            gl.U3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        eu euVar5 = this.w;
        euVar5.X1 = true;
        euVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(gl.M(51.0f));
        this.Y.addView(this.x, vxe.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yc2 yc2Var;
        z77 messageObject;
        yc2 yc2Var2;
        z77 messageObject2;
        yc2 yc2Var3;
        z77 messageObject3;
        boolean z;
        if (i == or7.l4) {
            eu euVar = this.w;
            if (euVar != null) {
                euVar.l1();
                return;
            }
            return;
        }
        if (i != or7.h2) {
            if (i == or7.f2 || i == or7.g2) {
                eu euVar2 = this.w;
                if (euVar2 != null) {
                    int childCount = euVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof yc2) && (messageObject = (yc2Var = (yc2) childAt).getMessageObject()) != null) {
                            if (z77.Q4(messageObject.k) || messageObject.I3()) {
                                yc2Var.R3(false, true, false);
                            } else if (messageObject.g4() && !MediaController.z().H(messageObject)) {
                                yc2Var.o0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != or7.e2) {
                if (i != or7.C4 || this.fragmentView == null) {
                    return;
                }
                this.Y.U(etb.r0());
                this.r.invalidate();
                wb wbVar = this.M;
                if (wbVar != null) {
                    wbVar.invalidate();
                }
                this.w.l1();
                return;
            }
            Integer num = (Integer) objArr[0];
            eu euVar3 = this.w;
            if (euVar3 != null) {
                int childCount2 = euVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof yc2) && (messageObject2 = (yc2Var2 = (yc2) childAt2).getMessageObject()) != null && messageObject2.e1() == num.intValue()) {
                        z77 z77Var = MediaController.z().v0;
                        if (z77Var != null) {
                            messageObject2.b0 = z77Var.b0;
                            messageObject2.i0 = z77Var.i0;
                            messageObject2.j0 = z77Var.j0;
                            yc2Var2.W3();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((z77) objArr[0]).g4()) {
            MediaController.z().s0(N0(true), this.f0, this.e0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof yc2) {
                    yc2 yc2Var4 = (yc2) childAt3;
                    z77 messageObject4 = yc2Var4.getMessageObject();
                    if (this.e0 != null && messageObject4.g4() && MediaController.z().H(messageObject4)) {
                        ImageReceiver photoImage = yc2Var4.getPhotoImage();
                        this.e0.setTranslationX(photoImage.L0);
                        this.e0.setTranslationY(yc2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
                        this.fragmentView.invalidate();
                        this.e0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.e0 != null) {
                z77 z77Var2 = MediaController.z().v0;
                if (z) {
                    MediaController.z().m0(true);
                } else {
                    this.e0.setTranslationY((-gl.u) - 100);
                    this.fragmentView.invalidate();
                    if (z77Var2 != null && z77Var2.g4() && (this.W || MediaController.z().I0 != null)) {
                        MediaController.z().m0(false);
                    }
                }
            }
        }
        eu euVar4 = this.w;
        if (euVar4 != null) {
            int childCount4 = euVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof yc2) && (messageObject3 = (yc2Var3 = (yc2) childAt4).getMessageObject()) != null) {
                    if (z77.Q4(messageObject3.k) || messageObject3.I3()) {
                        yc2Var3.R3(false, true, false);
                    } else if (messageObject3.g4()) {
                        yc2Var3.o0(null, false);
                        if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.F5();
                            yc2Var3.invalidate();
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
        fg7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        cw5 cw5Var = new cw5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, ae2.T(chat));
        cw5Var.Z1 = new zf1(this);
        cw5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(gl.M(8.0f), gl.M(3.0f), gl.M(8.0f), gl.M(3.0f));
            this.M.setText(gl.T2(ue6.M0(2131747919, null)));
            return;
        }
        if (this.y0 != null || this.w0 != null) {
            this.L.setVisibility(8);
            this.M.setPadding(gl.M(8.0f), gl.M(3.0f), gl.M(8.0f), gl.M(3.0f));
            this.M.setText(gl.T2(ue6.M0(2131747918, null)));
            return;
        }
        this.L.setVisibility(0);
        this.M.setPadding(gl.M(16.0f), gl.M(16.0f), gl.M(16.0f), gl.M(16.0f));
        boolean z = this.f.megagroup;
        wb wbVar = this.M;
        if (z) {
            SpannableStringBuilder T2 = gl.T2(ue6.M0(2131750969, null));
            f1(T2);
            wbVar.setText(T2);
        } else {
            SpannableStringBuilder T22 = gl.T2(ue6.M0(2131750968, null));
            f1(T22);
            wbVar.setText(T22);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.Ee));
        arrayList.add(new eub(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.G8));
        arrayList.add(new eub(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.E8));
        arrayList.add(new eub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.F8));
        arrayList.add(new eub(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.A8));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Sb));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Nd));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Tb));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Vd));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Zb));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.Wd));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.ac));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.nc));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.pc));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.oc));
        arrayList.add(new eub(this.w, 0, new Class[]{yc2.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.gf));
        arrayList.add(new eub(this.w, 131072, new Class[]{eg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (dub) null, etb.xf));
        View view = this.r;
        int i = etb.cd;
        arrayList.add(new eub(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.M, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        return arrayList;
    }

    public final void h1() {
        eu euVar = this.w;
        if (euVar == null) {
            return;
        }
        int childCount = euVar.getChildCount();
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
            if (childAt instanceof gd2) {
                gd2 gd2Var = (gd2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                gd2Var.f = y;
                gd2Var.h = backgroundSizeY;
            } else if (childAt instanceof yc2) {
                yc2 yc2Var = (yc2) childAt;
                int top = yc2Var.getTop();
                yc2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = yc2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                yc2Var.D3(i4, measuredHeight2 - i4, (this.Y.getHeightWithKeyboard() - gl.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                z77 messageObject = yc2Var.getMessageObject();
                if (this.e0 != null && messageObject.g4() && MediaController.z().H(messageObject)) {
                    ImageReceiver photoImage = yc2Var.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof rl1) {
                rl1 rl1Var = (rl1) childAt;
                rl1Var.j0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (rl1Var.R()) {
                    rl1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof yc2) || (childAt instanceof rl1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                bg1 bg1Var = this.E0;
                if ((bg1Var == null || (!bg1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof rl1) && ((rl1) childAt).getMessageObject().l0) {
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
        yc ycVar = this.e0;
        if (ycVar != null) {
            if (z2) {
                MediaController.z().m0(true);
            } else {
                ycVar.setTranslationY((-gl.u) - 100);
                this.fragmentView.invalidate();
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null && z77Var.g4() && this.W) {
                    MediaController.z().m0(false);
                }
            }
        }
        if (view != null) {
            this.N.h0((view instanceof yc2 ? ((yc2) view).getMessageObject() : ((rl1) view).getMessageObject()).k.date, false, true);
        }
        this.Q = false;
        if (!(view3 instanceof yc2) && !(view3 instanceof rl1)) {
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
        eu euVar = this.w;
        if (euVar != null) {
            int childCount = euVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt;
                    z77 messageObject = yc2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            yc2Var.setDrawSelectionBackground(false);
                            yc2Var.m3(false, true);
                            yc2Var.o3(false, false, true);
                        }
                        yc2Var.setHighlighted(this.I0 != Integer.MAX_VALUE && messageObject.L1() == this.I0);
                        if (this.I0 != Integer.MAX_VALUE) {
                            sf1 sf1Var = this.J0;
                            if (sf1Var != null) {
                                gl.r(sf1Var);
                            }
                            sf1 sf1Var2 = new sf1(this, b);
                            this.J0 = sf1Var2;
                            gl.e3(sf1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.x0)) {
                            yc2Var.v3(null);
                        } else {
                            yc2Var.v3(this.x0);
                        }
                        yc2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof rl1) {
                    rl1 rl1Var = (rl1) childAt;
                    rl1Var.setMessageObject(rl1Var.getMessageObject());
                    rl1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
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
        or7.e().b(this, or7.l4);
        or7.f(this.currentAccount).b(this, or7.h2);
        or7.f(this.currentAccount).b(this, or7.g2);
        or7.f(this.currentAccount).b(this, or7.f2);
        or7.f(this.currentAccount).b(this, or7.e2);
        or7.e().b(this, or7.C4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = fg7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = or7.d3;
        byte b = 4;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new of1(this, b)), this.classGuid);
        setBulletinDelegate(new az(b));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.e().n(this, or7.l4);
        or7.f(this.currentAccount).n(this, or7.h2);
        or7.f(this.currentAccount).n(this, or7.g2);
        or7.f(this.currentAccount).n(this, or7.f2);
        or7.f(this.currentAccount).n(this, or7.e2);
        or7.e().n(this, or7.C4);
        this.z0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ig1 ig1Var = this.Y;
        if (ig1Var != null) {
            g1d g1dVar = ig1Var.w;
            if (g1dVar != null) {
                g1dVar.b(false);
            }
            ig1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        wj4 wj4Var = wj4.f;
        if (wj4Var == null || !wj4Var.a) {
            return;
        }
        wj4 t = wj4.t();
        if (t.a) {
            dc0 dc0Var = (dc0) t.d;
            int i = nc0.G;
            dc0Var.b(false);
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
        ig1 ig1Var = this.Y;
        if (ig1Var != null) {
            g1d g1dVar = ig1Var.w;
            if (g1dVar != null) {
                g1dVar.b(true);
            }
            ig1Var.G = false;
        }
        this.k0 = false;
        L0(false);
        if (this.l0) {
            this.l0 = false;
            hg1 hg1Var = this.F;
            if (hg1Var != null) {
                hg1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(etb.w0(null, etb.Zc, false));
            }
        } catch (Exception e) {
            zd4.g(e, true);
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
