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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hh1 extends e implements zu7 {
    public static int R0 = 10;
    public static final int[] S0 = {dv7.V, dv7.r, dv7.s, dv7.C, dv7.I0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final vg1 D0;
    public z17 E;
    public yg1 E0;
    public eh1 F;
    public final ArrayList F0;
    public TextView G;
    public final wn6 G0;
    public qw1 H;
    public tg1 H0;
    public FrameLayout I;
    public int I0;
    public ca2 J;
    public pg1 J0;
    public LinearLayout K;
    public vd2 K0;
    public ImageView L;
    public int L0;
    public ac M;
    public final gh1 M0;
    public pm1 N;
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
    public t02 X;
    public fh1 Y;
    public pa7 Z;
    public final w45 a;
    public TLRPC.ChannelParticipant a0;
    public final sm0 b;
    public FrameLayout b0;
    public final sm0 c;
    public ImageView c0;
    public final et3 d;
    public qua d0;
    public final int e;
    public kd e0;
    public final TLRPC.Chat f;
    public gy f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final wn6 m0;
    public FrameLayout n;
    public final wn6 n0;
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
    public cv w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public xs y;
    public wn6 y0;
    public final po z0;

    public hh1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new wn6();
        this.n0 = new wn6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new po(S0);
        this.A0 = new HashMap();
        this.D0 = new vg1(this);
        this.F0 = new ArrayList();
        this.G0 = new wn6();
        this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.M0 = new gh1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        y35 y35Var = this.glassEngine;
        y35Var.a = new mg1(this);
        w45 w45Var = new w45();
        this.a = w45Var;
        sm0 sm0Var = new sm0(w45Var, w45Var, w45Var);
        this.b = sm0Var;
        sm0Var.j = y35Var;
        if (Build.VERSION.SDK_INT < 31 || !bna.f()) {
            this.d = null;
            this.e = 0;
            sm0 sm0Var2 = new sm0(w45Var, w45Var, w45Var);
            this.c = sm0Var2;
            sm0Var2.j = this.glassEngine;
        } else {
            et3 et3Var = new et3(false);
            this.d = et3Var;
            this.glassEngine.a(et3Var);
            v45 v45Var = new v45(w45Var);
            v45Var.d = et3Var;
            v45Var.e = -3;
            v45Var.f = w45Var;
            if (be6.e(262144)) {
                v45 v45Var2 = new v45(w45Var);
                v45Var2.d = et3Var;
                v45Var2.e = -2;
                v45Var2.f = w45Var;
                sm0 sm0Var3 = new sm0(v45Var2, v45Var2, v45Var2);
                this.c = sm0Var3;
                sm0Var3.j = this.glassEngine;
                int M = be6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
                sm0Var3.d = M;
                sm0Var3.e = M;
                sm0Var3.k = true;
                this.e = 0;
            } else {
                sm0 sm0Var4 = new sm0(v45Var, v45Var, v45Var);
                this.c = sm0Var4;
                sm0Var4.j = this.glassEngine;
                int M2 = be6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
                sm0Var4.d = M2;
                sm0Var4.e = M2;
                this.e = bm.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static p09 P0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (wo2 wo2Var : (wo2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), wo2.class)) {
            if (wo2Var != null) {
                Drawable drawable = wo2Var.c;
                if (drawable instanceof p09) {
                    return (p09) drawable;
                }
            }
        }
        return null;
    }

    public static void d1(int i, pa7 pa7Var) {
        if (pa7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = pa7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = pa7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            pa7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = kh6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        pa7Var.j5();
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = bm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            hm1.j();
            spannableStringBuilder.setSpan(hm1.g(bm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final pa7 I0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        pa7 pa7Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            if (i >= arrayList2.size()) {
                pa7Var = null;
                break;
            }
            pa7Var = (pa7) arrayList2.get(i);
            if (pa7Var != null && pa7Var.U == 1 && pa7Var.J0 == j) {
                break;
            }
            i++;
        }
        if (pa7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((pa7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                mf4.g(e, true);
            }
            pa7Var = new pa7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        pa7Var.U = 1;
        if (!z2 || arrayList.size() <= 1) {
            pa7Var.J0 = -1L;
        } else {
            pa7Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pa7.F5(kh6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new h10(b2)).distinct().map(new ng1(this, b)).filter(new yh(b2)).limit(4L).toArray())), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            p09 P0 = P0(pa7Var.v);
            if (P0 == null) {
                P0 = new p09(kh6.M0(z ? 2131750994 : 2131750993, null));
                Typeface o = bm.o();
                ho hoVar = P0.a;
                hoVar.x(o);
                hoVar.w(bm.M(10.0f));
                if (P0.c != -1) {
                    P0.c = -1;
                    P0.invalidateSelf();
                }
                P0.a(503316480);
            } else {
                P0.a.t(kh6.M0(z ? 2131750994 : 2131750993, null), false, true);
            }
            P0.setBounds(0, 0, P0.getIntrinsicWidth(), bm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new wo2(0, P0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        pa7Var.v = spannableStringBuilder;
        pa7 pa7Var2 = arrayList.size() > 0 ? (pa7) k10.g(1, arrayList) : null;
        if (pa7Var2 != null) {
            long j3 = pa7Var2.T;
            wn6 wn6Var = this.G0;
            if (!wn6Var.d(j3)) {
                long j4 = pa7Var2.T;
                int i2 = R0;
                R0 = i2 + 1;
                wn6Var.k(j4, Integer.valueOf(i2));
            }
            pa7Var.m1 = ((Integer) wn6Var.f(pa7Var2.T)).intValue();
        }
        return pa7Var;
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
        if (!chat.megagroup || this.v0 == null || !we2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.v0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.v0.get(i);
            if (pa7.C1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void K0(pa7 pa7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        if (pa7Var.D == 3) {
            deVar.U = kh6.M0(2131747848, null);
        } else {
            deVar.U = kh6.a0(null, null, 2131747875, pa7Var.F0().mime_type);
        }
        showDialog(deVar);
    }

    public final void L0(boolean z) {
        xs xsVar = this.y;
        if (xsVar == null || this.k0) {
            return;
        }
        int K0 = xsVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.F.getClass();
            if (K0 > (z ? 4 : 1) || this.t0 || this.s0) {
                return;
            }
            X0(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (dy6.d0(r1.currentAccount).D0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (dy6.d0(r1.currentAccount).O.containsKey(r10.short_name) == false) goto L89;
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
        hh1 hh1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        pa7 messageObject = view instanceof vd2 ? ((vd2) view).getMessageObject() : view instanceof pm1 ? ((pm1) view).getMessageObject() : null;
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
                if (pa7.R4(messageObject.k)) {
                    num = 5;
                } else if (messageObject.t4() || messageObject.K2()) {
                    num = 5;
                    TLRPC.InputStickerSet k1 = pa7.k1(messageObject.k);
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
                            boolean z2 = o21.a;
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
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.F0() != null || messageObject.J3() || pa7.L4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            hf4 fileLoader = hh1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (hf4.O(message2, false, true).exists()) {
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
            hh1Var.Z = messageObject;
            if (hh1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            pa7 pa7Var = messageObject;
            TLRPC.Chat chat = hh1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        py5 py5Var = new py5(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().N0(chat.id), null, this, chat.id, false, we2.V(chat));
                        py5Var.a2 = false;
                        py5Var.show();
                        return true;
                    }
                }
                hh1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != hh1Var.getMessagesController().O3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof pm1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = hh1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(hh1Var.getThemedColor(nwb.vj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, bm.M(10.0f), bm.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) kh6.M0(2131750953, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) kh6.M0(2131752485, null));
                        spannableStringBuilder.setSpan(new j41(hh1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        e41 I = m41.b0(hh1Var).I(R.raw.msg_antispam, kh6.M0(2131752428, null), bm.J2(kh6.M0(2131752429, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    k10.s(null, 2131745883, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            pa7 pa7Var2 = hh1Var.Z;
            if (pa7Var2.D == 0 || pa7Var2.z != null) {
                k10.t(null, 2131751725, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = hh1Var.Z.L1;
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
                            showDialog(new fdb(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        aj5 aj5Var = new aj5(chat.id, 0);
                        TLRPC.ChatFull N0 = hh1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            aj5Var.j0(N0);
                            hh1Var.presentFragment(aj5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && we2.y(13, chat)) {
                        xk2 xk2Var = new xk2(hh1Var.getParentActivity(), chat);
                        xk2Var.r1 = new rg1(hh1Var);
                        hh1Var.showDialog(xk2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = hh1Var.Z.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && pa7.N3(messageMedia.webpage.document)) {
                    k10.t(null, 2131745594, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    k10.s(null, 2131754202, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(kh6.M0(2131745595, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(kh6.M0(2131745123, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        k10.s(null, 2131754200, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(kh6.M0(2131745595, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(kh6.M0(2131745123, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        k10.t(null, 2131745593, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(kh6.M0(2131745595, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(kh6.M0(2131745123, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = hh1Var.Z.k;
                        if (pa7.o1(message3) == null || !pa7.F3(pa7.o1(message3).document)) {
                            arrayList.add(kh6.M0(2131754362, null));
                        } else {
                            arrayList.add(kh6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = hh1Var.Z.k.media.user_id;
                        TLRPC.User X12 = j != 0 ? xi7.s1(hh1Var.currentAccount).X1(Long.valueOf(j)) : null;
                        if (X12 != null && X12.id != njc.h(hh1Var.currentAccount).e() && sx2.r(hh1Var.currentAccount).g0.get(Long.valueOf(X12.id)) == null) {
                            k10.s(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(hh1Var.Z.k.media.phone_number)) {
                            k10.t(null, 2131751725, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(kh6.M0(2131752608, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (pa7.L4(hh1Var.Z.k)) {
                k10.t(null, 2131745593, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(kh6.M0(2131745123, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (hh1Var.Z.J3()) {
                    k10.t(null, 2131745575, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(kh6.M0(2131745123, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (hh1Var.Z.F0() != null) {
                        if (pa7.N3(hh1Var.Z.F0())) {
                            str2 = null;
                            k10.t(null, 2131745594, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        k10.t(str2, 2131745595, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(kh6.M0(2131745123, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        k10.t(null, 2131745593, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            og1 og1Var = new og1(hh1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (we2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = pa7Var.k) != null && message.from_id != null && (X1 = hh1Var.getMessagesController().X1(Long.valueOf(hh1Var.Z.k.from_id.user_id))) != null && !bkc.D(X1)) {
                    hh1Var.getMessagesController().K0(chat, X1, new qv0(hh1Var, arrayList, arrayList3, arrayList2, og1Var, (byte) 2));
                    return true;
                }
            }
            og1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        hh1Var.Z = messageObject;
        if (hh1Var.getParentActivity() != null) {
        }
    }

    public final TextureView N0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.e0 == null) {
            kd kdVar = new kd((byte) 7, (Context) getParentActivity(), (Object) this);
            this.e0 = kdVar;
            kdVar.setOutlineProvider(new sj((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            gy gyVar = new gy(getParentActivity());
            this.f0 = gyVar;
            gyVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, k1f.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, k1f.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            fh1 fh1Var = this.Y;
            kd kdVar2 = this.e0;
            int i = bm.u;
            fh1Var.addView(kdVar2, 1, new FrameLayout.LayoutParams(i, i));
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
            pa7 pa7Var = (pa7) arrayList4.get(i);
            long j = (pa7Var == null || (tL_channelAdminLogEvent2 = pa7Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (pa7Var.m1 <= 0) {
                int i2 = R0;
                R0 = i2 + 1;
                pa7Var.m1 = i2;
            }
            int i3 = i + 1;
            pa7 pa7Var2 = i3 < arrayList4.size() ? (pa7) arrayList4.get(i3) : null;
            long j2 = (pa7Var2 == null || (tL_channelAdminLogEvent = pa7Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(pa7Var);
            } else {
                arrayList2.add(pa7Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = pa7Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((pa7) arrayList3.get(size2)).U == 1; size2--) {
                    arrayList6.add((pa7) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    pa7 pa7Var3 = (pa7) k10.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.x0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(pa7Var3.T);
                    HashSet hashSet = this.r0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            d1(0, (pa7) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        d1(arrayList3.size() - 1, pa7Var3);
                        arrayList2.add(pa7Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = pa7Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        pa7Var3.M1 = true;
                        this.F.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.F.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = pa7Var.T;
                    pa7 I0 = I0(j3, pa7Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(I0);
                }
                if (!arrayList6.isEmpty()) {
                    pa7 pa7Var4 = (pa7) k10.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(I0(pa7Var4.T, pa7Var4.L1.user_id, arrayList6, true, false));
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
            this.S.addListener(new l91((Object) this, (byte) 4));
            this.S.setStartDelay(500L);
            this.S.start();
        }
    }

    public final void R0(int i) {
        et3 et3Var;
        if (Build.VERSION.SDK_INT < 31 || (et3Var = this.d) == null) {
            return;
        }
        if (o2e.a(i, 4)) {
            i45 e = this.glassEngine.e();
            e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
            et3Var.h(e);
        }
        fh1 fh1Var = this.Y;
        Objects.requireNonNull(fh1Var);
        et3Var.e(new us0(fh1Var, (byte) 2), this.Y.getWidth(), this.Y.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [org.telegram.tgnet.TLRPC$ChannelParticipant, pa7] */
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
        tg1 tg1Var = this.H0;
        if (tg1Var != null) {
            tg1Var.dismiss();
        }
        pa7 pa7Var = this.Z;
        if (pa7Var != null) {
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
                    String str = pa7Var.k.attachPath;
                    if (str != null && str.length() > 0 && !nq1.u(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        hf4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.Z.k;
                        fileLoader.getClass();
                        str = hf4.O(message, false, true).toString();
                    }
                    int i2 = this.Z.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || o21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.Z = null;
                            this.a0 = null;
                            return;
                        }
                        MediaController.g0(str, getParentActivity(), this.Z.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = pa7Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.Z.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        hf4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.Z.k;
                        fileLoader2.getClass();
                        File O = hf4.O(message2, false, true);
                        if (O.exists()) {
                            file = O;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            xs xsVar = this.y;
                            if (xsVar != null) {
                                if (xsVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.i0 = K0;
                                    re9 re9Var = (re9) this.w.L(K0);
                                    if (re9Var != null) {
                                        this.j0 = re9Var.a.getTop();
                                    } else {
                                        this.i0 = -1;
                                    }
                                } else {
                                    this.i0 = -1;
                                }
                            }
                            mwb u = nwb.u(file, this.Z.J0(), null, true);
                            if (u != null) {
                                presentFragment(new dzb(u));
                            } else {
                                this.i0 = -1;
                                if (getParentActivity() == null) {
                                    this.Z = null;
                                    this.a0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M02 = kh6.M0(R.string.AppName, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M02;
                                deVar.U = kh6.M0(2131748938, null);
                                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                                showDialog(deVar);
                            }
                        } else if (kh6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M03 = kh6.M0(R.string.AppName, null);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = M03;
                            deVar2.U = kh6.M0(2131748939, null);
                            alertDialog$Builder2.j(kh6.M0(2131747497, null), null);
                            showDialog(deVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = pa7Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !nq1.u(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        hf4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.Z.k;
                        fileLoader3.getClass();
                        str3 = hf4.O(message3, false, true).toString();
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, kh6.M0(2131745123, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new fdb(getParentActivity(), this, pa7.k1(this.Z.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !o21.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String C = hf4.C(this.Z.F0());
                                if (TextUtils.isEmpty(C)) {
                                    C = this.Z.T0();
                                }
                                String str4 = C;
                                String str5 = this.Z.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !nq1.u(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    hf4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.Z.k;
                                    fileLoader4.getClass();
                                    str5 = hf4.O(message4, false, true).toString();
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
                            xi7.s1(this.currentAccount).F4(this.Z, pa7Var.F0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.Z.k.media.user_id);
                                    bundle.putString("phone", this.Z.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new iw2(bundle));
                                    break;
                                case 16:
                                    bm.g(pa7Var.k.media.phone_number);
                                    m41.b0(this).i(kh6.M0(2131746961, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.Z.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.a0 != null) {
                                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(gi3.n(this.a0.peer)));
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
                                                getMessagesController().b5(chat.id, X12, null, this.a0.banned_rights, true, getFragmentForAlert(1), new i41(this, X12, (byte) 19));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            TLRPC.TL_channels_reportAntiSpamFalsePositive tL_channels_reportAntiSpamFalsePositive = new TLRPC.TL_channels_reportAntiSpamFalsePositive();
                                            tL_channels_reportAntiSpamFalsePositive.channel = getMessagesController().h1(chat.id);
                                            tL_channels_reportAntiSpamFalsePositive.msg_id = this.Z.M1();
                                            getConnectionsManager().sendRequest(tL_channels_reportAntiSpamFalsePositive, new lg1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().c0(chat.id, getMessagesController().m1(this.Z.k.from_id), false, new pg1(this, b));
                                            if ((this.Z.k.from_id instanceof TLRPC.TL_peerUser) && m41.a(this) && (X1 = getMessagesController().X1(Long.valueOf(this.Z.k.from_id.user_id))) != null) {
                                                m41.D(this, X1, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = pa7Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !nq1.u(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        hf4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.Z.k;
                        fileLoader5.getClass();
                        str6 = hf4.O(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || o21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.Z = null;
                        this.a0 = null;
                        return;
                    }
                    MediaController.g0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long a1 = pa7Var.a1();
                if (0 != a1) {
                    if (a1 > 0) {
                        TLRPC.User X13 = xi7.s1(this.currentAccount).X1(Long.valueOf(a1));
                        if (X13 != null) {
                            spannableStringBuilder.append((CharSequence) sx2.m(0, X13.first_name, X13.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (a1 < 0 && (M0 = xi7.s1(this.currentAccount).M0(Long.valueOf(-a1))) != null) {
                        spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(pa7Var.v)) {
                    spannableStringBuilder.append((CharSequence) pa7Var.k.message);
                } else {
                    spannableStringBuilder.append(pa7Var.v);
                }
                bm.g(spannableStringBuilder);
                m41.b0(this).i(kh6.M0(2131748324, null)).j();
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(bm.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        lxb.h(nwb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), k1f.o(-1, 8));
            } else {
                c8 c8Var = new c8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                c8Var.setMinimumWidth(bm.M(200.0f));
                c8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    c8Var.d(getThemedColor(nwb.q7), getThemedColor(nwb.p7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8Var.setOnClickListener(new dg((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        sg1 sg1Var = new sg1(this, this.Y.getContext(), (byte) 0);
        sg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, k1f.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        sg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        tg1 tg1Var = new tg1(this, sg1Var);
        this.H0 = tg1Var;
        tg1Var.e = true;
        tg1Var.c = (short) 220;
        tg1Var.setOutsideTouchable(true);
        this.H0.setClippingEnabled(true);
        this.H0.setAnimationStyle(R.style.PopupContextAnimation);
        this.H0.setFocusable(true);
        sg1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
        this.H0.setInputMethodMode(2);
        this.H0.setSoftInputMode(48);
        this.H0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - sg1Var.getMeasuredWidth()) + rect.left) - bm.M(28.0f);
        if (left < bm.M(6.0f)) {
            left = bm.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - bm.M(6.0f)) - sg1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - bm.M(6.0f)) - sg1Var.getMeasuredWidth();
        }
        if (bm.R1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.Y.getHeight();
        int M = bm.M(48.0f) + sg1Var.getMeasuredHeight();
        int J = this.Y.J();
        if (J > bm.M(20.0f)) {
            height += J;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > bm.M(240.0f)) {
                i += bm.M(240.0f) - M;
            }
            if (i < this.w.getY() + bm.M(24.0f)) {
                i = (int) (this.w.getY() + bm.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - bm.M(8.0f)) {
                    i = i3 - bm.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : bm.m;
        }
        sg1Var.setMaxHeight(height - i);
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
                ug1 ug1Var = new ug1();
                ug1Var.user_id = getMessagesController().O3;
                ug1Var.peer = getMessagesController().y1(ug1Var.user_id);
                long j = getMessagesController().O3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new lg1(this, (byte) 1));
                }
                this.v0.add(0, ug1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).U0(this.v0);
            }
        }
    }

    public final void V0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        pa7 pa7Var;
        int i = 0;
        this.E0.N = false;
        a1(false);
        xi7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        xi7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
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
            wn6 wn6Var = this.m0;
            if (wn6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                pa7 pa7Var2 = new pa7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (pa7Var2.U >= 0) {
                    wn6Var.k(tL_channelAdminLogEvent.id, pa7Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            pa7 pa7Var3 = (pa7) arrayList.get(size);
            if (pa7Var3 != null && pa7Var3.U != 0 && pa7Var3.M1() >= 0) {
                this.n0.k(pa7Var3.M1(), pa7Var3);
            }
            if (pa7Var3 != null && (message = pa7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            pa7Var = null;
                            break;
                        }
                        if (size != i3) {
                            pa7Var = (pa7) arrayList.get(i3);
                            if (pa7Var.U != 1 && pa7Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (pa7Var != null) {
                        pa7Var3.C = pa7Var;
                    }
                }
                arrayList2.add(pa7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            dy6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new pg1(this, b), getClassGuid(), null);
        }
        O0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        bm.W3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        eh1 eh1Var = this.F;
        if (eh1Var != null) {
            eh1Var.f();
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
        xi7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        xi7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            wn6 wn6Var = this.m0;
            if (wn6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                pa7 pa7Var = new pa7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (pa7Var.U >= 0 && (((tL_channelAdminLogEvent = pa7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !wn6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, pa7Var);
                    wn6Var.k(tL_channelAdminLogEvent2.id, pa7Var);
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
        eh1 eh1Var;
        if (this.t0) {
            return;
        }
        ArrayList arrayList = this.p0;
        if (z) {
            this.P = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                bm.W3(frameLayout, true, 0.3f, true, true);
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
        tL_channels_getAdminLog.channel = xi7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(xi7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        g1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new lg1(this, (byte) 3));
        if (!z || (eh1Var = this.F) == null) {
            return;
        }
        eh1Var.f();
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
        tL_channels_getAdminLog.channel = xi7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(xi7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new lg1(this, b));
    }

    public final void a1(boolean z) {
        cv cvVar = this.w;
        if (cvVar == null || this.y == null || cvVar.getChildCount() <= 0) {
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
            this.N0 = view instanceof vd2 ? ((vd2) view).getMessageObject().T : view instanceof pm1 ? ((pm1) view).getMessageObject().T : 0L;
            this.O0 = i2;
            this.P0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.wj));
        hashSet.add(Integer.valueOf(nwb.vj));
        hashSet.add(Integer.valueOf(nwb.uj));
        hashSet.add(Integer.valueOf(nwb.wf));
        hashSet.add(Integer.valueOf(nwb.vf));
        hashSet.add(Integer.valueOf(nwb.Gc));
        hashSet.add(Integer.valueOf(nwb.hf));
        hashSet.add(Integer.valueOf(nwb.Ic));
        hashSet.add(Integer.valueOf(nwb.Hc));
        hashSet.add(Integer.valueOf(nwb.kf));
        hashSet.add(Integer.valueOf(nwb.jf));
        hashSet.add(Integer.valueOf(nwb.md));
        hashSet.add(Integer.valueOf(nwb.af));
        hashSet.add(Integer.valueOf(nwb.ld));
        hashSet.add(Integer.valueOf(nwb.Ze));
        hashSet.add(Integer.valueOf(nwb.Hb));
        hashSet.add(Integer.valueOf(nwb.Fc));
        hashSet.add(Integer.valueOf(nwb.Gb));
        hashSet.add(Integer.valueOf(nwb.Ec));
        hashSet.add(Integer.valueOf(nwb.Rb));
        hashSet.add(Integer.valueOf(nwb.Ld));
        hashSet.add(Integer.valueOf(nwb.Be));
        hashSet.add(Integer.valueOf(nwb.Cc));
        hashSet.add(Integer.valueOf(nwb.Ae));
        hashSet.add(Integer.valueOf(nwb.Bc));
        hashSet.add(Integer.valueOf(nwb.ze));
        hashSet.add(Integer.valueOf(nwb.Ac));
        hashSet.add(Integer.valueOf(nwb.ye));
        hashSet.add(Integer.valueOf(nwb.zc));
        hashSet.add(Integer.valueOf(nwb.xe));
        hashSet.add(Integer.valueOf(nwb.yc));
        hashSet.add(Integer.valueOf(nwb.we));
        hashSet.add(Integer.valueOf(nwb.xc));
        hashSet.add(Integer.valueOf(nwb.ve));
        hashSet.add(Integer.valueOf(nwb.wc));
        hashSet.add(Integer.valueOf(nwb.ue));
        hashSet.add(Integer.valueOf(nwb.vc));
        hashSet.add(Integer.valueOf(nwb.te));
        hashSet.add(Integer.valueOf(nwb.uc));
        hashSet.add(Integer.valueOf(nwb.se));
        hashSet.add(Integer.valueOf(nwb.tc));
        hashSet.add(Integer.valueOf(nwb.re));
        hashSet.add(Integer.valueOf(nwb.sc));
        hashSet.add(Integer.valueOf(nwb.qe));
        hashSet.add(Integer.valueOf(nwb.rc));
        hashSet.add(Integer.valueOf(nwb.pe));
        hashSet.add(Integer.valueOf(nwb.qc));
        hashSet.add(Integer.valueOf(nwb.me));
        hashSet.add(Integer.valueOf(nwb.oe));
        hashSet.add(Integer.valueOf(nwb.ne));
        hashSet.add(Integer.valueOf(nwb.le));
        hashSet.add(Integer.valueOf(nwb.mc));
        hashSet.add(Integer.valueOf(nwb.ke));
        hashSet.add(Integer.valueOf(nwb.lc));
        hashSet.add(Integer.valueOf(nwb.je));
        hashSet.add(Integer.valueOf(nwb.kc));
        hashSet.add(Integer.valueOf(nwb.ie));
        hashSet.add(Integer.valueOf(nwb.cc));
        hashSet.add(Integer.valueOf(nwb.ge));
        hashSet.add(Integer.valueOf(nwb.ec));
        hashSet.add(Integer.valueOf(nwb.fe));
        hashSet.add(Integer.valueOf(nwb.jc));
        hashSet.add(Integer.valueOf(nwb.ee));
        hashSet.add(Integer.valueOf(nwb.be));
        hashSet.add(Integer.valueOf(nwb.ic));
        hashSet.add(Integer.valueOf(nwb.ae));
        hashSet.add(Integer.valueOf(nwb.hc));
        hashSet.add(Integer.valueOf(nwb.Zd));
        hashSet.add(Integer.valueOf(nwb.Yd));
        hashSet.add(Integer.valueOf(nwb.Yb));
        hashSet.add(Integer.valueOf(nwb.Ud));
        hashSet.add(Integer.valueOf(nwb.Xb));
        hashSet.add(Integer.valueOf(nwb.Td));
        hashSet.add(Integer.valueOf(nwb.Sd));
        hashSet.add(Integer.valueOf(nwb.Wb));
        hashSet.add(Integer.valueOf(nwb.Rd));
        hashSet.add(Integer.valueOf(nwb.Vb));
        hashSet.add(Integer.valueOf(nwb.Qd));
        hashSet.add(Integer.valueOf(nwb.Ub));
        hashSet.add(Integer.valueOf(nwb.Pd));
        hashSet.add(Integer.valueOf(nwb.Od));
        hashSet.add(Integer.valueOf(nwb.Md));
        hashSet.add(Integer.valueOf(nwb.Id));
        hashSet.add(Integer.valueOf(nwb.Qb));
        hashSet.add(Integer.valueOf(nwb.Hd));
        hashSet.add(Integer.valueOf(nwb.Pb));
        hashSet.add(Integer.valueOf(nwb.Fd));
        hashSet.add(Integer.valueOf(nwb.Ed));
        hashSet.add(Integer.valueOf(nwb.Dd));
        hashSet.add(Integer.valueOf(nwb.Cd));
        hashSet.add(Integer.valueOf(nwb.Ob));
        hashSet.add(Integer.valueOf(nwb.Bd));
        hashSet.add(Integer.valueOf(nwb.Ad));
        hashSet.add(Integer.valueOf(nwb.zd));
        hashSet.add(Integer.valueOf(nwb.xd));
        hashSet.add(Integer.valueOf(nwb.wd));
        hashSet.add(Integer.valueOf(nwb.qa));
        hashSet.add(Integer.valueOf(nwb.r7));
        hashSet.add(Integer.valueOf(nwb.zb));
        hashSet.add(Integer.valueOf(nwb.vd));
        hashSet.add(Integer.valueOf(nwb.ud));
        hashSet.add(Integer.valueOf(nwb.Nb));
        hashSet.add(Integer.valueOf(nwb.Mb));
        hashSet.add(Integer.valueOf(nwb.td));
        hashSet.add(Integer.valueOf(nwb.sd));
        hashSet.add(Integer.valueOf(nwb.rd));
        hashSet.add(Integer.valueOf(nwb.Lb));
        hashSet.add(Integer.valueOf(nwb.Kb));
        hashSet.add(Integer.valueOf(nwb.qd));
        hashSet.add(Integer.valueOf(nwb.pd));
        hashSet.add(Integer.valueOf(nwb.od));
        hashSet.add(Integer.valueOf(nwb.Jb));
        hashSet.add(Integer.valueOf(nwb.Ib));
        hashSet.add(Integer.valueOf(nwb.jd));
        hashSet.add(Integer.valueOf(nwb.Db));
        hashSet.add(Integer.valueOf(nwb.Cb));
        hashSet.add(Integer.valueOf(nwb.Bb));
        hashSet.add(Integer.valueOf(nwb.Ab));
        hashSet.add(Integer.valueOf(nwb.Yc));
        hashSet.add(Integer.valueOf(nwb.Xc));
        hashSet.add(Integer.valueOf(nwb.Wc));
        hashSet.add(Integer.valueOf(nwb.Vc));
        hashSet.add(Integer.valueOf(nwb.dd));
        hashSet.add(Integer.valueOf(nwb.cd));
        hashSet.add(Integer.valueOf(nwb.bd));
        hashSet.add(Integer.valueOf(nwb.ad));
        hashSet.add(Integer.valueOf(nwb.sb));
        hashSet.add(Integer.valueOf(nwb.wb));
        hashSet.add(Integer.valueOf(nwb.vb));
        hashSet.add(Integer.valueOf(nwb.ub));
        hashSet.add(Integer.valueOf(nwb.rb));
        hashSet.add(Integer.valueOf(nwb.tb));
        hashSet.add(Integer.valueOf(nwb.ta));
        hashSet.add(Integer.valueOf(nwb.Uc));
        hashSet.add(Integer.valueOf(nwb.ra));
        hashSet.add(Integer.valueOf(nwb.o8));
        hashSet.add(Integer.valueOf(nwb.n8));
        hashSet.add(Integer.valueOf(nwb.m8));
        hashSet.add(Integer.valueOf(nwb.l8));
        hashSet.add(Integer.valueOf(nwb.k8));
        hashSet.add(Integer.valueOf(nwb.j8));
        hashSet.add(Integer.valueOf(nwb.i8));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.B8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final int b1(pa7 pa7Var) {
        vd2 vd2Var = this.K0;
        if (vd2Var != null) {
            vd2Var.vd = 0;
            vd2Var.wd = null;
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
    public final void c1(pa7 pa7Var) {
        int i;
        int i2;
        int indexOf;
        int p0;
        pa7 messageObject;
        ArrayList arrayList = this.q0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                eh1 eh1Var = this.F;
                int i3 = eh1Var.f;
                if (K0 >= i3 && K0 < eh1Var.h) {
                    pa7 pa7Var2 = (pa7) arrayList.get(K0 - i3);
                    if (pa7Var2.U != 1 && pa7Var2.M1() != 0 && !pa7Var2.r4()) {
                        i2 = K0 - this.F.f;
                        i = (pa7Var2.M1() < pa7Var.M1() ? 1 : 0) ^ 1;
                        this.E.b = i;
                        indexOf = arrayList.indexOf(pa7Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.E.b = i;
                            }
                            pg1 pg1Var = this.J0;
                            if (pg1Var != null) {
                                bm.r(pg1Var);
                                this.J0 = null;
                            }
                            this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.I0 = pa7Var.M1();
                            int indexOf2 = arrayList.indexOf(pa7Var) + this.F.f;
                            i1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof vd2) {
                                    pa7 messageObject2 = ((vd2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.M1() == pa7Var.M1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        b1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-bm.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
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
                                    if ((childAt instanceof pm1) && (messageObject = ((pm1) childAt).getMessageObject()) != null && messageObject.M1() == pa7Var.M1()) {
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
                                p0 = 0;
                            } else {
                                vd2 vd2Var = this.K0;
                                if (vd2Var == null) {
                                    vd2Var = new vd2(getParentActivity(), this.currentAccount);
                                    this.K0 = vd2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                vd2Var.h6 = chat != null;
                                vd2Var.m6 = we2.T(chat) && chat.megagroup;
                                p0 = this.K0.p0(pa7Var, null, false);
                            }
                            int max = Math.max(-bm.M(2.0f), (this.w.getMeasuredHeight() - p0) / 2);
                            b1(pa7Var);
                            gh1 gh1Var = this.M0;
                            gh1Var.a = pa7Var;
                            gh1Var.e = max;
                            z17 z17Var = this.E;
                            z17Var.b = i;
                            gh1Var.b = indexOf2;
                            gh1Var.d = max;
                            gh1Var.c = false;
                            z17Var.n(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(pa7Var);
        if (indexOf == -1) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new vd2(context, this.currentAccount));
            }
        }
        this.V = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        nwb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!bm.R1());
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 20));
        ca2 ca2Var = new ca2(context, null, false, null);
        this.J = ca2Var;
        xt1 xt1Var = ca2Var.h;
        if (xt1Var != null) {
            xt1Var.setTextSizePx(bm.M(17.5f));
        }
        xt1 xt1Var2 = ca2Var.r;
        if (xt1Var2 != null) {
            xt1Var2.setTextSizePx(bm.M(13.5f));
        }
        ca2Var.m0 = true;
        this.J.setOccupyStatusBar(!bm.R1());
        this.actionBar.addView(this.J, 0, k1f.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new z20(this, b2);
        this.O = a;
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        ca2 ca2Var2 = this.J;
        TLRPC.Chat chat = this.f;
        ca2Var2.setTitle(chat.title);
        this.J.setSubtitle(kh6.M0(2131751032, null));
        this.J.setChatAvatar(chat);
        xg1 xg1Var = new xg1(this, context);
        this.fragmentView = xg1Var;
        this.Y = xg1Var;
        xg1Var.setOccupyStatusBar(!bm.R1());
        this.Y.P(nwb.r0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        ym0 o = v2e.o(this.resourceProvider);
        sm0 sm0Var = this.c;
        aVar.T(sm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, k1f.e(-1, -2, 17));
        this.I.setOnTouchListener(new r8((byte) 24));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new h2a(this.M, this.Y, bm.M(12.0f), nwb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(R.drawable.large_log_actions);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, k1f.t(54, 54, 17, 16, 20, 16, -4));
        ac acVar = new ac(context, (byte) 14);
        this.M = acVar;
        acVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        ac acVar2 = this.M;
        int i2 = nwb.Zc;
        lxb.X(acVar2, i2, null);
        this.M.setPadding(bm.M(8.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        this.K.addView(this.M, k1f.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, k1f.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        cv cvVar = new cv((byte) 5, context, (Object) this);
        this.w = cvVar;
        cvVar.setOnItemClickListener(new a55(this, (byte) 13));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        cv cvVar2 = this.w;
        eh1 eh1Var = new eh1(this, context);
        this.F = eh1Var;
        cvVar2.setAdapter(eh1Var);
        this.w.setClipToPadding(false);
        cv cvVar3 = this.w;
        int i3 = bm.m;
        int i4 = this.e;
        cvVar3.setPadding(0, bm.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, bm.M(60.0f) + i4 + bm.n);
        cv cvVar4 = this.w;
        yg1 yg1Var = new yg1(this, this.w, this.resourceProvider);
        this.E0 = yg1Var;
        cvVar4.setItemAnimator(yg1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        xs xsVar = new xs(this);
        this.y = xsVar;
        xsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        z17 z17Var = new z17(this.w, this.y);
        this.E = z17Var;
        z17Var.n = new mg1(this);
        z17Var.r = this.M0;
        this.Y.addView(this.w, k1f.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        t02 t02Var = new t02(context);
        this.X = t02Var;
        t02Var.setup(this.b);
        this.X.setFadeZoneTop(bm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.m);
        this.X.setFadeHeightTop(bm.M(60.0f));
        this.X.setFadeZoneBottom(bm.M(7.0f) + bm.M(44.0f) + bm.M(9.0f) + bm.n);
        this.X.setFadeHeightBottom(bm.M(60.0f));
        this.Y.addView(this.X, k1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, k1f.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new h2a(this.r, this.Y, bm.M(18.0f), nwb.f2));
        this.n.addView(this.r, k1f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        this.s.setProgressColor(nwb.x0(null, i2, false));
        this.n.addView(this.s, k1f.e(32, 32, 17));
        pm1 pm1Var = new pm1(context);
        this.N = pm1Var;
        pm1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, k1f.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        iwb iwbVar = this.resourceProvider;
        qw1 qw1Var = new qw1(context, iwbVar, v2e.b(iwbVar), sm0Var);
        this.H = qw1Var;
        qw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-bm.n);
        this.H.c(4, true, false);
        qw1 qw1Var2 = this.H;
        qm0 c = qw1Var2.n.c(qw1Var2, null, false);
        c.q(qw1Var2.r);
        js8.r(c, bm.M(22.0f), 6.0f);
        qw1Var2.w = c;
        this.Y.addView(this.H, k1f.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: qg1
            public final /* synthetic */ hh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                hh1 hh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (hh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(hh1Var, hh1Var.w0, hh1Var.y0, hh1Var.f.megagroup);
                            mbVar.U0(hh1Var.v0);
                            mbVar.X1 = new mg1(hh1Var);
                            hh1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh1Var.getParentActivity());
                        boolean z = hh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(kh6.M0(2131750935, null));
                        } else {
                            deVar.U = bm.V2(kh6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                        deVar.S = kh6.M0(2131750933, null);
                        hh1Var.showDialog(deVar);
                        break;
                    default:
                        if (hh1Var.getParentActivity() != null) {
                            bm.w1(hh1Var.O.getSearchField());
                            hh1Var.showDialog((vy0) dk.o(hh1Var.getParentActivity(), new kg1(hh1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(bm.o());
        lxb.X(this.G, nwb.sf, null);
        this.G.setText(kh6.M0(2131745647, null));
        this.G.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        this.H.getContainer().addView(this.G, k1f.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) { // from class: qg1
            public final /* synthetic */ hh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                hh1 hh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (hh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(hh1Var, hh1Var.w0, hh1Var.y0, hh1Var.f.megagroup);
                            mbVar.U0(hh1Var.v0);
                            mbVar.X1 = new mg1(hh1Var);
                            hh1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh1Var.getParentActivity());
                        boolean z = hh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(kh6.M0(2131750935, null));
                        } else {
                            deVar.U = bm.V2(kh6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                        deVar.S = kh6.M0(2131750933, null);
                        hh1Var.showDialog(deVar);
                        break;
                    default:
                        if (hh1Var.getParentActivity() != null) {
                            bm.w1(hh1Var.O.getSearchField());
                            hh1Var.showDialog((vy0) dk.o(hh1Var.getParentActivity(), new kg1(hh1Var, (byte) 0), null).a);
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
        this.b0.setPadding(0, bm.M(3.0f), 0, 0);
        this.Y.addView(this.b0, k1f.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(R.drawable.msg_calendar);
        lxb.s(this.c0, nwb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, k1f.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: qg1
            public final /* synthetic */ hh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                hh1 hh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (hh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(hh1Var, hh1Var.w0, hh1Var.y0, hh1Var.f.megagroup);
                            mbVar.U0(hh1Var.v0);
                            mbVar.X1 = new mg1(hh1Var);
                            hh1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh1Var.getParentActivity());
                        boolean z = hh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(kh6.M0(2131750935, null));
                        } else {
                            deVar.U = bm.V2(kh6.M0(2131750934, null));
                        }
                        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                        deVar.S = kh6.M0(2131750933, null);
                        hh1Var.showDialog(deVar);
                        break;
                    default:
                        if (hh1Var.getParentActivity() != null) {
                            bm.w1(hh1Var.O.getSearchField());
                            hh1Var.showDialog((vy0) dk.o(hh1Var.getParentActivity(), new kg1(hh1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        qua quaVar = new qua(context);
        this.d0 = quaVar;
        lxb.W(quaVar, nwb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(bm.o());
        this.b0.addView(this.d0, k1f.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            bm.W3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            bm.W3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        cv cvVar5 = this.w;
        cvVar5.X1 = true;
        cvVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(bm.M(51.0f));
        this.Y.addView(this.x, k1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vd2 vd2Var;
        pa7 messageObject;
        vd2 vd2Var2;
        pa7 messageObject2;
        vd2 vd2Var3;
        pa7 messageObject3;
        boolean z;
        if (i == dv7.n4) {
            cv cvVar = this.w;
            if (cvVar != null) {
                cvVar.m1();
                return;
            }
            return;
        }
        if (i != dv7.j2) {
            if (i == dv7.h2 || i == dv7.i2) {
                cv cvVar2 = this.w;
                if (cvVar2 != null) {
                    int childCount = cvVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof vd2) && (messageObject = (vd2Var = (vd2) childAt).getMessageObject()) != null) {
                            if (pa7.R4(messageObject.k) || messageObject.J3()) {
                                vd2Var.P3(false, true, false);
                            } else if (messageObject.h4() && !MediaController.z().H(messageObject)) {
                                vd2Var.n0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != dv7.g2) {
                if (i != dv7.E4 || this.fragmentView == null) {
                    return;
                }
                this.Y.P(nwb.r0());
                this.r.invalidate();
                ac acVar = this.M;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.m1();
                return;
            }
            Integer num = (Integer) objArr[0];
            cv cvVar3 = this.w;
            if (cvVar3 != null) {
                int childCount2 = cvVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof vd2) && (messageObject2 = (vd2Var2 = (vd2) childAt2).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                        pa7 pa7Var = MediaController.z().v0;
                        if (pa7Var != null) {
                            messageObject2.b0 = pa7Var.b0;
                            messageObject2.i0 = pa7Var.i0;
                            messageObject2.j0 = pa7Var.j0;
                            vd2Var2.U3();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((pa7) objArr[0]).h4()) {
            MediaController.z().s0(N0(true), this.f0, this.e0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof vd2) {
                    vd2 vd2Var4 = (vd2) childAt3;
                    pa7 messageObject4 = vd2Var4.getMessageObject();
                    if (this.e0 != null && messageObject4.h4() && MediaController.z().H(messageObject4)) {
                        ImageReceiver photoImage = vd2Var4.getPhotoImage();
                        this.e0.setTranslationX(photoImage.L0);
                        this.e0.setTranslationY(vd2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
                        this.fragmentView.invalidate();
                        this.e0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.e0 != null) {
                pa7 pa7Var2 = MediaController.z().v0;
                if (z) {
                    MediaController.z().m0(true);
                } else {
                    this.e0.setTranslationY((-bm.u) - 100);
                    this.fragmentView.invalidate();
                    if (pa7Var2 != null && pa7Var2.h4() && (this.W || MediaController.z().I0 != null)) {
                        MediaController.z().m0(false);
                    }
                }
            }
        }
        cv cvVar4 = this.w;
        if (cvVar4 != null) {
            int childCount4 = cvVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof vd2) && (messageObject3 = (vd2Var3 = (vd2) childAt4).getMessageObject()) != null) {
                    if (pa7.R4(messageObject3.k) || messageObject3.J3()) {
                        vd2Var3.P3(false, true, false);
                    } else if (messageObject3.h4()) {
                        vd2Var3.n0(null, false);
                        if (!MediaController.z().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.H5();
                            vd2Var3.invalidate();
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
        xi7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        py5 py5Var = new py5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, we2.T(chat));
        py5Var.Z1 = new wg1(this);
        py5Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.V2(kh6.M0(2131747871, null)));
            return;
        }
        if (this.y0 != null || this.w0 != null) {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.V2(kh6.M0(2131747870, null)));
            return;
        }
        this.L.setVisibility(0);
        this.M.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        boolean z = this.f.megagroup;
        ac acVar = this.M;
        if (z) {
            SpannableStringBuilder V2 = bm.V2(kh6.M0(2131750970, null));
            f1(V2);
            acVar.setText(V2);
        } else {
            SpannableStringBuilder V22 = bm.V2(kh6.M0(2131750969, null));
            f1(V22);
            acVar.setText(V22);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ee));
        arrayList.add(new nxb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G8));
        arrayList.add(new nxb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.E8));
        arrayList.add(new nxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.F8));
        arrayList.add(new nxb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.A8));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Sb));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Nd));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Tb));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Vd));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Zb));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Wd));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.ac));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.nc));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.pc));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.oc));
        arrayList.add(new nxb(this.w, 0, new Class[]{vd2.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.gf));
        arrayList.add(new nxb(this.w, 131072, new Class[]{ah2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (mxb) null, nwb.xf));
        View view = this.r;
        int i = nwb.cd;
        arrayList.add(new nxb(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.M, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        return arrayList;
    }

    public final void h1() {
        cv cvVar = this.w;
        if (cvVar == null) {
            return;
        }
        int childCount = cvVar.getChildCount();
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
            if (childAt instanceof de2) {
                de2 de2Var = (de2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                de2Var.f = y;
                de2Var.h = backgroundSizeY;
            } else if (childAt instanceof vd2) {
                vd2 vd2Var = (vd2) childAt;
                int top = vd2Var.getTop();
                vd2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = vd2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                vd2Var.B3(i4, measuredHeight2 - i4, (this.Y.getHeightWithKeyboard() - bm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                pa7 messageObject = vd2Var.getMessageObject();
                if (this.e0 != null && messageObject.h4() && MediaController.z().H(messageObject)) {
                    ImageReceiver photoImage = vd2Var.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof pm1) {
                pm1 pm1Var = (pm1) childAt;
                pm1Var.i0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (pm1Var.Q()) {
                    pm1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof vd2) || (childAt instanceof pm1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                yg1 yg1Var = this.E0;
                if ((yg1Var == null || (!yg1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof pm1) && ((pm1) childAt).getMessageObject().l0) {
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
        kd kdVar = this.e0;
        if (kdVar != null) {
            if (z2) {
                MediaController.z().m0(true);
            } else {
                kdVar.setTranslationY((-bm.u) - 100);
                this.fragmentView.invalidate();
                pa7 pa7Var = MediaController.z().v0;
                if (pa7Var != null && pa7Var.h4() && this.W) {
                    MediaController.z().m0(false);
                }
            }
        }
        if (view != null) {
            this.N.g0((view instanceof vd2 ? ((vd2) view).getMessageObject() : ((pm1) view).getMessageObject()).k.date, false, true);
        }
        this.Q = false;
        if (!(view3 instanceof vd2) && !(view3 instanceof pm1)) {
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
        cv cvVar = this.w;
        if (cvVar != null) {
            int childCount = cvVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof vd2) {
                    vd2 vd2Var = (vd2) childAt;
                    pa7 messageObject = vd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            vd2Var.setDrawSelectionBackground(false);
                            vd2Var.j3(false, true);
                            vd2Var.l3(false, false, true);
                        }
                        vd2Var.setHighlighted(this.I0 != Integer.MAX_VALUE && messageObject.M1() == this.I0);
                        if (this.I0 != Integer.MAX_VALUE) {
                            pg1 pg1Var = this.J0;
                            if (pg1Var != null) {
                                bm.r(pg1Var);
                            }
                            pg1 pg1Var2 = new pg1(this, b);
                            this.J0 = pg1Var2;
                            bm.g3(pg1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.x0)) {
                            vd2Var.s3(null);
                        } else {
                            vd2Var.s3(this.x0);
                        }
                        vd2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof pm1) {
                    pm1 pm1Var = (pm1) childAt;
                    pm1Var.setMessageObject(pm1Var.getMessageObject());
                    pm1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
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
        dv7.e().b(this, dv7.n4);
        dv7.f(this.currentAccount).b(this, dv7.j2);
        dv7.f(this.currentAccount).b(this, dv7.i2);
        dv7.f(this.currentAccount).b(this, dv7.h2);
        dv7.f(this.currentAccount).b(this, dv7.g2);
        dv7.e().b(this, dv7.E4);
        X0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = xi7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = dv7.d3;
        byte b = 4;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new lg1(this, b)), this.classGuid);
        setBulletinDelegate(new zz(b));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.e().n(this, dv7.n4);
        dv7.f(this.currentAccount).n(this, dv7.j2);
        dv7.f(this.currentAccount).n(this, dv7.i2);
        dv7.f(this.currentAccount).n(this, dv7.h2);
        dv7.f(this.currentAccount).n(this, dv7.g2);
        dv7.e().n(this, dv7.E4);
        this.z0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        fh1 fh1Var = this.Y;
        if (fh1Var != null) {
            w4d w4dVar = fh1Var.w;
            if (w4dVar != null) {
                w4dVar.b(false);
            }
            fh1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        hl4 hl4Var = hl4.f;
        if (hl4Var == null || !hl4Var.a) {
            return;
        }
        hl4 r = hl4.r();
        if (r.a) {
            bd0 bd0Var = (bd0) r.d;
            int i = ld0.G;
            bd0Var.b(false);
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
        fh1 fh1Var = this.Y;
        if (fh1Var != null) {
            w4d w4dVar = fh1Var.w;
            if (w4dVar != null) {
                w4dVar.b(true);
            }
            fh1Var.G = false;
        }
        this.k0 = false;
        L0(false);
        if (this.l0) {
            this.l0 = false;
            eh1 eh1Var = this.F;
            if (eh1Var != null) {
                eh1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(nwb.x0(null, nwb.Zc, false));
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
