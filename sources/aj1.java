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
import org.telegram.tlgen.TLMethod_channels_getAdminLog;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_channels_reportAntiSpamFalsePositive;
import org.telegram.tlgen.TLMethod_users_getUsers;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class aj1 extends e implements f38 {
    public static int U0 = 10;
    public static final int[] V0 = {j38.V, j38.r, j38.s, j38.C, j38.I0};
    public String A0;
    public mv6 B0;
    public final rp C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final pi1 G0;
    public r97 H;
    public si1 H0;
    public xi1 I;
    public final ArrayList I0;
    public TextView J;
    public final mv6 J0;
    public fy1 K;
    public ni1 K0;
    public FrameLayout L;
    public int L0;
    public ec2 M;
    public ji1 M0;
    public LinearLayout N;
    public eg2 N0;
    public ImageView O;
    public int O0;
    public ac P;
    public final zi1 P0;
    public fo1 Q;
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
    public final mb5 a;
    public p22 a0;
    public final ko0 b;
    public yi1 b0;
    public final ko0 c;
    public fi7 c0;
    public final qx3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final TLRPC.Chat f;
    public ImageView f0;
    public p5b g0;
    public final ArrayList h;
    public me h0;
    public iz i0;
    public TextureView j0;
    private Path k0;
    public int l0;
    public int m0;
    public FrameLayout n;
    public boolean n0;
    public boolean o0;
    public final mv6 p0;
    public final mv6 q0;
    public View r;
    public final HashMap r0;
    public RadialProgressView s;
    public final ArrayList s0;
    public final ArrayList t0;
    public final HashSet u0;
    public boolean v0;
    public ew w;
    public boolean w0;
    public UndoView x;
    public boolean x0;
    public au y;
    public ArrayList y0;
    public TLRPC.TL_channelAdminLogEventsFilter z0;

    public aj1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new mv6();
        this.q0 = new mv6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new rp(V0);
        this.D0 = new HashMap();
        this.G0 = new pi1(this);
        this.I0 = new ArrayList();
        this.J0 = new mv6();
        this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.P0 = new zi1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        ka5 ka5Var = this.glassEngine;
        ka5Var.a = new gi1(this);
        mb5 mb5Var = new mb5();
        this.a = mb5Var;
        ko0 ko0Var = new ko0(mb5Var, mb5Var, mb5Var);
        this.b = ko0Var;
        ko0Var.j = ka5Var;
        if (Build.VERSION.SDK_INT < 31 || !yxa.f()) {
            this.d = null;
            this.e = 0;
            ko0 ko0Var2 = new ko0(mb5Var, mb5Var, mb5Var);
            this.c = ko0Var2;
            ko0Var2.j = this.glassEngine;
        } else {
            qx3 qx3Var = new qx3(false);
            this.d = qx3Var;
            this.glassEngine.a(qx3Var);
            lb5 lb5Var = new lb5(mb5Var);
            lb5Var.d = qx3Var;
            lb5Var.e = -3;
            lb5Var.f = mb5Var;
            if (ol6.e(262144)) {
                lb5 lb5Var2 = new lb5(mb5Var);
                lb5Var2.d = qx3Var;
                lb5Var2.e = -2;
                lb5Var2.f = mb5Var;
                ko0 ko0Var3 = new ko0(lb5Var2, lb5Var2, lb5Var2);
                this.c = ko0Var3;
                ko0Var3.j = this.glassEngine;
                int M = ol6.e(262144) ? cn.M(8.0f) : cn.M(48.0f);
                ko0Var3.d = M;
                ko0Var3.e = M;
                ko0Var3.k = true;
                this.e = 0;
            } else {
                ko0 ko0Var4 = new ko0(lb5Var, lb5Var, lb5Var);
                this.c = ko0Var4;
                ko0Var4.j = this.glassEngine;
                int M2 = ol6.e(262144) ? cn.M(8.0f) : cn.M(48.0f);
                ko0Var4.d = M2;
                ko0Var4.e = M2;
                this.e = cn.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static r99 X0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (pr2 pr2Var : (pr2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), pr2.class)) {
            if (pr2Var != null) {
                Drawable drawable = pr2Var.c;
                if (drawable instanceof r99) {
                    return (r99) drawable;
                }
            }
        }
        return null;
    }

    public static void l1(int i, fi7 fi7Var) {
        if (fi7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = fi7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = fi7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            fi7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = xo6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        fi7Var.w5();
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = cn.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            ay1.p();
            spannableStringBuilder.setSpan(ay1.g(cn.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final fi7 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        fi7 fi7Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            if (i >= arrayList2.size()) {
                fi7Var = null;
                break;
            }
            fi7Var = (fi7) arrayList2.get(i);
            if (fi7Var != null && fi7Var.U == fe2.b && fi7Var.J0 == j) {
                break;
            }
            i++;
        }
        if (fi7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((fi7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                tk4.g(e, true);
            }
            fi7Var = new fi7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j2));
        fi7Var.U = fe2.b;
        if (!z2 || arrayList.size() <= 1) {
            fi7Var.J0 = -1L;
        } else {
            fi7Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fi7.R5(xo6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new m20(b2)).distinct().map(new hi1(this, b)).filter(new zi(b2)).limit(4L).toArray())), "un1", a2));
        if (z2 && arrayList.size() > 1) {
            r99 X0 = X0(fi7Var.v);
            if (X0 == null) {
                X0 = new r99(xo6.M0(z ? 2131750959 : 2131750958, null));
                Typeface o = cn.o();
                jp jpVar = X0.a;
                jpVar.x(o);
                jpVar.w(cn.M(10.0f));
                if (X0.c != -1) {
                    X0.c = -1;
                    X0.invalidateSelf();
                }
                X0.a(503316480);
            } else {
                X0.a.t(xo6.M0(z ? 2131750959 : 2131750958, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), cn.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new pr2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        fi7Var.v = spannableStringBuilder;
        fi7 fi7Var2 = arrayList.size() > 0 ? (fi7) y50.g(1, arrayList) : null;
        if (fi7Var2 != null) {
            long j3 = fi7Var2.T;
            mv6 mv6Var = this.J0;
            if (!mv6Var.d(j3)) {
                long j4 = fi7Var2.T;
                int i2 = U0;
                U0 = i2 + 1;
                mv6Var.k(j4, Integer.valueOf(i2));
            }
            fi7Var.m1 = ((Integer) mv6Var.f(fi7Var2.T)).intValue();
        }
        return fi7Var;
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
        if (!chat.megagroup || this.y0 == null || !hh2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.y0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.y0.get(i);
            if (fi7.F1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void S0(fi7 fi7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xo6.M0(R.string.AppName, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
        if (fi7Var.D == 3) {
            efVar.X = xo6.M0(2131747744, null);
        } else {
            efVar.X = xo6.a0(null, null, 2131747771, fi7Var.I0().mime_type);
        }
        showDialog(efVar);
    }

    public final void T0(boolean z) {
        au auVar = this.y;
        if (auVar == null || this.n0) {
            return;
        }
        int K0 = auVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.I.getClass();
            if (K0 > (z ? 4 : 1) || this.w0 || this.v0) {
                return;
            }
            f1(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (x57.e0(r1.currentAccount).E0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (x57.e0(r1.currentAccount).R.containsKey(r10.short_name) == false) goto L89;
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
        TLRPC.User a2;
        aj1 aj1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        fi7 messageObject = view instanceof eg2 ? ((eg2) view).getMessageObject() : view instanceof fo1 ? ((fo1) view).getMessageObject() : null;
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
                if (fi7.d5(messageObject.k)) {
                    num = 5;
                } else if (messageObject.E4() || messageObject.T2()) {
                    num = 5;
                    TLRPC.InputStickerSet n1 = fi7.n1(messageObject.k);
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
                            boolean z2 = g41.a;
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
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.I0() != null || messageObject.U3() || fi7.X4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            ok4 fileLoader = aj1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (ok4.P(message2, false, true).exists()) {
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
            aj1Var.c0 = messageObject;
            if (aj1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            fi7 fi7Var = messageObject;
            TLRPC.Chat chat = aj1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        a66 a66Var = new a66(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().O0(chat.id), null, this, chat.id, false, hh2.V(chat));
                        a66Var.d2 = false;
                        a66Var.show();
                        return true;
                    }
                }
                aj1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != aj1Var.getMessagesController().R3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof fo1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = aj1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(aj1Var.getThemedColor(l8c.pj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, cn.M(10.0f), cn.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) xo6.M0(2131750918, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) xo6.M0(2131752454, null));
                        spannableStringBuilder.setSpan(new a61(aj1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        w51 I = d61.b0(aj1Var).I(R.raw.msg_antispam, xo6.M0(2131752397, null), cn.K2(xo6.M0(2131752398, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    y50.t(null, 2131745778, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            fi7 fi7Var2 = aj1Var.c0;
            if (fi7Var2.D == 0 || fi7Var2.z != null) {
                y50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = aj1Var.c0.L1;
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
                            showDialog(new iob(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        yp5 yp5Var = new yp5(chat.id, 0);
                        TLRPC.ChatFull O0 = aj1Var.getMessagesController().O0(chat.id);
                        if (O0 != null) {
                            yp5Var.q0(O0);
                            aj1Var.presentFragment(yp5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && hh2.y(13, chat)) {
                        pn2 pn2Var = new pn2(aj1Var.getParentActivity(), chat);
                        pn2Var.u1 = new li1(aj1Var);
                        aj1Var.showDialog(pn2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = aj1Var.c0.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && fi7.Y3(messageMedia.webpage.document)) {
                    y50.u(null, 2131745489, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    y50.t(null, 2131754170, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(xo6.M0(2131745490, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(xo6.M0(2131745012, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        y50.t(null, 2131754168, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(xo6.M0(2131745490, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(xo6.M0(2131745012, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        y50.u(null, 2131745488, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(xo6.M0(2131745490, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(xo6.M0(2131745012, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = aj1Var.c0.k;
                        if (fi7.r1(message3) == null || !fi7.Q3(fi7.r1(message3).document)) {
                            arrayList.add(xo6.M0(2131754362, null));
                        } else {
                            arrayList.add(xo6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = aj1Var.c0.k.media.user_id;
                        TLRPC.User a22 = j != 0 ? pq7.v1(aj1Var.currentAccount).a2(Long.valueOf(j)) : null;
                        if (a22 != null && a22.id != hwc.h(aj1Var.currentAccount).e() && j03.r(aj1Var.currentAccount).j0.get(Long.valueOf(a22.id)) == null) {
                            y50.t(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(aj1Var.c0.k.media.phone_number)) {
                            y50.u(null, 2131751690, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(xo6.M0(2131752577, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (fi7.X4(aj1Var.c0.k)) {
                y50.u(null, 2131745488, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(xo6.M0(2131745012, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (aj1Var.c0.U3()) {
                    y50.u(null, 2131745470, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(xo6.M0(2131745012, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (aj1Var.c0.I0() != null) {
                        if (fi7.Y3(aj1Var.c0.I0())) {
                            str2 = null;
                            y50.u(null, 2131745489, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        y50.u(str2, 2131745490, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(xo6.M0(2131745012, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        y50.u(null, 2131745488, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            ii1 ii1Var = new ii1(aj1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (hh2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = fi7Var.k) != null && message.from_id != null && (a2 = aj1Var.getMessagesController().a2(Long.valueOf(aj1Var.c0.k.from_id.user_id))) != null && !uwc.D(a2)) {
                    aj1Var.getMessagesController().L0(chat, a2, new dx0(aj1Var, arrayList, arrayList3, arrayList2, ii1Var, (byte) 2));
                    return true;
                }
            }
            ii1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        aj1Var.c0 = messageObject;
        if (aj1Var.getParentActivity() != null) {
        }
    }

    public final TextureView V0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.h0 == null) {
            me meVar = new me((byte) 7, (Context) getParentActivity(), (Object) this);
            this.h0 = meVar;
            meVar.setOutlineProvider(new tk((byte) 2));
            this.h0.setClipToOutline(true);
            this.h0.setWillNotDraw(false);
            this.h0.setVisibility(4);
            iz izVar = new iz(getParentActivity());
            this.i0 = izVar;
            izVar.setBackgroundColor(0);
            if (z) {
                this.h0.addView(this.i0, mgf.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, mgf.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            yi1 yi1Var = this.b0;
            me meVar2 = this.h0;
            int i = cn.u;
            yi1Var.addView(meVar2, 1, new FrameLayout.LayoutParams(i, i));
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
            fi7 fi7Var = (fi7) arrayList4.get(i);
            long j = (fi7Var == null || (tL_channelAdminLogEvent2 = fi7Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (fi7Var.m1 <= 0) {
                int i2 = U0;
                U0 = i2 + 1;
                fi7Var.m1 = i2;
            }
            int i3 = i + 1;
            fi7 fi7Var2 = i3 < arrayList4.size() ? (fi7) arrayList4.get(i3) : null;
            long j2 = (fi7Var2 == null || (tL_channelAdminLogEvent = fi7Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(fi7Var);
            } else {
                arrayList2.add(fi7Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = fi7Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((fi7) arrayList3.get(size2)).U == fe2.b; size2--) {
                    arrayList6.add((fi7) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    fi7 fi7Var3 = (fi7) y50.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.A0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(fi7Var3.T);
                    HashSet hashSet = this.u0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            l1(0, (fi7) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        l1(arrayList3.size() - 1, fi7Var3);
                        arrayList2.add(fi7Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = fi7Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        fi7Var3.M1 = true;
                        this.I.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.I.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = fi7Var.T;
                    fi7 Q0 = Q0(j3, fi7Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(Q0);
                }
                if (!arrayList6.isEmpty()) {
                    fi7 fi7Var4 = (fi7) y50.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(Q0(fi7Var4.T, fi7Var4.L1.user_id, arrayList6, true, false));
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
            this.V.addListener(new q01(this, (byte) 6));
            this.V.setStartDelay(500L);
            this.V.start();
        }
    }

    public final void Z0(int i) {
        qx3 qx3Var;
        if (Build.VERSION.SDK_INT < 31 || (qx3Var = this.d) == null) {
            return;
        }
        if (the.a(i, 4)) {
            ua5 e = this.glassEngine.e();
            e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
            qx3Var.h(e);
        }
        yi1 yi1Var = this.b0;
        Objects.requireNonNull(yi1Var);
        qx3Var.e(new ud0(yi1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [fi7, org.telegram.tgnet.TLRPC$ChannelParticipant] */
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
        TLRPC.Chat N0;
        File file;
        TLRPC.User a2;
        if (this.c0 == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        ni1 ni1Var = this.K0;
        if (ni1Var != null) {
            ni1Var.dismiss();
        }
        fi7 fi7Var = this.c0;
        if (fi7Var != null) {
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
                    String str = fi7Var.k.attachPath;
                    if (str != null && str.length() > 0 && !ds1.t(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        ok4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.c0.k;
                        fileLoader.getClass();
                        str = ok4.P(message, false, true).toString();
                    }
                    int i2 = this.c0.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || g41.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.c0 = null;
                            this.d0 = null;
                            return;
                        }
                        MediaController.b0(str, getParentActivity(), this.c0.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = fi7Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.c0.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        ok4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.c0.k;
                        fileLoader2.getClass();
                        File P = ok4.P(message2, false, true);
                        if (P.exists()) {
                            file = P;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            au auVar = this.y;
                            if (auVar != null) {
                                if (auVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.l0 = K0;
                                    eo9 eo9Var = (eo9) this.w.N(K0);
                                    if (eo9Var != null) {
                                        this.m0 = eo9Var.a.getTop();
                                    } else {
                                        this.l0 = -1;
                                    }
                                } else {
                                    this.l0 = -1;
                                }
                            }
                            k8c r = l8c.r(file, this.c0.M0(), null, true);
                            if (r != null) {
                                presentFragment(new hbc(r));
                            } else {
                                this.l0 = -1;
                                if (getParentActivity() == null) {
                                    this.c0 = null;
                                    this.d0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M0 = xo6.M0(R.string.AppName, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = xo6.M0(2131748839, null);
                                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                                showDialog(efVar);
                            }
                        } else if (xo6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M02 = xo6.M0(R.string.AppName, null);
                            ef efVar2 = alertDialog$Builder2.a;
                            efVar2.V = M02;
                            efVar2.X = xo6.M0(2131748840, null);
                            alertDialog$Builder2.j(xo6.M0(2131747393, null), null);
                            showDialog(efVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = fi7Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !ds1.t(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        ok4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.c0.k;
                        fileLoader3.getClass();
                        str3 = ok4.P(message3, false, true).toString();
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, xo6.M0(2131745012, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new iob(getParentActivity(), this, fi7.n1(this.c0.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !g41.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String D = ok4.D(this.c0.I0());
                                if (TextUtils.isEmpty(D)) {
                                    D = this.c0.W0();
                                }
                                String str4 = D;
                                String str5 = this.c0.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !ds1.t(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    ok4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.c0.k;
                                    fileLoader4.getClass();
                                    str5 = ok4.P(message4, false, true).toString();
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
                            pq7.v1(this.currentAccount).J4(this.c0, fi7Var.I0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.c0.k.media.user_id);
                                    bundle.putString("phone", this.c0.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new bz2(bundle));
                                    break;
                                case 16:
                                    cn.g(fi7Var.k.media.phone_number);
                                    d61.b0(this).i(xo6.M0(2131746857, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.c0.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        tk4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.d0 != null) {
                                                TLRPC.User a22 = getMessagesController().a2(Long.valueOf(km3.n(this.d0.peer)));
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
                                                getMessagesController().f5(chat.id, a22, null, this.d0.banned_rights, true, getFragmentForAlert(1), new h31(this, a22, (byte) 21));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            TLMethod_channels_reportAntiSpamFalsePositive tLMethod_channels_reportAntiSpamFalsePositive = new TLMethod_channels_reportAntiSpamFalsePositive();
                                            tLMethod_channels_reportAntiSpamFalsePositive.channel = getMessagesController().i1(chat.id);
                                            tLMethod_channels_reportAntiSpamFalsePositive.msg_id = this.c0.P1();
                                            getConnectionsManager().sendRequest(tLMethod_channels_reportAntiSpamFalsePositive, new fi1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().c0(chat.id, getMessagesController().p1(this.c0.k.from_id), false, new ji1(this, b));
                                            if ((this.c0.k.from_id instanceof TLRPC.TL_peerUser) && d61.a(this) && (a2 = getMessagesController().a2(Long.valueOf(this.c0.k.from_id.user_id))) != null) {
                                                d61.D(this, a2, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = fi7Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !ds1.t(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        ok4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.c0.k;
                        fileLoader5.getClass();
                        str6 = ok4.P(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || g41.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.c0 = null;
                        this.d0 = null;
                        return;
                    }
                    MediaController.b0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long d1 = fi7Var.d1();
                if (0 != d1) {
                    if (d1 > 0) {
                        TLRPC.User a23 = pq7.v1(this.currentAccount).a2(Long.valueOf(d1));
                        if (a23 != null) {
                            spannableStringBuilder.append((CharSequence) j03.m(0, a23.first_name, a23.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (d1 < 0 && (N0 = pq7.v1(this.currentAccount).N0(Long.valueOf(-d1))) != null) {
                        spannableStringBuilder.append((CharSequence) N0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(fi7Var.v)) {
                    spannableStringBuilder.append((CharSequence) fi7Var.k.message);
                } else {
                    spannableStringBuilder.append(fi7Var.v);
                }
                cn.g(spannableStringBuilder);
                d61.b0(this).i(xo6.M0(2131748225, null)).j();
            }
            this.c0 = r8;
            this.d0 = r8;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.qj));
        hashSet.add(Integer.valueOf(l8c.pj));
        hashSet.add(Integer.valueOf(l8c.oj));
        hashSet.add(Integer.valueOf(l8c.qf));
        hashSet.add(Integer.valueOf(l8c.pf));
        hashSet.add(Integer.valueOf(l8c.Ac));
        hashSet.add(Integer.valueOf(l8c.bf));
        hashSet.add(Integer.valueOf(l8c.Cc));
        hashSet.add(Integer.valueOf(l8c.Bc));
        hashSet.add(Integer.valueOf(l8c.df));
        hashSet.add(Integer.valueOf(l8c.cf));
        hashSet.add(Integer.valueOf(l8c.gd));
        hashSet.add(Integer.valueOf(l8c.Ue));
        hashSet.add(Integer.valueOf(l8c.fd));
        hashSet.add(Integer.valueOf(l8c.Te));
        hashSet.add(Integer.valueOf(l8c.Bb));
        hashSet.add(Integer.valueOf(l8c.zc));
        hashSet.add(Integer.valueOf(l8c.Ab));
        hashSet.add(Integer.valueOf(l8c.yc));
        hashSet.add(Integer.valueOf(l8c.Lb));
        hashSet.add(Integer.valueOf(l8c.Fd));
        hashSet.add(Integer.valueOf(l8c.ve));
        hashSet.add(Integer.valueOf(l8c.wc));
        hashSet.add(Integer.valueOf(l8c.ue));
        hashSet.add(Integer.valueOf(l8c.vc));
        hashSet.add(Integer.valueOf(l8c.te));
        hashSet.add(Integer.valueOf(l8c.uc));
        hashSet.add(Integer.valueOf(l8c.se));
        hashSet.add(Integer.valueOf(l8c.tc));
        hashSet.add(Integer.valueOf(l8c.re));
        hashSet.add(Integer.valueOf(l8c.sc));
        hashSet.add(Integer.valueOf(l8c.qe));
        hashSet.add(Integer.valueOf(l8c.rc));
        hashSet.add(Integer.valueOf(l8c.pe));
        hashSet.add(Integer.valueOf(l8c.qc));
        hashSet.add(Integer.valueOf(l8c.oe));
        hashSet.add(Integer.valueOf(l8c.pc));
        hashSet.add(Integer.valueOf(l8c.ne));
        hashSet.add(Integer.valueOf(l8c.oc));
        hashSet.add(Integer.valueOf(l8c.me));
        hashSet.add(Integer.valueOf(l8c.nc));
        hashSet.add(Integer.valueOf(l8c.le));
        hashSet.add(Integer.valueOf(l8c.mc));
        hashSet.add(Integer.valueOf(l8c.ke));
        hashSet.add(Integer.valueOf(l8c.lc));
        hashSet.add(Integer.valueOf(l8c.je));
        hashSet.add(Integer.valueOf(l8c.kc));
        hashSet.add(Integer.valueOf(l8c.ge));
        hashSet.add(Integer.valueOf(l8c.ie));
        hashSet.add(Integer.valueOf(l8c.he));
        hashSet.add(Integer.valueOf(l8c.fe));
        hashSet.add(Integer.valueOf(l8c.gc));
        hashSet.add(Integer.valueOf(l8c.ee));
        hashSet.add(Integer.valueOf(l8c.fc));
        hashSet.add(Integer.valueOf(l8c.de));
        hashSet.add(Integer.valueOf(l8c.ec));
        hashSet.add(Integer.valueOf(l8c.ce));
        hashSet.add(Integer.valueOf(l8c.Wb));
        hashSet.add(Integer.valueOf(l8c.ae));
        hashSet.add(Integer.valueOf(l8c.Yb));
        hashSet.add(Integer.valueOf(l8c.Zd));
        hashSet.add(Integer.valueOf(l8c.dc));
        hashSet.add(Integer.valueOf(l8c.Yd));
        hashSet.add(Integer.valueOf(l8c.Vd));
        hashSet.add(Integer.valueOf(l8c.cc));
        hashSet.add(Integer.valueOf(l8c.Ud));
        hashSet.add(Integer.valueOf(l8c.bc));
        hashSet.add(Integer.valueOf(l8c.Td));
        hashSet.add(Integer.valueOf(l8c.Sd));
        hashSet.add(Integer.valueOf(l8c.Sb));
        hashSet.add(Integer.valueOf(l8c.Od));
        hashSet.add(Integer.valueOf(l8c.Rb));
        hashSet.add(Integer.valueOf(l8c.Nd));
        hashSet.add(Integer.valueOf(l8c.Md));
        hashSet.add(Integer.valueOf(l8c.Qb));
        hashSet.add(Integer.valueOf(l8c.Ld));
        hashSet.add(Integer.valueOf(l8c.Pb));
        hashSet.add(Integer.valueOf(l8c.Kd));
        hashSet.add(Integer.valueOf(l8c.Ob));
        hashSet.add(Integer.valueOf(l8c.Jd));
        hashSet.add(Integer.valueOf(l8c.Id));
        hashSet.add(Integer.valueOf(l8c.Gd));
        hashSet.add(Integer.valueOf(l8c.Cd));
        hashSet.add(Integer.valueOf(l8c.Kb));
        hashSet.add(Integer.valueOf(l8c.Bd));
        hashSet.add(Integer.valueOf(l8c.Jb));
        hashSet.add(Integer.valueOf(l8c.zd));
        hashSet.add(Integer.valueOf(l8c.yd));
        hashSet.add(Integer.valueOf(l8c.xd));
        hashSet.add(Integer.valueOf(l8c.wd));
        hashSet.add(Integer.valueOf(l8c.Ib));
        hashSet.add(Integer.valueOf(l8c.vd));
        hashSet.add(Integer.valueOf(l8c.ud));
        hashSet.add(Integer.valueOf(l8c.td));
        hashSet.add(Integer.valueOf(l8c.rd));
        hashSet.add(Integer.valueOf(l8c.qd));
        hashSet.add(Integer.valueOf(l8c.ka));
        hashSet.add(Integer.valueOf(l8c.l7));
        hashSet.add(Integer.valueOf(l8c.tb));
        hashSet.add(Integer.valueOf(l8c.pd));
        hashSet.add(Integer.valueOf(l8c.od));
        hashSet.add(Integer.valueOf(l8c.Hb));
        hashSet.add(Integer.valueOf(l8c.Gb));
        hashSet.add(Integer.valueOf(l8c.nd));
        hashSet.add(Integer.valueOf(l8c.md));
        hashSet.add(Integer.valueOf(l8c.ld));
        hashSet.add(Integer.valueOf(l8c.Fb));
        hashSet.add(Integer.valueOf(l8c.Eb));
        hashSet.add(Integer.valueOf(l8c.kd));
        hashSet.add(Integer.valueOf(l8c.jd));
        hashSet.add(Integer.valueOf(l8c.id));
        hashSet.add(Integer.valueOf(l8c.Db));
        hashSet.add(Integer.valueOf(l8c.Cb));
        hashSet.add(Integer.valueOf(l8c.dd));
        hashSet.add(Integer.valueOf(l8c.xb));
        hashSet.add(Integer.valueOf(l8c.wb));
        hashSet.add(Integer.valueOf(l8c.vb));
        hashSet.add(Integer.valueOf(l8c.ub));
        hashSet.add(Integer.valueOf(l8c.Sc));
        hashSet.add(Integer.valueOf(l8c.Rc));
        hashSet.add(Integer.valueOf(l8c.Qc));
        hashSet.add(Integer.valueOf(l8c.Pc));
        hashSet.add(Integer.valueOf(l8c.Xc));
        hashSet.add(Integer.valueOf(l8c.Wc));
        hashSet.add(Integer.valueOf(l8c.Vc));
        hashSet.add(Integer.valueOf(l8c.Uc));
        hashSet.add(Integer.valueOf(l8c.mb));
        hashSet.add(Integer.valueOf(l8c.qb));
        hashSet.add(Integer.valueOf(l8c.pb));
        hashSet.add(Integer.valueOf(l8c.ob));
        hashSet.add(Integer.valueOf(l8c.lb));
        hashSet.add(Integer.valueOf(l8c.nb));
        hashSet.add(Integer.valueOf(l8c.na));
        hashSet.add(Integer.valueOf(l8c.Oc));
        hashSet.add(Integer.valueOf(l8c.la));
        hashSet.add(Integer.valueOf(l8c.i8));
        hashSet.add(Integer.valueOf(l8c.h8));
        hashSet.add(Integer.valueOf(l8c.g8));
        hashSet.add(Integer.valueOf(l8c.f8));
        hashSet.add(Integer.valueOf(l8c.e8));
        hashSet.add(Integer.valueOf(l8c.d8));
        hashSet.add(Integer.valueOf(l8c.c8));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.v8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        ArrayList arrayList4 = arrayList;
        if (arrayList4.isEmpty() || getParentActivity() == null) {
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, getResourceProvider(), getParentActivity());
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(cn.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        n9c.h(l8c.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), mgf.o(-1, 8));
            } else {
                c8 c8Var = new c8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                c8Var.setMinimumWidth(cn.M(200.0f));
                c8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    c8Var.d(getThemedColor(l8c.k7), getThemedColor(l8c.j7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8Var.setOnClickListener(new eh((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        mi1 mi1Var = new mi1(this, this.b0.getContext(), (byte) 0);
        mi1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, mgf.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        mi1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ni1 ni1Var = new ni1(this, mi1Var);
        this.K0 = ni1Var;
        ni1Var.e = true;
        ni1Var.c = (short) 220;
        ni1Var.setOutsideTouchable(true);
        this.K0.setClippingEnabled(true);
        this.K0.setAnimationStyle(R.style.PopupContextAnimation);
        this.K0.setFocusable(true);
        mi1Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
        this.K0.setInputMethodMode(2);
        this.K0.setSoftInputMode(48);
        this.K0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - mi1Var.getMeasuredWidth()) + rect.left) - cn.M(28.0f);
        if (left < cn.M(6.0f)) {
            left = cn.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - cn.M(6.0f)) - mi1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - cn.M(6.0f)) - mi1Var.getMeasuredWidth();
        }
        if (cn.S1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.b0.getHeight();
        int M = cn.M(48.0f) + mi1Var.getMeasuredHeight();
        int J = this.b0.J();
        if (J > cn.M(20.0f)) {
            height += J;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > cn.M(240.0f)) {
                i += cn.M(240.0f) - M;
            }
            if (i < this.w.getY() + cn.M(24.0f)) {
                i = (int) (this.w.getY() + cn.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - cn.M(8.0f)) {
                    i = i3 - cn.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : cn.m;
        }
        mi1Var.setMaxHeight(height - i);
        this.K0.showAtLocation(this.w, 51, left, i);
        this.K0.b();
    }

    public final void c1(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull O0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().o4(tL_channels_channelParticipants.users, false);
            getMessagesController().h4(tL_channels_channelParticipants.chats, false);
            this.y0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (O0 = getMessagesController().O0(chat.id)) != null && O0.antispam) {
                oi1 oi1Var = new oi1();
                oi1Var.user_id = getMessagesController().R3;
                oi1Var.peer = getMessagesController().B1(oi1Var.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().a2(Long.valueOf(j)) == null) {
                    TLMethod_users_getUsers tLMethod_users_getUsers = new TLMethod_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tLMethod_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_users_getUsers, new fi1(this, (byte) 1));
                }
                this.y0.add(0, oi1Var);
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
                arrayList.add(new eg2(context, this.currentAccount));
            }
        }
        this.Y = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        l8c.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!cn.S1());
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        ec2 ec2Var = new ec2(context, null, false, null);
        this.M = ec2Var;
        kv1 kv1Var = ec2Var.h;
        if (kv1Var != null) {
            kv1Var.setTextSizePx(cn.M(17.5f));
        }
        kv1 kv1Var2 = ec2Var.r;
        if (kv1Var2 != null) {
            kv1Var2.setTextSizePx(cn.M(13.5f));
        }
        ec2Var.p0 = true;
        this.M.setOccupyStatusBar(!cn.S1());
        this.actionBar.addView(this.M, 0, mgf.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.y().a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new j40(this, b2);
        this.R = a;
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        ec2 ec2Var2 = this.M;
        TLRPC.Chat chat = this.f;
        ec2Var2.setTitle(chat.title);
        this.M.setSubtitle(xo6.M0(2131750997, null));
        this.M.setChatAvatar(chat);
        ri1 ri1Var = new ri1(this, context);
        this.fragmentView = ri1Var;
        this.b0 = ri1Var;
        ri1Var.setOccupyStatusBar(!cn.S1());
        this.b0.O(l8c.q0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        qo0 p = fie.p(this.resourceProvider);
        ko0 ko0Var = this.c;
        aVar.T(ko0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, mgf.e(-1, -2, 17));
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
        this.N.addView(this.O, mgf.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new ac(context, (byte) 14);
        this.N.setBackground(l8c.f0(cn.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        ac acVar = this.P;
        int i2 = l8c.Tc;
        n9c.X(acVar, i2, null);
        this.P.setPadding(cn.M(8.0f), cn.M(5.0f), cn.M(8.0f), cn.M(5.0f));
        this.N.addView(this.P, mgf.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, mgf.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        ew ewVar = new ew((byte) 5, context, (Object) this);
        this.w = ewVar;
        ewVar.setOnItemClickListener(new ew6(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        ew ewVar2 = this.w;
        xi1 xi1Var = new xi1(this, context);
        this.I = xi1Var;
        ewVar2.setAdapter(xi1Var);
        this.w.setClipToPadding(false);
        ew ewVar3 = this.w;
        int i3 = cn.m;
        int i4 = this.e;
        ewVar3.setPadding(0, cn.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, cn.M(60.0f) + i4 + cn.n);
        ew ewVar4 = this.w;
        si1 si1Var = new si1(this, this.w, this.resourceProvider);
        this.H0 = si1Var;
        ewVar4.setItemAnimator(si1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        au auVar = new au(this);
        this.y = auVar;
        auVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        r97 r97Var = new r97(this.w, this.y);
        this.H = r97Var;
        r97Var.h = new gi1(this);
        r97Var.i = this.P0;
        this.b0.addView(this.w, mgf.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        p22 p22Var = new p22(context);
        this.a0 = p22Var;
        p22Var.setup(this.b);
        this.a0.setFadeZoneTop(cn.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cn.m);
        this.a0.setFadeHeightTop(cn.M(60.0f));
        this.a0.setFadeZoneBottom(cn.M(7.0f) + cn.M(44.0f) + cn.M(9.0f) + cn.n);
        this.a0.setFadeHeightBottom(cn.M(60.0f));
        this.b0.addView(this.a0, mgf.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, mgf.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(l8c.f0(cn.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, mgf.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(cn.M(28.0f));
        this.s.setProgressColor(l8c.v0(null, i2, false));
        this.n.addView(this.s, mgf.e(32, 32, 17));
        fo1 fo1Var = new fo1(context);
        this.Q = fo1Var;
        fo1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, mgf.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        h8c h8cVar = this.resourceProvider;
        fy1 fy1Var = new fy1(context, h8cVar, fie.b(h8cVar), ko0Var);
        this.K = fy1Var;
        fy1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-cn.n);
        this.K.c(4, true, false);
        fy1 fy1Var2 = this.K;
        io0 c = fy1Var2.n.c(fy1Var2, null, false);
        c.q(fy1Var2.r);
        j19.s(c, cn.M(22.0f), 6.0f);
        fy1Var2.w = c;
        this.b0.addView(this.K, mgf.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: ki1
            public final /* synthetic */ aj1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                aj1 aj1Var = this.b;
                switch (b4) {
                    case 0:
                        if (aj1Var.getParentActivity() != null) {
                            mb mbVar = new mb(aj1Var, aj1Var.z0, aj1Var.B0, aj1Var.f.megagroup);
                            mbVar.V0(aj1Var.y0);
                            mbVar.a2 = new gi1(aj1Var);
                            aj1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(aj1Var.getParentActivity());
                        boolean z = aj1Var.f.megagroup;
                        ef efVar = alertDialog$Builder.a;
                        if (z) {
                            efVar.X = cn.W2(xo6.M0(2131750900, null));
                        } else {
                            efVar.X = cn.W2(xo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                        efVar.V = xo6.M0(2131750898, null);
                        aj1Var.showDialog(efVar);
                        break;
                    default:
                        if (aj1Var.getParentActivity() != null) {
                            cn.x1(aj1Var.R.getSearchField());
                            aj1Var.showDialog((i01) el.o(aj1Var.getParentActivity(), new ei1(aj1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(cn.o());
        n9c.X(this.J, l8c.mf, null);
        this.J.setText(xo6.M0(2131745542, null));
        this.J.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        this.K.getContainer().addView(this.J, mgf.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) { // from class: ki1
            public final /* synthetic */ aj1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                aj1 aj1Var = this.b;
                switch (b4) {
                    case 0:
                        if (aj1Var.getParentActivity() != null) {
                            mb mbVar = new mb(aj1Var, aj1Var.z0, aj1Var.B0, aj1Var.f.megagroup);
                            mbVar.V0(aj1Var.y0);
                            mbVar.a2 = new gi1(aj1Var);
                            aj1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(aj1Var.getParentActivity());
                        boolean z = aj1Var.f.megagroup;
                        ef efVar = alertDialog$Builder.a;
                        if (z) {
                            efVar.X = cn.W2(xo6.M0(2131750900, null));
                        } else {
                            efVar.X = cn.W2(xo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                        efVar.V = xo6.M0(2131750898, null);
                        aj1Var.showDialog(efVar);
                        break;
                    default:
                        if (aj1Var.getParentActivity() != null) {
                            cn.x1(aj1Var.R.getSearchField());
                            aj1Var.showDialog((i01) el.o(aj1Var.getParentActivity(), new ei1(aj1Var, (byte) 0), null).b);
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
        this.e0.setPadding(0, cn.M(3.0f), 0, 0);
        this.b0.addView(this.e0, mgf.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(R.drawable.msg_calendar);
        n9c.s(this.f0, l8c.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, mgf.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: ki1
            public final /* synthetic */ aj1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                aj1 aj1Var = this.b;
                switch (b4) {
                    case 0:
                        if (aj1Var.getParentActivity() != null) {
                            mb mbVar = new mb(aj1Var, aj1Var.z0, aj1Var.B0, aj1Var.f.megagroup);
                            mbVar.V0(aj1Var.y0);
                            mbVar.a2 = new gi1(aj1Var);
                            aj1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(aj1Var.getParentActivity());
                        boolean z = aj1Var.f.megagroup;
                        ef efVar = alertDialog$Builder.a;
                        if (z) {
                            efVar.X = cn.W2(xo6.M0(2131750900, null));
                        } else {
                            efVar.X = cn.W2(xo6.M0(2131750899, null));
                        }
                        alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                        efVar.V = xo6.M0(2131750898, null);
                        aj1Var.showDialog(efVar);
                        break;
                    default:
                        if (aj1Var.getParentActivity() != null) {
                            cn.x1(aj1Var.R.getSearchField());
                            aj1Var.showDialog((i01) el.o(aj1Var.getParentActivity(), new ei1(aj1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        p5b p5bVar = new p5b(context);
        this.g0 = p5bVar;
        n9c.W(p5bVar, l8c.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(cn.o());
        this.e0.addView(this.g0, mgf.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.I.D(true);
        if (this.w0 && this.s0.isEmpty()) {
            cn.X3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            cn.X3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.L);
        }
        ew ewVar5 = this.w;
        ewVar5.a2 = true;
        ewVar5.b2 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(cn.M(51.0f));
        this.b0.addView(this.x, mgf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        fi7 fi7Var;
        int i = 0;
        this.H0.N = false;
        i1(false);
        pq7.v1(this.currentAccount).o4(tL_channels_adminLogResults.users, false);
        pq7.v1(this.currentAccount).h4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = this.s0;
        int i2 = 0;
        boolean z = false;
        while (true) {
            b = 1;
            if (i2 >= tL_channels_adminLogResults.events.size()) {
                break;
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent = tL_channels_adminLogResults.events.get(i2);
            long j = tL_channelAdminLogEvent.id;
            mv6 mv6Var = this.p0;
            if (mv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent.id);
                fi7 fi7Var2 = new fi7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.r0, this.f, this.X, false);
                if (fi7Var2.U != fe2.y) {
                    mv6Var.k(tL_channelAdminLogEvent.id, fi7Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            fi7 fi7Var3 = (fi7) arrayList.get(size);
            if (fi7Var3 != null && fi7Var3.U != fe2.a && fi7Var3.P1() >= 0) {
                this.q0.k(fi7Var3.P1(), fi7Var3);
            }
            if (fi7Var3 != null && (message = fi7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            fi7Var = null;
                            break;
                        }
                        if (size != i3) {
                            fi7Var = (fi7) arrayList.get(i3);
                            if (fi7Var.U != fe2.b && fi7Var.P1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (fi7Var != null) {
                        fi7Var3.C = fi7Var;
                    }
                }
                arrayList2.add(fi7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            x57.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new ji1(this, b), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        cn.X3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        xi1 xi1Var = this.I;
        if (xi1Var != null) {
            xi1Var.f();
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            if (this.t0.isEmpty() && TextUtils.isEmpty(this.A0)) {
                i = 8;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        eg2 eg2Var;
        fi7 messageObject;
        eg2 eg2Var2;
        fi7 messageObject2;
        eg2 eg2Var3;
        fi7 messageObject3;
        boolean z;
        if (i == j38.r4) {
            ew ewVar = this.w;
            if (ewVar != null) {
                ewVar.n1();
                return;
            }
            return;
        }
        if (i != j38.j2) {
            if (i == j38.h2 || i == j38.i2) {
                ew ewVar2 = this.w;
                if (ewVar2 != null) {
                    int childCount = ewVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof eg2) && (messageObject = (eg2Var = (eg2) childAt).getMessageObject()) != null) {
                            if (fi7.d5(messageObject.k) || messageObject.U3()) {
                                eg2Var.h4(false, true, false);
                            } else if (messageObject.s4() && !MediaController.x().H(messageObject)) {
                                eg2Var.o0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != j38.g2) {
                if (i != j38.I4 || this.fragmentView == null) {
                    return;
                }
                this.b0.O(l8c.q0());
                this.r.invalidate();
                ac acVar = this.P;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.n1();
                return;
            }
            Integer num = (Integer) objArr[0];
            ew ewVar3 = this.w;
            if (ewVar3 != null) {
                int childCount2 = ewVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof eg2) && (messageObject2 = (eg2Var2 = (eg2) childAt2).getMessageObject()) != null && messageObject2.i1() == num.intValue()) {
                        fi7 fi7Var = MediaController.x().y0;
                        if (fi7Var != null) {
                            messageObject2.b0 = fi7Var.b0;
                            messageObject2.i0 = fi7Var.i0;
                            messageObject2.j0 = fi7Var.j0;
                            eg2Var2.n4();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((fi7) objArr[0]).s4()) {
            MediaController.x().o0(V0(true), this.i0, this.h0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof eg2) {
                    eg2 eg2Var4 = (eg2) childAt3;
                    fi7 messageObject4 = eg2Var4.getMessageObject();
                    if (this.h0 != null && messageObject4.s4() && MediaController.x().H(messageObject4)) {
                        ImageReceiver photoImage = eg2Var4.getPhotoImage();
                        this.h0.setTranslationX(photoImage.O0);
                        this.h0.setTranslationY(eg2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
                        this.fragmentView.invalidate();
                        this.h0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.h0 != null) {
                fi7 fi7Var2 = MediaController.x().y0;
                if (z) {
                    MediaController.x().i0(true);
                } else {
                    this.h0.setTranslationY((-cn.u) - 100);
                    this.fragmentView.invalidate();
                    if (fi7Var2 != null && fi7Var2.s4() && (this.Z || MediaController.x().L0 != null)) {
                        MediaController.x().i0(false);
                    }
                }
            }
        }
        ew ewVar4 = this.w;
        if (ewVar4 != null) {
            int childCount4 = ewVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof eg2) && (messageObject3 = (eg2Var3 = (eg2) childAt4).getMessageObject()) != null) {
                    if (fi7.d5(messageObject3.k) || messageObject3.U3()) {
                        eg2Var3.h4(false, true, false);
                    } else if (messageObject3.s4()) {
                        eg2Var3.o0(null, false);
                        if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.T5();
                            eg2Var3.invalidate();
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

    public final void e1(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.x0 = false;
        this.H0.N = false;
        i1(false);
        pq7.v1(this.currentAccount).o4(tL_channels_adminLogResults.users, false);
        pq7.v1(this.currentAccount).h4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            mv6 mv6Var = this.p0;
            if (mv6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent2.id);
                fi7 fi7Var = new fi7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.X, false);
                if (fi7Var.U != fe2.y && (((tL_channelAdminLogEvent = fi7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !mv6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.s0.add(0, fi7Var);
                    mv6Var.k(tL_channelAdminLogEvent2.id, fi7Var);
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
        xi1 xi1Var;
        if (this.w0) {
            return;
        }
        ArrayList arrayList = this.s0;
        if (z) {
            this.S = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                cn.X3(frameLayout, true, 0.3f, true, true);
                this.L.setVisibility(4);
                this.w.setEmptyView(null);
            }
            this.p0.b();
            arrayList.clear();
            this.r0.clear();
            W0();
        }
        this.w0 = true;
        TLMethod_channels_getAdminLog tLMethod_channels_getAdminLog = new TLMethod_channels_getAdminLog();
        tLMethod_channels_getAdminLog.channel = pq7.j1(this.f);
        tLMethod_channels_getAdminLog.q = this.A0;
        tLMethod_channels_getAdminLog.limit = 50;
        if (z || arrayList.isEmpty()) {
            tLMethod_channels_getAdminLog.max_id = 0L;
        } else {
            tLMethod_channels_getAdminLog.max_id = this.S;
        }
        tLMethod_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.z0;
        if (tL_channelAdminLogEventsFilter != null) {
            tLMethod_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        if (this.B0 != null) {
            tLMethod_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                tLMethod_channels_getAdminLog.admins.add(pq7.v1(this.currentAccount).t1((TLRPC.User) this.B0.n(i)));
            }
        }
        o1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getAdminLog, new fi1(this, (byte) 3));
        if (!z || (xi1Var = this.I) == null) {
            return;
        }
        xi1Var.f();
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
        arrayList.add(new p9c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.ye));
        arrayList.add(new p9c(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A8));
        arrayList.add(new p9c(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.y8));
        arrayList.add(new p9c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.z8));
        arrayList.add(new p9c(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.u8));
        arrayList.add(new p9c(this.w, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Mb));
        arrayList.add(new p9c(this.w, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Hd));
        arrayList.add(new p9c(this.w, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Nb));
        arrayList.add(new p9c(this.w, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Pd));
        arrayList.add(new p9c(this.w, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Tb));
        arrayList.add(new p9c(this.w, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Qd));
        arrayList.add(new p9c(this.w, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.Ub));
        arrayList.add(new p9c(this.w, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.hc));
        arrayList.add(new p9c(this.w, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.jc));
        arrayList.add(new p9c(this.w, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.ic));
        arrayList.add(new p9c(this.w, 0, new Class[]{eg2.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.af));
        arrayList.add(new p9c(this.w, 131072, new Class[]{qj2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (o9c) null, l8c.rf));
        View view = this.r;
        int i = l8c.Wc;
        arrayList.add(new p9c(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.P, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        TLMethod_channels_getAdminLog tLMethod_channels_getAdminLog = new TLMethod_channels_getAdminLog();
        tLMethod_channels_getAdminLog.channel = pq7.j1(this.f);
        tLMethod_channels_getAdminLog.q = this.A0;
        tLMethod_channels_getAdminLog.limit = 10;
        tLMethod_channels_getAdminLog.max_id = 0L;
        tLMethod_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.z0;
        if (tL_channelAdminLogEventsFilter != null) {
            tLMethod_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        byte b = 0;
        if (this.B0 != null) {
            tLMethod_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                tLMethod_channels_getAdminLog.admins.add(pq7.v1(this.currentAccount).t1((TLRPC.User) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getAdminLog, new fi1(this, b));
    }

    public final void i1(boolean z) {
        ew ewVar = this.w;
        if (ewVar == null || this.y == null || ewVar.getChildCount() <= 0) {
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
            this.Q0 = view instanceof eg2 ? ((eg2) view).getMessageObject().T : view instanceof fo1 ? ((fo1) view).getMessageObject().T : 0L;
            this.R0 = i2;
            this.S0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(fi7 fi7Var) {
        eg2 eg2Var = this.N0;
        if (eg2Var != null) {
            eg2Var.ie = 0;
            eg2Var.je = null;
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
    public final void k1(fi7 fi7Var) {
        int i;
        int i2;
        int indexOf;
        int q0;
        fi7 messageObject;
        ArrayList arrayList = this.t0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                xi1 xi1Var = this.I;
                int i3 = xi1Var.f;
                if (K0 >= i3 && K0 < xi1Var.h) {
                    fi7 fi7Var2 = (fi7) arrayList.get(K0 - i3);
                    if (fi7Var2.U != fe2.b && fi7Var2.P1() != 0 && !fi7Var2.C4()) {
                        i2 = K0 - this.I.f;
                        i = (fi7Var2.P1() < fi7Var.P1() ? 1 : 0) ^ 1;
                        this.H.b = i;
                        indexOf = arrayList.indexOf(fi7Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.H.b = i;
                            }
                            ji1 ji1Var = this.M0;
                            if (ji1Var != null) {
                                cn.r(ji1Var);
                                this.M0 = null;
                            }
                            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.L0 = fi7Var.P1();
                            int indexOf2 = arrayList.indexOf(fi7Var) + this.I.f;
                            q1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof eg2) {
                                    fi7 messageObject2 = ((eg2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.P1() == fi7Var.P1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        j1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-cn.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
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
                                    if ((childAt instanceof fo1) && (messageObject = ((fo1) childAt).getMessageObject()) != null && messageObject.P1() == fi7Var.P1()) {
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
                                eg2 eg2Var = this.N0;
                                if (eg2Var == null) {
                                    eg2Var = new eg2(getParentActivity(), this.currentAccount);
                                    this.N0 = eg2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                eg2Var.l6 = chat != null;
                                eg2Var.q6 = hh2.T(chat) && chat.megagroup;
                                q0 = this.N0.q0(fi7Var, null, false);
                            }
                            int max = Math.max(-cn.M(2.0f), (this.w.getMeasuredHeight() - q0) / 2);
                            j1(fi7Var);
                            zi1 zi1Var = this.P0;
                            zi1Var.a = fi7Var;
                            zi1Var.e = max;
                            r97 r97Var = this.H;
                            r97Var.b = i;
                            zi1Var.b = indexOf2;
                            zi1Var.d = max;
                            zi1Var.c = false;
                            r97Var.d(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(fi7Var);
        if (indexOf == -1) {
        }
    }

    public final void m1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        pq7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull O0 = messagesController.O0(chat.id);
        a66 a66Var = new a66(this.b0.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, O0, hashMap, this, O0.id, false, hh2.T(chat));
        a66Var.c2 = new qi1(this);
        a66Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(cn.M(8.0f), cn.M(3.0f), cn.M(8.0f), cn.M(3.0f));
            this.P.setText(cn.W2(xo6.M0(2131747767, null)));
            return;
        }
        if (this.B0 != null || this.z0 != null) {
            this.O.setVisibility(8);
            this.P.setPadding(cn.M(8.0f), cn.M(3.0f), cn.M(8.0f), cn.M(3.0f));
            this.P.setText(cn.W2(xo6.M0(2131747766, null)));
            return;
        }
        this.O.setVisibility(0);
        this.P.setPadding(cn.M(16.0f), cn.M(16.0f), cn.M(16.0f), cn.M(16.0f));
        boolean z = this.f.megagroup;
        ac acVar = this.P;
        if (z) {
            SpannableStringBuilder W2 = cn.W2(xo6.M0(2131750935, null));
            n1(W2);
            acVar.setText(W2);
        } else {
            SpannableStringBuilder W22 = cn.W2(xo6.M0(2131750934, null));
            n1(W22);
            acVar.setText(W22);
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
        j38.e().b(this, j38.r4);
        j38.f(this.currentAccount).b(this, j38.j2);
        j38.f(this.currentAccount).b(this, j38.i2);
        j38.f(this.currentAccount).b(this, j38.h2);
        j38.f(this.currentAccount).b(this, j38.g2);
        j38.e().b(this, j38.I4);
        f1(true);
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = pq7.j1(this.f);
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = j38.d3;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getParticipants, new fi1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new f10((byte) 3));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.e().n(this, j38.r4);
        j38.f(this.currentAccount).n(this, j38.j2);
        j38.f(this.currentAccount).n(this, j38.i2);
        j38.f(this.currentAccount).n(this, j38.h2);
        j38.f(this.currentAccount).n(this, j38.g2);
        j38.e().n(this, j38.I4);
        this.C0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        yi1 yi1Var = this.b0;
        if (yi1Var != null) {
            qjd qjdVar = yi1Var.w;
            if (qjdVar != null) {
                qjdVar.b(false);
            }
            yi1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.n0 = true;
        this.o0 = true;
        vq4 vq4Var = vq4.f;
        if (vq4Var == null || !vq4Var.a) {
            return;
        }
        vq4 q = vq4.q();
        if (q.a) {
            ne0 ne0Var = (ne0) q.d;
            int i = xe0.J;
            ne0Var.b(false);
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
        yi1 yi1Var = this.b0;
        if (yi1Var != null) {
            qjd qjdVar = yi1Var.w;
            if (qjdVar != null) {
                qjdVar.b(true);
            }
            yi1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            xi1 xi1Var = this.I;
            if (xi1Var != null) {
                xi1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(l8c.v0(null, l8c.Tc, false));
            }
        } catch (Exception e) {
            tk4.g(e, true);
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
        ew ewVar = this.w;
        if (ewVar == null) {
            return;
        }
        int childCount = ewVar.getChildCount();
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
            if (childAt instanceof ng2) {
                ng2 ng2Var = (ng2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                ng2Var.f = y;
                ng2Var.h = backgroundSizeY;
            } else if (childAt instanceof eg2) {
                eg2 eg2Var = (eg2) childAt;
                int top = eg2Var.getTop();
                eg2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = eg2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                eg2Var.T3(i4, measuredHeight2 - i4, (this.b0.getHeightWithKeyboard() - cn.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                fi7 messageObject = eg2Var.getMessageObject();
                if (this.h0 != null && messageObject.s4() && MediaController.x().H(messageObject)) {
                    ImageReceiver photoImage = eg2Var.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof fo1) {
                fo1 fo1Var = (fo1) childAt;
                fo1Var.f0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (fo1Var.T()) {
                    fo1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof eg2) || (childAt instanceof fo1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                si1 si1Var = this.H0;
                if ((si1Var == null || (!si1Var.a0(childAt) && !this.H0.Z(childAt))) && (childAt instanceof fo1) && ((fo1) childAt).getMessageObject().l0) {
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
                meVar.setTranslationY((-cn.u) - 100);
                this.fragmentView.invalidate();
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null && fi7Var.s4() && this.Z) {
                    MediaController.x().i0(false);
                }
            }
        }
        if (view != null) {
            this.Q.b0((view instanceof eg2 ? ((eg2) view).getMessageObject() : ((fo1) view).getMessageObject()).k.date, false, true);
        }
        this.T = false;
        if (!(view3 instanceof eg2) && !(view3 instanceof fo1)) {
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
        ew ewVar = this.w;
        if (ewVar != null) {
            int childCount = ewVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof eg2) {
                    eg2 eg2Var = (eg2) childAt;
                    fi7 messageObject = eg2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.D()) {
                            eg2Var.setDrawSelectionBackground(false);
                            eg2Var.y3(false, true);
                            eg2Var.A3(false, false, true);
                        }
                        eg2Var.setHighlighted(this.L0 != Integer.MAX_VALUE && messageObject.P1() == this.L0);
                        if (this.L0 != Integer.MAX_VALUE) {
                            ji1 ji1Var = this.M0;
                            if (ji1Var != null) {
                                cn.r(ji1Var);
                            }
                            ji1 ji1Var2 = new ji1(this, b);
                            this.M0 = ji1Var2;
                            cn.h3(ji1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.A0)) {
                            eg2Var.H3(null);
                        } else {
                            eg2Var.H3(this.A0);
                        }
                        eg2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof fo1) {
                    fo1 fo1Var = (fo1) childAt;
                    fo1Var.setMessageObject(fo1Var.getMessageObject());
                    fo1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                }
            }
        }
    }
}
