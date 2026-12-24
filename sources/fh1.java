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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fh1 extends e implements tw7 {
    public static int R0 = 10;
    public static final int[] S0 = {xw7.V, xw7.r, xw7.s, xw7.C, xw7.I0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final ug1 D0;
    public q37 E;
    public xg1 E0;
    public ch1 F;
    public final ArrayList F0;
    public TextView G;
    public final kp6 G0;
    public gw1 H;
    public sg1 H0;
    public FrameLayout I;
    public int I0;
    public z92 J;
    public og1 J0;
    public LinearLayout K;
    public yd2 K0;
    public ImageView L;
    public int L0;
    public ac M;
    public final eh1 M0;
    public im1 N;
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
    public j02 X;
    public dh1 Y;
    public fc7 Z;
    public final z55 a;
    public TLRPC.ChannelParticipant a0;
    public final sm0 b;
    public FrameLayout b0;
    public final sm0 c;
    public ImageView c0;
    public final wt3 d;
    public xxa d0;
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
    public final kp6 m0;
    public FrameLayout n;
    public final kp6 n0;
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
    public ys y;
    public kp6 y0;
    public final qo z0;

    public fh1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new kp6();
        this.n0 = new kp6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new qo(S0);
        this.A0 = new HashMap();
        this.D0 = new ug1(this);
        this.F0 = new ArrayList();
        this.G0 = new kp6();
        this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.M0 = new eh1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        x45 x45Var = this.glassEngine;
        x45Var.a = new lg1(this);
        z55 z55Var = new z55();
        this.a = z55Var;
        sm0 sm0Var = new sm0(z55Var, z55Var, z55Var);
        this.b = sm0Var;
        sm0Var.j = x45Var;
        if (Build.VERSION.SDK_INT < 31 || !hqa.f()) {
            this.d = null;
            this.e = 0;
            sm0 sm0Var2 = new sm0(z55Var, z55Var, z55Var);
            this.c = sm0Var2;
            sm0Var2.j = this.glassEngine;
        } else {
            wt3 wt3Var = new wt3(false);
            this.d = wt3Var;
            this.glassEngine.a(wt3Var);
            y55 y55Var = new y55(z55Var);
            y55Var.d = wt3Var;
            y55Var.e = -3;
            y55Var.f = z55Var;
            if (nf6.e(262144)) {
                y55 y55Var2 = new y55(z55Var);
                y55Var2.d = wt3Var;
                y55Var2.e = -2;
                y55Var2.f = z55Var;
                sm0 sm0Var3 = new sm0(y55Var2, y55Var2, y55Var2);
                this.c = sm0Var3;
                sm0Var3.j = this.glassEngine;
                int M = nf6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
                sm0Var3.d = M;
                sm0Var3.e = M;
                sm0Var3.k = true;
                this.e = 0;
            } else {
                sm0 sm0Var4 = new sm0(y55Var, y55Var, y55Var);
                this.c = sm0Var4;
                sm0Var4.j = this.glassEngine;
                int M2 = nf6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
                sm0Var4.d = M2;
                sm0Var4.e = M2;
                this.e = bm.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static z29 Q0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (gp2 gp2Var : (gp2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), gp2.class)) {
            if (gp2Var != null) {
                Drawable drawable = gp2Var.c;
                if (drawable instanceof z29) {
                    return (z29) drawable;
                }
            }
        }
        return null;
    }

    public static void d1(int i, fc7 fc7Var) {
        if (fc7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = fc7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = fc7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            fc7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = wi6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        fc7Var.u5();
    }

    public static CharSequence f1(SpannableStringBuilder spannableStringBuilder) {
        int t = bm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            bw1.p();
            spannableStringBuilder.setSpan(bw1.g(bm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final fc7 J0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        fc7 fc7Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            if (i >= arrayList2.size()) {
                fc7Var = null;
                break;
            }
            fc7Var = (fc7) arrayList2.get(i);
            if (fc7Var != null && fc7Var.U == ac2.b && fc7Var.J0 == j) {
                break;
            }
            i++;
        }
        if (fc7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((fc7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                zf4.g(e, true);
            }
            fc7Var = new fc7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(j2));
        fc7Var.U = ac2.b;
        if (!z2 || arrayList.size() <= 1) {
            fc7Var.J0 = -1L;
        } else {
            fc7Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fc7.P5(wi6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new h10(b2)).distinct().map(new mg1(this, b)).filter(new yh(b2)).limit(4L).toArray())), "un1", Z1));
        if (z2 && arrayList.size() > 1) {
            z29 Q0 = Q0(fc7Var.v);
            if (Q0 == null) {
                Q0 = new z29(wi6.M0(z ? 2131750992 : 2131750991, null));
                Typeface o = bm.o();
                io ioVar = Q0.a;
                ioVar.x(o);
                ioVar.w(bm.M(10.0f));
                if (Q0.c != -1) {
                    Q0.c = -1;
                    Q0.invalidateSelf();
                }
                Q0.a(503316480);
            } else {
                Q0.a.t(wi6.M0(z ? 2131750992 : 2131750991, null), false, true);
            }
            Q0.setBounds(0, 0, Q0.getIntrinsicWidth(), bm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new gp2(0, Q0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        fc7Var.v = spannableStringBuilder;
        fc7 fc7Var2 = arrayList.size() > 0 ? (fc7) o40.h(1, arrayList) : null;
        if (fc7Var2 != null) {
            long j3 = fc7Var2.T;
            kp6 kp6Var = this.G0;
            if (!kp6Var.d(j3)) {
                long j4 = fc7Var2.T;
                int i2 = R0;
                R0 = i2 + 1;
                kp6Var.k(j4, Integer.valueOf(i2));
            }
            fc7Var.m1 = ((Integer) kp6Var.f(fc7Var2.T)).intValue();
        }
        return fc7Var;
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
    public final void K0(Bundle bundle, long j) {
        TLRPC.Chat chat = this.f;
        if (!chat.megagroup || this.v0 == null || !bf2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.v0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.v0.get(i);
            if (fc7.F1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void L0(fc7 fc7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = wi6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
        if (fc7Var.D == 3) {
            deVar.U = wi6.M0(2131747775, null);
        } else {
            deVar.U = wi6.a0(null, null, 2131747802, fc7Var.I0().mime_type);
        }
        showDialog(deVar);
    }

    public final void M0(boolean z) {
        ys ysVar = this.y;
        if (ysVar == null || this.k0) {
            return;
        }
        int K0 = ysVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.F.getClass();
            if (K0 > (z ? 4 : 1) || this.t0 || this.s0) {
                return;
            }
            Y0(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (uz6.e0(r1.currentAccount).E0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (uz6.e0(r1.currentAccount).O.containsKey(r10.short_name) == false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean N0(View view, float f, float f2) {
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
        TLRPC.User Z1;
        fh1 fh1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        fc7 messageObject = view instanceof yd2 ? ((yd2) view).getMessageObject() : view instanceof im1 ? ((im1) view).getMessageObject() : null;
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
                if (fc7.b5(messageObject.k)) {
                    num = 5;
                } else if (messageObject.C4() || messageObject.P2()) {
                    num = 5;
                    TLRPC.InputStickerSet n1 = fc7.n1(messageObject.k);
                    if (n1 instanceof TLRPC.TL_inputStickerSetID) {
                        num2 = 10;
                    } else {
                        num2 = 10;
                        if (n1 instanceof TLRPC.TL_inputStickerSetShortName) {
                        }
                        c = 2;
                    }
                } else {
                    if (messageObject.q4()) {
                        if (messageObject.q4()) {
                            boolean z2 = l21.a;
                        }
                        if (messageObject.D != 12) {
                            num = 5;
                            num2 = 10;
                            c = '\b';
                        } else {
                            num = 5;
                            num2 = 10;
                            if (messageObject.P3()) {
                                c = 3;
                            }
                            c = 2;
                        }
                    }
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.I0() != null || messageObject.S3() || fc7.V4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            uf4 fileLoader = fh1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (uf4.P(message2, false, true).exists()) {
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
            fh1Var.Z = messageObject;
            if (fh1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            fc7 fc7Var = messageObject;
            TLRPC.Chat chat = fh1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        a06 a06Var = new a06(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().N0(chat.id), null, this, chat.id, false, bf2.V(chat));
                        a06Var.a2 = false;
                        a06Var.show();
                        return true;
                    }
                }
                fh1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != fh1Var.getMessagesController().O3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof im1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = fh1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(fh1Var.getThemedColor(p0c.pj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, bm.M(10.0f), bm.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) wi6.M0(2131750951, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) wi6.M0(2131752486, null));
                        spannableStringBuilder.setSpan(new g41(fh1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        b41 I = j41.b0(fh1Var).I(R.raw.msg_antispam, wi6.M0(2131752429, null), bm.K2(wi6.M0(2131752430, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    o40.t(null, 2131745809, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            fc7 fc7Var2 = fh1Var.Z;
            if (fc7Var2.D == 0 || fc7Var2.z != null) {
                o40.u(null, 2131751723, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = fh1Var.Z.L1;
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
                            showDialog(new ngb(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        kk5 kk5Var = new kk5(chat.id, 0);
                        TLRPC.ChatFull N0 = fh1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            kk5Var.j0(N0);
                            fh1Var.presentFragment(kk5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && bf2.y(13, chat)) {
                        jl2 jl2Var = new jl2(fh1Var.getParentActivity(), chat);
                        jl2Var.r1 = new qg1(fh1Var);
                        fh1Var.showDialog(jl2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = fh1Var.Z.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && fc7.W3(messageMedia.webpage.document)) {
                    o40.u(null, 2131745520, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    o40.t(null, 2131754202, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(wi6.M0(2131745521, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(wi6.M0(2131745043, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        o40.t(null, 2131754200, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(wi6.M0(2131745521, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(wi6.M0(2131745043, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        o40.u(null, 2131745519, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(wi6.M0(2131745521, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(wi6.M0(2131745043, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = fh1Var.Z.k;
                        if (fc7.r1(message3) == null || !fc7.O3(fc7.r1(message3).document)) {
                            arrayList.add(wi6.M0(2131754362, null));
                        } else {
                            arrayList.add(wi6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = fh1Var.Z.k.media.user_id;
                        TLRPC.User Z12 = j != 0 ? pk7.u1(fh1Var.currentAccount).Z1(Long.valueOf(j)) : null;
                        if (Z12 != null && Z12.id != znc.h(fh1Var.currentAccount).e() && yx2.r(fh1Var.currentAccount).g0.get(Long.valueOf(Z12.id)) == null) {
                            o40.t(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(fh1Var.Z.k.media.phone_number)) {
                            o40.u(null, 2131751723, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(wi6.M0(2131752609, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (fc7.V4(fh1Var.Z.k)) {
                o40.u(null, 2131745519, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(wi6.M0(2131745043, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (fh1Var.Z.S3()) {
                    o40.u(null, 2131745501, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(wi6.M0(2131745043, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (fh1Var.Z.I0() != null) {
                        if (fc7.W3(fh1Var.Z.I0())) {
                            str2 = null;
                            o40.u(null, 2131745520, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        o40.u(str2, 2131745521, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(wi6.M0(2131745043, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        o40.u(null, 2131745519, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            ng1 ng1Var = new ng1(fh1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (bf2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = fc7Var.k) != null && message.from_id != null && (Z1 = fh1Var.getMessagesController().Z1(Long.valueOf(fh1Var.Z.k.from_id.user_id))) != null && !moc.D(Z1)) {
                    fh1Var.getMessagesController().K0(chat, Z1, new mv0(fh1Var, arrayList, arrayList3, arrayList2, ng1Var, (byte) 2));
                    return true;
                }
            }
            ng1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        fh1Var.Z = messageObject;
        if (fh1Var.getParentActivity() != null) {
        }
    }

    public final TextureView O0(boolean z) {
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
                this.e0.addView(this.f0, o6f.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, o6f.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            dh1 dh1Var = this.Y;
            kd kdVar2 = this.e0;
            int i = bm.u;
            dh1Var.addView(kdVar2, 1, new FrameLayout.LayoutParams(i, i));
        }
        this.e0.setVisibility(4);
        this.f0.setDrawingReady(false);
        return this.g0;
    }

    public final void P0() {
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
            fc7 fc7Var = (fc7) arrayList4.get(i);
            long j = (fc7Var == null || (tL_channelAdminLogEvent2 = fc7Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (fc7Var.m1 <= 0) {
                int i2 = R0;
                R0 = i2 + 1;
                fc7Var.m1 = i2;
            }
            int i3 = i + 1;
            fc7 fc7Var2 = i3 < arrayList4.size() ? (fc7) arrayList4.get(i3) : null;
            long j2 = (fc7Var2 == null || (tL_channelAdminLogEvent = fc7Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(fc7Var);
            } else {
                arrayList2.add(fc7Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = fc7Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((fc7) arrayList3.get(size2)).U == ac2.b; size2--) {
                    arrayList6.add((fc7) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    fc7 fc7Var3 = (fc7) o40.h(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.x0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(fc7Var3.T);
                    HashSet hashSet = this.r0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            d1(0, (fc7) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        d1(arrayList3.size() - 1, fc7Var3);
                        arrayList2.add(fc7Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = fc7Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        fc7Var3.M1 = true;
                        this.F.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.F.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = fc7Var.T;
                    fc7 J0 = J0(j3, fc7Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(J0);
                }
                if (!arrayList6.isEmpty()) {
                    fc7 fc7Var4 = (fc7) o40.h(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(J0(fc7Var4.T, fc7Var4.L1.user_id, arrayList6, true, false));
                }
                arrayList.clear();
            }
            i = i3;
            arrayList3 = arrayList;
        }
    }

    public final void R0(boolean z) {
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

    public final void S0(int i) {
        wt3 wt3Var;
        if (Build.VERSION.SDK_INT < 31 || (wt3Var = this.d) == null) {
            return;
        }
        if (q7e.a(i, 4)) {
            h55 e = this.glassEngine.e();
            e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
            wt3Var.h(e);
        }
        dh1 dh1Var = this.Y;
        Objects.requireNonNull(dh1Var);
        wt3Var.e(new jc0(dh1Var, (byte) 3), this.Y.getWidth(), this.Y.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [fc7, org.telegram.tgnet.TLRPC$ChannelParticipant] */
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
    public final void T0(int i, ArrayList arrayList, Integer num) {
        TLRPC.Chat M0;
        File file;
        TLRPC.User Z1;
        if (this.Z == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        sg1 sg1Var = this.H0;
        if (sg1Var != null) {
            sg1Var.dismiss();
        }
        fc7 fc7Var = this.Z;
        if (fc7Var != null) {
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
                    String str = fc7Var.k.attachPath;
                    if (str != null && str.length() > 0 && !xr1.u(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        uf4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.Z.k;
                        fileLoader.getClass();
                        str = uf4.P(message, false, true).toString();
                    }
                    int i2 = this.Z.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || l21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.Z = null;
                            this.a0 = null;
                            return;
                        }
                        MediaController.b0(str, getParentActivity(), this.Z.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = fc7Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.Z.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        uf4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.Z.k;
                        fileLoader2.getClass();
                        File P = uf4.P(message2, false, true);
                        if (P.exists()) {
                            file = P;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            ys ysVar = this.y;
                            if (ysVar != null) {
                                if (ysVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.i0 = K0;
                                    lh9 lh9Var = (lh9) this.w.N(K0);
                                    if (lh9Var != null) {
                                        this.j0 = lh9Var.a.getTop();
                                    } else {
                                        this.i0 = -1;
                                    }
                                } else {
                                    this.i0 = -1;
                                }
                            }
                            o0c r = p0c.r(file, this.Z.M0(), null, true);
                            if (r != null) {
                                presentFragment(new k3c(r));
                            } else {
                                this.i0 = -1;
                                if (getParentActivity() == null) {
                                    this.Z = null;
                                    this.a0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M02 = wi6.M0(R.string.AppName, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M02;
                                deVar.U = wi6.M0(2131748872, null);
                                alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                showDialog(deVar);
                            }
                        } else if (wi6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M03 = wi6.M0(R.string.AppName, null);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = M03;
                            deVar2.U = wi6.M0(2131748873, null);
                            alertDialog$Builder2.j(wi6.M0(2131747424, null), null);
                            showDialog(deVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = fc7Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !xr1.u(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        uf4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.Z.k;
                        fileLoader3.getClass();
                        str3 = uf4.P(message3, false, true).toString();
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(this.Z.I0().mime_type);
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, wi6.M0(2131745043, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new ngb(getParentActivity(), this, fc7.n1(this.Z.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !l21.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String D = uf4.D(this.Z.I0());
                                if (TextUtils.isEmpty(D)) {
                                    D = this.Z.W0();
                                }
                                String str4 = D;
                                String str5 = this.Z.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !xr1.u(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    uf4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.Z.k;
                                    fileLoader4.getClass();
                                    str5 = uf4.P(message4, false, true).toString();
                                }
                                MediaController.b0(str5, getParentActivity(), this.Z.S3() ? 3 : 2, str4, this.Z.I0() != null ? this.Z.I0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            break;
                        case 11:
                            pk7.u1(this.currentAccount).H4(this.Z, fc7Var.I0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.Z.k.media.user_id);
                                    bundle.putString("phone", this.Z.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new qw2(bundle));
                                    break;
                                case 16:
                                    bm.g(fc7Var.k.media.phone_number);
                                    j41.b0(this).i(wi6.M0(2131746888, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.Z.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.a0 != null) {
                                                TLRPC.User Z12 = getMessagesController().Z1(Long.valueOf(qi3.n(this.a0.peer)));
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
                                                getMessagesController().d5(chat.id, Z12, null, this.a0.banned_rights, true, getFragmentForAlert(1), new f41(this, Z12, (byte) 19));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            TLMethod_channels_reportAntiSpamFalsePositive tLMethod_channels_reportAntiSpamFalsePositive = new TLMethod_channels_reportAntiSpamFalsePositive();
                                            tLMethod_channels_reportAntiSpamFalsePositive.channel = getMessagesController().h1(chat.id);
                                            tLMethod_channels_reportAntiSpamFalsePositive.msg_id = this.Z.P1();
                                            getConnectionsManager().sendRequest(tLMethod_channels_reportAntiSpamFalsePositive, new kg1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().c0(chat.id, getMessagesController().o1(this.Z.k.from_id), false, new og1(this, b));
                                            if ((this.Z.k.from_id instanceof TLRPC.TL_peerUser) && j41.a(this) && (Z1 = getMessagesController().Z1(Long.valueOf(this.Z.k.from_id.user_id))) != null) {
                                                j41.D(this, Z1, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = fc7Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !xr1.u(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        uf4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.Z.k;
                        fileLoader5.getClass();
                        str6 = uf4.P(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || l21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.Z = null;
                        this.a0 = null;
                        return;
                    }
                    MediaController.b0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long d1 = fc7Var.d1();
                if (0 != d1) {
                    if (d1 > 0) {
                        TLRPC.User Z13 = pk7.u1(this.currentAccount).Z1(Long.valueOf(d1));
                        if (Z13 != null) {
                            spannableStringBuilder.append((CharSequence) yx2.m(0, Z13.first_name, Z13.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (d1 < 0 && (M0 = pk7.u1(this.currentAccount).M0(Long.valueOf(-d1))) != null) {
                        spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(fc7Var.v)) {
                    spannableStringBuilder.append((CharSequence) fc7Var.k.message);
                } else {
                    spannableStringBuilder.append(fc7Var.v);
                }
                bm.g(spannableStringBuilder);
                j41.b0(this).i(wi6.M0(2131748258, null)).j();
            }
            this.Z = r8;
            this.a0 = r8;
        }
    }

    public final void U0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        ArrayList arrayList4 = arrayList;
        if (arrayList4.isEmpty() || getParentActivity() == null) {
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, getResourceProvider(), getParentActivity());
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(bm.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        r1c.h(p0c.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), o6f.o(-1, 8));
            } else {
                c8 c8Var = new c8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                c8Var.setMinimumWidth(bm.M(200.0f));
                c8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    c8Var.d(getThemedColor(p0c.k7), getThemedColor(p0c.j7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8Var.setOnClickListener(new dg((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        rg1 rg1Var = new rg1(this, this.Y.getContext(), (byte) 0);
        rg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, o6f.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        rg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        sg1 sg1Var = new sg1(this, rg1Var);
        this.H0 = sg1Var;
        sg1Var.e = true;
        sg1Var.c = (short) 220;
        sg1Var.setOutsideTouchable(true);
        this.H0.setClippingEnabled(true);
        this.H0.setAnimationStyle(R.style.PopupContextAnimation);
        this.H0.setFocusable(true);
        rg1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
        this.H0.setInputMethodMode(2);
        this.H0.setSoftInputMode(48);
        this.H0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - rg1Var.getMeasuredWidth()) + rect.left) - bm.M(28.0f);
        if (left < bm.M(6.0f)) {
            left = bm.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - bm.M(6.0f)) - rg1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - bm.M(6.0f)) - rg1Var.getMeasuredWidth();
        }
        if (bm.S1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.Y.getHeight();
        int M = bm.M(48.0f) + rg1Var.getMeasuredHeight();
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
        rg1Var.setMaxHeight(height - i);
        this.H0.showAtLocation(this.w, 51, left, i);
        this.H0.b();
    }

    public final void V0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().m4(tL_channels_channelParticipants.users, false);
            getMessagesController().f4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                tg1 tg1Var = new tg1();
                tg1Var.user_id = getMessagesController().O3;
                tg1Var.peer = getMessagesController().A1(tg1Var.user_id);
                long j = getMessagesController().O3;
                if (getMessagesController().Z1(Long.valueOf(j)) == null) {
                    TLMethod_users_getUsers tLMethod_users_getUsers = new TLMethod_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tLMethod_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_users_getUsers, new kg1(this, (byte) 1));
                }
                this.v0.add(0, tg1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).V0(this.v0);
            }
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        fc7 fc7Var;
        int i = 0;
        this.E0.N = false;
        b1(false);
        pk7.u1(this.currentAccount).m4(tL_channels_adminLogResults.users, false);
        pk7.u1(this.currentAccount).f4(tL_channels_adminLogResults.chats, false);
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
            kp6 kp6Var = this.m0;
            if (kp6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                fc7 fc7Var2 = new fc7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (fc7Var2.U != ac2.y) {
                    kp6Var.k(tL_channelAdminLogEvent.id, fc7Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            fc7 fc7Var3 = (fc7) arrayList.get(size);
            if (fc7Var3 != null && fc7Var3.U != ac2.a && fc7Var3.P1() >= 0) {
                this.n0.k(fc7Var3.P1(), fc7Var3);
            }
            if (fc7Var3 != null && (message = fc7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            fc7Var = null;
                            break;
                        }
                        if (size != i3) {
                            fc7Var = (fc7) arrayList.get(i3);
                            if (fc7Var.U != ac2.b && fc7Var.P1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (fc7Var != null) {
                        fc7Var3.C = fc7Var;
                    }
                }
                arrayList2.add(fc7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            uz6.e0(this.currentAccount).a1(arrayList2, -this.f.id, 0, 0L, new og1(this, b), getClassGuid(), null);
        }
        P0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        bm.X3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        ch1 ch1Var = this.F;
        if (ch1Var != null) {
            ch1Var.f();
        }
        t7 t7Var = this.O;
        if (t7Var != null) {
            if (this.q0.isEmpty() && TextUtils.isEmpty(this.x0)) {
                i = 8;
            }
            t7Var.setVisibility(i);
        }
    }

    public final void X0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent;
        this.u0 = false;
        this.E0.N = false;
        b1(false);
        pk7.u1(this.currentAccount).m4(tL_channels_adminLogResults.users, false);
        pk7.u1(this.currentAccount).f4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            kp6 kp6Var = this.m0;
            if (kp6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                fc7 fc7Var = new fc7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (fc7Var.U != ac2.y && (((tL_channelAdminLogEvent = fc7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !kp6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, fc7Var);
                    kp6Var.k(tL_channelAdminLogEvent2.id, fc7Var);
                    z = true;
                }
            }
        }
        if (this.F == null || !z) {
            return;
        }
        P0();
        this.F.f();
    }

    public final void Y0(boolean z) {
        ch1 ch1Var;
        if (this.t0) {
            return;
        }
        ArrayList arrayList = this.p0;
        if (z) {
            this.P = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                bm.X3(frameLayout, true, 0.3f, true, true);
                this.I.setVisibility(4);
                this.w.setEmptyView(null);
            }
            this.m0.b();
            arrayList.clear();
            this.o0.clear();
            P0();
        }
        this.t0 = true;
        TLMethod_channels_getAdminLog tLMethod_channels_getAdminLog = new TLMethod_channels_getAdminLog();
        tLMethod_channels_getAdminLog.channel = pk7.i1(this.f);
        tLMethod_channels_getAdminLog.q = this.x0;
        tLMethod_channels_getAdminLog.limit = 50;
        if (z || arrayList.isEmpty()) {
            tLMethod_channels_getAdminLog.max_id = 0L;
        } else {
            tLMethod_channels_getAdminLog.max_id = this.P;
        }
        tLMethod_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
        if (tL_channelAdminLogEventsFilter != null) {
            tLMethod_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        if (this.y0 != null) {
            tLMethod_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.y0.m(); i++) {
                tLMethod_channels_getAdminLog.admins.add(pk7.u1(this.currentAccount).s1((TLRPC.User) this.y0.n(i)));
            }
        }
        g1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getAdminLog, new kg1(this, (byte) 3));
        if (!z || (ch1Var = this.F) == null) {
            return;
        }
        ch1Var.f();
    }

    public final void Z0() {
        if (this.w == null || this.p0.isEmpty()) {
            return;
        }
        this.y.g1(this.q0.size() - 1, (-100000) - this.w.getPaddingTop());
    }

    public final void a1() {
        if (this.u0) {
            return;
        }
        this.u0 = true;
        TLMethod_channels_getAdminLog tLMethod_channels_getAdminLog = new TLMethod_channels_getAdminLog();
        tLMethod_channels_getAdminLog.channel = pk7.i1(this.f);
        tLMethod_channels_getAdminLog.q = this.x0;
        tLMethod_channels_getAdminLog.limit = 10;
        tLMethod_channels_getAdminLog.max_id = 0L;
        tLMethod_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.w0;
        if (tL_channelAdminLogEventsFilter != null) {
            tLMethod_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        byte b = 0;
        if (this.y0 != null) {
            tLMethod_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.y0.m(); i++) {
                tLMethod_channels_getAdminLog.admins.add(pk7.u1(this.currentAccount).s1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getAdminLog, new kg1(this, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.qj));
        hashSet.add(Integer.valueOf(p0c.pj));
        hashSet.add(Integer.valueOf(p0c.oj));
        hashSet.add(Integer.valueOf(p0c.qf));
        hashSet.add(Integer.valueOf(p0c.pf));
        hashSet.add(Integer.valueOf(p0c.Ac));
        hashSet.add(Integer.valueOf(p0c.bf));
        hashSet.add(Integer.valueOf(p0c.Cc));
        hashSet.add(Integer.valueOf(p0c.Bc));
        hashSet.add(Integer.valueOf(p0c.df));
        hashSet.add(Integer.valueOf(p0c.cf));
        hashSet.add(Integer.valueOf(p0c.gd));
        hashSet.add(Integer.valueOf(p0c.Ue));
        hashSet.add(Integer.valueOf(p0c.fd));
        hashSet.add(Integer.valueOf(p0c.Te));
        hashSet.add(Integer.valueOf(p0c.Bb));
        hashSet.add(Integer.valueOf(p0c.zc));
        hashSet.add(Integer.valueOf(p0c.Ab));
        hashSet.add(Integer.valueOf(p0c.yc));
        hashSet.add(Integer.valueOf(p0c.Lb));
        hashSet.add(Integer.valueOf(p0c.Fd));
        hashSet.add(Integer.valueOf(p0c.ve));
        hashSet.add(Integer.valueOf(p0c.wc));
        hashSet.add(Integer.valueOf(p0c.ue));
        hashSet.add(Integer.valueOf(p0c.vc));
        hashSet.add(Integer.valueOf(p0c.te));
        hashSet.add(Integer.valueOf(p0c.uc));
        hashSet.add(Integer.valueOf(p0c.se));
        hashSet.add(Integer.valueOf(p0c.tc));
        hashSet.add(Integer.valueOf(p0c.re));
        hashSet.add(Integer.valueOf(p0c.sc));
        hashSet.add(Integer.valueOf(p0c.qe));
        hashSet.add(Integer.valueOf(p0c.rc));
        hashSet.add(Integer.valueOf(p0c.pe));
        hashSet.add(Integer.valueOf(p0c.qc));
        hashSet.add(Integer.valueOf(p0c.oe));
        hashSet.add(Integer.valueOf(p0c.pc));
        hashSet.add(Integer.valueOf(p0c.ne));
        hashSet.add(Integer.valueOf(p0c.oc));
        hashSet.add(Integer.valueOf(p0c.me));
        hashSet.add(Integer.valueOf(p0c.nc));
        hashSet.add(Integer.valueOf(p0c.le));
        hashSet.add(Integer.valueOf(p0c.mc));
        hashSet.add(Integer.valueOf(p0c.ke));
        hashSet.add(Integer.valueOf(p0c.lc));
        hashSet.add(Integer.valueOf(p0c.je));
        hashSet.add(Integer.valueOf(p0c.kc));
        hashSet.add(Integer.valueOf(p0c.ge));
        hashSet.add(Integer.valueOf(p0c.ie));
        hashSet.add(Integer.valueOf(p0c.he));
        hashSet.add(Integer.valueOf(p0c.fe));
        hashSet.add(Integer.valueOf(p0c.gc));
        hashSet.add(Integer.valueOf(p0c.ee));
        hashSet.add(Integer.valueOf(p0c.fc));
        hashSet.add(Integer.valueOf(p0c.de));
        hashSet.add(Integer.valueOf(p0c.ec));
        hashSet.add(Integer.valueOf(p0c.ce));
        hashSet.add(Integer.valueOf(p0c.Wb));
        hashSet.add(Integer.valueOf(p0c.ae));
        hashSet.add(Integer.valueOf(p0c.Yb));
        hashSet.add(Integer.valueOf(p0c.Zd));
        hashSet.add(Integer.valueOf(p0c.dc));
        hashSet.add(Integer.valueOf(p0c.Yd));
        hashSet.add(Integer.valueOf(p0c.Vd));
        hashSet.add(Integer.valueOf(p0c.cc));
        hashSet.add(Integer.valueOf(p0c.Ud));
        hashSet.add(Integer.valueOf(p0c.bc));
        hashSet.add(Integer.valueOf(p0c.Td));
        hashSet.add(Integer.valueOf(p0c.Sd));
        hashSet.add(Integer.valueOf(p0c.Sb));
        hashSet.add(Integer.valueOf(p0c.Od));
        hashSet.add(Integer.valueOf(p0c.Rb));
        hashSet.add(Integer.valueOf(p0c.Nd));
        hashSet.add(Integer.valueOf(p0c.Md));
        hashSet.add(Integer.valueOf(p0c.Qb));
        hashSet.add(Integer.valueOf(p0c.Ld));
        hashSet.add(Integer.valueOf(p0c.Pb));
        hashSet.add(Integer.valueOf(p0c.Kd));
        hashSet.add(Integer.valueOf(p0c.Ob));
        hashSet.add(Integer.valueOf(p0c.Jd));
        hashSet.add(Integer.valueOf(p0c.Id));
        hashSet.add(Integer.valueOf(p0c.Gd));
        hashSet.add(Integer.valueOf(p0c.Cd));
        hashSet.add(Integer.valueOf(p0c.Kb));
        hashSet.add(Integer.valueOf(p0c.Bd));
        hashSet.add(Integer.valueOf(p0c.Jb));
        hashSet.add(Integer.valueOf(p0c.zd));
        hashSet.add(Integer.valueOf(p0c.yd));
        hashSet.add(Integer.valueOf(p0c.xd));
        hashSet.add(Integer.valueOf(p0c.wd));
        hashSet.add(Integer.valueOf(p0c.Ib));
        hashSet.add(Integer.valueOf(p0c.vd));
        hashSet.add(Integer.valueOf(p0c.ud));
        hashSet.add(Integer.valueOf(p0c.td));
        hashSet.add(Integer.valueOf(p0c.rd));
        hashSet.add(Integer.valueOf(p0c.qd));
        hashSet.add(Integer.valueOf(p0c.ka));
        hashSet.add(Integer.valueOf(p0c.l7));
        hashSet.add(Integer.valueOf(p0c.tb));
        hashSet.add(Integer.valueOf(p0c.pd));
        hashSet.add(Integer.valueOf(p0c.od));
        hashSet.add(Integer.valueOf(p0c.Hb));
        hashSet.add(Integer.valueOf(p0c.Gb));
        hashSet.add(Integer.valueOf(p0c.nd));
        hashSet.add(Integer.valueOf(p0c.md));
        hashSet.add(Integer.valueOf(p0c.ld));
        hashSet.add(Integer.valueOf(p0c.Fb));
        hashSet.add(Integer.valueOf(p0c.Eb));
        hashSet.add(Integer.valueOf(p0c.kd));
        hashSet.add(Integer.valueOf(p0c.jd));
        hashSet.add(Integer.valueOf(p0c.id));
        hashSet.add(Integer.valueOf(p0c.Db));
        hashSet.add(Integer.valueOf(p0c.Cb));
        hashSet.add(Integer.valueOf(p0c.dd));
        hashSet.add(Integer.valueOf(p0c.xb));
        hashSet.add(Integer.valueOf(p0c.wb));
        hashSet.add(Integer.valueOf(p0c.vb));
        hashSet.add(Integer.valueOf(p0c.ub));
        hashSet.add(Integer.valueOf(p0c.Sc));
        hashSet.add(Integer.valueOf(p0c.Rc));
        hashSet.add(Integer.valueOf(p0c.Qc));
        hashSet.add(Integer.valueOf(p0c.Pc));
        hashSet.add(Integer.valueOf(p0c.Xc));
        hashSet.add(Integer.valueOf(p0c.Wc));
        hashSet.add(Integer.valueOf(p0c.Vc));
        hashSet.add(Integer.valueOf(p0c.Uc));
        hashSet.add(Integer.valueOf(p0c.mb));
        hashSet.add(Integer.valueOf(p0c.qb));
        hashSet.add(Integer.valueOf(p0c.pb));
        hashSet.add(Integer.valueOf(p0c.ob));
        hashSet.add(Integer.valueOf(p0c.lb));
        hashSet.add(Integer.valueOf(p0c.nb));
        hashSet.add(Integer.valueOf(p0c.na));
        hashSet.add(Integer.valueOf(p0c.Oc));
        hashSet.add(Integer.valueOf(p0c.la));
        hashSet.add(Integer.valueOf(p0c.i8));
        hashSet.add(Integer.valueOf(p0c.h8));
        hashSet.add(Integer.valueOf(p0c.g8));
        hashSet.add(Integer.valueOf(p0c.f8));
        hashSet.add(Integer.valueOf(p0c.e8));
        hashSet.add(Integer.valueOf(p0c.d8));
        hashSet.add(Integer.valueOf(p0c.c8));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.v8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    public final void b1(boolean z) {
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
            this.N0 = view instanceof yd2 ? ((yd2) view).getMessageObject().T : view instanceof im1 ? ((im1) view).getMessageObject().T : 0L;
            this.O0 = i2;
            this.P0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0122 A[LOOP:1: B:31:0x0094->B:44:0x0122, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(fc7 fc7Var) {
        int i;
        int i2;
        int indexOf;
        int r0;
        fc7 messageObject;
        ArrayList arrayList = this.q0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                ch1 ch1Var = this.F;
                int i3 = ch1Var.f;
                if (K0 >= i3 && K0 < ch1Var.h) {
                    fc7 fc7Var2 = (fc7) arrayList.get(K0 - i3);
                    if (fc7Var2.U != ac2.b && fc7Var2.P1() != 0 && !fc7Var2.A4()) {
                        i2 = K0 - this.F.f;
                        i = (fc7Var2.P1() < fc7Var.P1() ? 1 : 0) ^ 1;
                        this.E.b = i;
                        indexOf = arrayList.indexOf(fc7Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.E.b = i;
                            }
                            og1 og1Var = this.J0;
                            if (og1Var != null) {
                                bm.r(og1Var);
                                this.J0 = null;
                            }
                            this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.I0 = fc7Var.P1();
                            int indexOf2 = arrayList.indexOf(fc7Var) + this.F.f;
                            i1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof yd2) {
                                    fc7 messageObject2 = ((yd2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.P1() == fc7Var.P1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        yd2 yd2Var = this.K0;
                                        if (yd2Var != null) {
                                            yd2Var.Zd = 0;
                                            yd2Var.ae = null;
                                        }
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
                                            this.w.C0(0, top, null);
                                            this.w.setOverScrollMode(2);
                                        }
                                    }
                                } else {
                                    if ((childAt instanceof im1) && (messageObject = ((im1) childAt).getMessageObject()) != null && messageObject.P1() == fc7Var.P1()) {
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
                                yd2 yd2Var2 = this.K0;
                                if (yd2Var2 == null) {
                                    yd2Var2 = new yd2(getParentActivity(), this.currentAccount);
                                    this.K0 = yd2Var2;
                                }
                                TLRPC.Chat chat = this.f;
                                yd2Var2.i6 = chat != null;
                                yd2Var2.n6 = bf2.T(chat) && chat.megagroup;
                                r0 = this.K0.r0(fc7Var, null, false);
                            }
                            int max = Math.max(-bm.M(2.0f), (this.w.getMeasuredHeight() - r0) / 2);
                            yd2 yd2Var3 = this.K0;
                            if (yd2Var3 != null) {
                                yd2Var3.Zd = 0;
                                yd2Var3.ae = null;
                            }
                            eh1 eh1Var = this.M0;
                            eh1Var.a = fc7Var;
                            eh1Var.e = max;
                            q37 q37Var = this.E;
                            q37Var.b = i;
                            eh1Var.b = indexOf2;
                            eh1Var.d = max;
                            eh1Var.c = false;
                            q37Var.d(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(fc7Var);
        if (indexOf == -1) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new yd2(context, this.currentAccount));
            }
        }
        this.V = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        p0c.H(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!bm.S1());
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        z92 z92Var = new z92(context, null, false, null);
        this.J = z92Var;
        nt1 nt1Var = z92Var.h;
        if (nt1Var != null) {
            nt1Var.setTextSizePx(bm.M(17.5f));
        }
        nt1 nt1Var2 = z92Var.r;
        if (nt1Var2 != null) {
            nt1Var2.setTextSizePx(bm.M(13.5f));
        }
        z92Var.m0 = true;
        this.J.setOccupyStatusBar(!bm.S1());
        this.actionBar.addView(this.J, 0, o6f.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.w().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new y20(this, b2);
        this.O = a;
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        z92 z92Var2 = this.J;
        TLRPC.Chat chat = this.f;
        z92Var2.setTitle(chat.title);
        this.J.setSubtitle(wi6.M0(2131751030, null));
        this.J.setChatAvatar(chat);
        wg1 wg1Var = new wg1(this, context);
        this.fragmentView = wg1Var;
        this.Y = wg1Var;
        wg1Var.setOccupyStatusBar(!bm.S1());
        this.Y.P(p0c.q0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        xm0 p = v7e.p(this.resourceProvider);
        sm0 sm0Var = this.c;
        aVar.S(sm0Var, p, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, o6f.e(-1, -2, 17));
        this.I.setOnTouchListener(new s8((byte) 22));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(R.drawable.large_log_actions);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, o6f.t(54, 54, 17, 16, 20, 16, -4));
        this.M = new ac(context, (byte) 14);
        this.K.setBackground(p0c.f0(bm.M(12.0f), this.M, this.Y, null));
        this.M.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        ac acVar = this.M;
        int i2 = p0c.Tc;
        r1c.X(acVar, i2, null);
        this.M.setPadding(bm.M(8.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        this.K.addView(this.M, o6f.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, o6f.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        cv cvVar = new cv((byte) 5, context, (Object) this);
        this.w = cvVar;
        cvVar.setOnItemClickListener(new cq6(this, (byte) 12));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        cv cvVar2 = this.w;
        ch1 ch1Var = new ch1(this, context);
        this.F = ch1Var;
        cvVar2.setAdapter(ch1Var);
        this.w.setClipToPadding(false);
        cv cvVar3 = this.w;
        int i3 = bm.m;
        int i4 = this.e;
        cvVar3.setPadding(0, bm.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, bm.M(60.0f) + i4 + bm.n);
        cv cvVar4 = this.w;
        xg1 xg1Var = new xg1(this, this.w, this.resourceProvider);
        this.E0 = xg1Var;
        cvVar4.setItemAnimator(xg1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        ys ysVar = new ys(this);
        this.y = ysVar;
        ysVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        q37 q37Var = new q37(this.w, this.y);
        this.E = q37Var;
        q37Var.h = new lg1(this);
        q37Var.i = this.M0;
        this.Y.addView(this.w, o6f.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        j02 j02Var = new j02(context);
        this.X = j02Var;
        j02Var.setup(this.b);
        this.X.setFadeZoneTop(bm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.m);
        this.X.setFadeHeightTop(bm.M(60.0f));
        this.X.setFadeZoneBottom(bm.M(7.0f) + bm.M(44.0f) + bm.M(9.0f) + bm.n);
        this.X.setFadeHeightBottom(bm.M(60.0f));
        this.Y.addView(this.X, o6f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, o6f.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(p0c.f0(bm.M(18.0f), this.r, this.Y, null));
        this.n.addView(this.r, o6f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        this.s.setProgressColor(p0c.v0(null, i2, false));
        this.n.addView(this.s, o6f.e(32, 32, 17));
        im1 im1Var = new im1(context);
        this.N = im1Var;
        im1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, o6f.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        k0c k0cVar = this.resourceProvider;
        gw1 gw1Var = new gw1(context, k0cVar, v7e.b(k0cVar), sm0Var);
        this.H = gw1Var;
        gw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-bm.n);
        this.H.c(4, true, false);
        gw1 gw1Var2 = this.H;
        qm0 c = gw1Var2.n.c(gw1Var2, null, false);
        c.q(gw1Var2.r);
        vu8.s(c, bm.M(22.0f), 6.0f);
        gw1Var2.w = c;
        this.Y.addView(this.H, o6f.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: pg1
            public final /* synthetic */ fh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                fh1 fh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (fh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            mbVar.V0(fh1Var.v0);
                            mbVar.X1 = new lg1(fh1Var);
                            fh1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.W2(wi6.M0(2131750933, null));
                        } else {
                            deVar.U = bm.W2(wi6.M0(2131750932, null));
                        }
                        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                        deVar.S = wi6.M0(2131750931, null);
                        fh1Var.showDialog(deVar);
                        break;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            bm.x1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((ry0) dk.o(fh1Var.getParentActivity(), new jg1(fh1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(bm.o());
        r1c.X(this.G, p0c.mf, null);
        this.G.setText(wi6.M0(2131745573, null));
        this.G.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        this.H.getContainer().addView(this.G, o6f.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) { // from class: pg1
            public final /* synthetic */ fh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                fh1 fh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (fh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            mbVar.V0(fh1Var.v0);
                            mbVar.X1 = new lg1(fh1Var);
                            fh1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.W2(wi6.M0(2131750933, null));
                        } else {
                            deVar.U = bm.W2(wi6.M0(2131750932, null));
                        }
                        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                        deVar.S = wi6.M0(2131750931, null);
                        fh1Var.showDialog(deVar);
                        break;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            bm.x1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((ry0) dk.o(fh1Var.getParentActivity(), new jg1(fh1Var, (byte) 0), null).b);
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
        this.Y.addView(this.b0, o6f.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(R.drawable.msg_calendar);
        r1c.s(this.c0, p0c.jf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, o6f.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: pg1
            public final /* synthetic */ fh1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                fh1 fh1Var = this.b;
                switch (b4) {
                    case 0:
                        if (fh1Var.getParentActivity() != null) {
                            mb mbVar = new mb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            mbVar.V0(fh1Var.v0);
                            mbVar.X1 = new lg1(fh1Var);
                            fh1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.W2(wi6.M0(2131750933, null));
                        } else {
                            deVar.U = bm.W2(wi6.M0(2131750932, null));
                        }
                        alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                        deVar.S = wi6.M0(2131750931, null);
                        fh1Var.showDialog(deVar);
                        break;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            bm.x1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((ry0) dk.o(fh1Var.getParentActivity(), new jg1(fh1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        xxa xxaVar = new xxa(context);
        this.d0 = xxaVar;
        r1c.W(xxaVar, p0c.kf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(bm.o());
        this.b0.addView(this.d0, o6f.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            bm.X3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            bm.X3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        cv cvVar5 = this.w;
        cvVar5.X1 = true;
        cvVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(bm.M(51.0f));
        this.Y.addView(this.x, o6f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        g1();
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yd2 yd2Var;
        fc7 messageObject;
        yd2 yd2Var2;
        fc7 messageObject2;
        yd2 yd2Var3;
        fc7 messageObject3;
        boolean z;
        if (i == xw7.q4) {
            cv cvVar = this.w;
            if (cvVar != null) {
                cvVar.n1();
                return;
            }
            return;
        }
        if (i != xw7.j2) {
            if (i == xw7.h2 || i == xw7.i2) {
                cv cvVar2 = this.w;
                if (cvVar2 != null) {
                    int childCount = cvVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null) {
                            if (fc7.b5(messageObject.k) || messageObject.S3()) {
                                yd2Var.g4(false, true, false);
                            } else if (messageObject.q4() && !MediaController.y().H(messageObject)) {
                                yd2Var.p0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != xw7.g2) {
                if (i != xw7.H4 || this.fragmentView == null) {
                    return;
                }
                this.Y.P(p0c.q0());
                this.r.invalidate();
                ac acVar = this.M;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.n1();
                return;
            }
            Integer num = (Integer) objArr[0];
            cv cvVar3 = this.w;
            if (cvVar3 != null) {
                int childCount2 = cvVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof yd2) && (messageObject2 = (yd2Var2 = (yd2) childAt2).getMessageObject()) != null && messageObject2.i1() == num.intValue()) {
                        fc7 fc7Var = MediaController.y().v0;
                        if (fc7Var != null) {
                            messageObject2.b0 = fc7Var.b0;
                            messageObject2.i0 = fc7Var.i0;
                            messageObject2.j0 = fc7Var.j0;
                            yd2Var2.l4();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((fc7) objArr[0]).q4()) {
            MediaController.y().o0(O0(true), this.f0, this.e0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof yd2) {
                    yd2 yd2Var4 = (yd2) childAt3;
                    fc7 messageObject4 = yd2Var4.getMessageObject();
                    if (this.e0 != null && messageObject4.q4() && MediaController.y().H(messageObject4)) {
                        ImageReceiver photoImage = yd2Var4.getPhotoImage();
                        this.e0.setTranslationX(photoImage.L0);
                        this.e0.setTranslationY(yd2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
                        this.fragmentView.invalidate();
                        this.e0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.e0 != null) {
                fc7 fc7Var2 = MediaController.y().v0;
                if (z) {
                    MediaController.y().i0(true);
                } else {
                    this.e0.setTranslationY((-bm.u) - 100);
                    this.fragmentView.invalidate();
                    if (fc7Var2 != null && fc7Var2.q4() && (this.W || MediaController.y().I0 != null)) {
                        MediaController.y().i0(false);
                    }
                }
            }
        }
        cv cvVar4 = this.w;
        if (cvVar4 != null) {
            int childCount4 = cvVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof yd2) && (messageObject3 = (yd2Var3 = (yd2) childAt4).getMessageObject()) != null) {
                    if (fc7.b5(messageObject3.k) || messageObject3.S3()) {
                        yd2Var3.g4(false, true, false);
                    } else if (messageObject3.q4()) {
                        yd2Var3.p0(null, false);
                        if (!MediaController.y().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.R5();
                            yd2Var3.invalidate();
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
        pk7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        a06 a06Var = new a06(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, bf2.T(chat));
        a06Var.Z1 = new vg1(this);
        a06Var.show();
    }

    public final void g1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.W2(wi6.M0(2131747798, null)));
            return;
        }
        if (this.y0 != null || this.w0 != null) {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.W2(wi6.M0(2131747797, null)));
            return;
        }
        this.L.setVisibility(0);
        this.M.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        boolean z = this.f.megagroup;
        ac acVar = this.M;
        if (z) {
            SpannableStringBuilder W2 = bm.W2(wi6.M0(2131750968, null));
            f1(W2);
            acVar.setText(W2);
        } else {
            SpannableStringBuilder W22 = bm.W2(wi6.M0(2131750967, null));
            f1(W22);
            acVar.setText(W22);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.ye));
        arrayList.add(new t1c(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.A8));
        arrayList.add(new t1c(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.y8));
        arrayList.add(new t1c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.z8));
        arrayList.add(new t1c(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.u8));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Mb));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Hd));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Nb));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Pd));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Tb));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Qd));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.Ub));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.hc));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.jc));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.ic));
        arrayList.add(new t1c(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.af));
        arrayList.add(new t1c(this.w, 131072, new Class[]{jh2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (s1c) null, p0c.rf));
        View view = this.r;
        int i = p0c.Wc;
        arrayList.add(new t1c(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.M, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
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
            if (childAt instanceof ge2) {
                ge2 ge2Var = (ge2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                ge2Var.f = y;
                ge2Var.h = backgroundSizeY;
            } else if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                int top = yd2Var.getTop();
                yd2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = yd2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                yd2Var.S3(i4, measuredHeight2 - i4, (this.Y.getHeightWithKeyboard() - bm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                fc7 messageObject = yd2Var.getMessageObject();
                if (this.e0 != null && messageObject.q4() && MediaController.y().H(messageObject)) {
                    ImageReceiver photoImage = yd2Var.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof im1) {
                im1 im1Var = (im1) childAt;
                im1Var.g0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (im1Var.V()) {
                    im1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof yd2) || (childAt instanceof im1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                xg1 xg1Var = this.E0;
                if ((xg1Var == null || (!xg1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof im1) && ((im1) childAt).getMessageObject().l0) {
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
                MediaController.y().i0(true);
            } else {
                kdVar.setTranslationY((-bm.u) - 100);
                this.fragmentView.invalidate();
                fc7 fc7Var = MediaController.y().v0;
                if (fc7Var != null && fc7Var.q4() && this.W) {
                    MediaController.y().i0(false);
                }
            }
        }
        if (view != null) {
            this.N.c0((view instanceof yd2 ? ((yd2) view).getMessageObject() : ((im1) view).getMessageObject()).k.date, false, true);
        }
        this.Q = false;
        if (!(view3 instanceof yd2) && !(view3 instanceof im1)) {
            z = true;
        }
        this.R = z;
        if (view2 == null) {
            R0(true);
            this.N.setTranslationY(0.0f);
            return;
        }
        if (view2.getTop() > this.w.getPaddingTop() || this.R) {
            if (view2.getAlpha() != 1.0f) {
                view2.setAlpha(1.0f);
            }
            R0(!this.R);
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
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    fc7 messageObject = yd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            yd2Var.setDrawSelectionBackground(false);
                            yd2Var.x3(false, true);
                            yd2Var.z3(false, false, true);
                        }
                        yd2Var.setHighlighted(this.I0 != Integer.MAX_VALUE && messageObject.P1() == this.I0);
                        if (this.I0 != Integer.MAX_VALUE) {
                            og1 og1Var = this.J0;
                            if (og1Var != null) {
                                bm.r(og1Var);
                            }
                            og1 og1Var2 = new og1(this, b);
                            this.J0 = og1Var2;
                            bm.h3(og1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.x0)) {
                            yd2Var.G3(null);
                        } else {
                            yd2Var.G3(this.x0);
                        }
                        yd2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof im1) {
                    im1 im1Var = (im1) childAt;
                    im1Var.setMessageObject(im1Var.getMessageObject());
                    im1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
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
        xw7.e().b(this, xw7.q4);
        xw7.f(this.currentAccount).b(this, xw7.j2);
        xw7.f(this.currentAccount).b(this, xw7.i2);
        xw7.f(this.currentAccount).b(this, xw7.h2);
        xw7.f(this.currentAccount).b(this, xw7.g2);
        xw7.e().b(this, xw7.H4);
        Y0(true);
        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
        tLMethod_channels_getParticipants.channel = pk7.i1(this.f);
        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tLMethod_channels_getParticipants.offset = 0;
        tLMethod_channels_getParticipants.limit = xw7.d3;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_getParticipants, new kg1(this, (byte) 4)), this.classGuid);
        setBulletinDelegate(new a00((byte) 3));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.e().n(this, xw7.q4);
        xw7.f(this.currentAccount).n(this, xw7.j2);
        xw7.f(this.currentAccount).n(this, xw7.i2);
        xw7.f(this.currentAccount).n(this, xw7.h2);
        xw7.f(this.currentAccount).n(this, xw7.g2);
        xw7.e().n(this, xw7.H4);
        this.z0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        dh1 dh1Var = this.Y;
        if (dh1Var != null) {
            aad aadVar = dh1Var.w;
            if (aadVar != null) {
                aadVar.b(false);
            }
            dh1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        sl4 sl4Var = sl4.f;
        if (sl4Var == null || !sl4Var.a) {
            return;
        }
        sl4 t = sl4.t();
        if (t.a) {
            cd0 cd0Var = (cd0) t.d;
            int i = md0.G;
            cd0Var.b(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRemoveFromParent() {
        MediaController.y().o0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        dh1 dh1Var = this.Y;
        if (dh1Var != null) {
            aad aadVar = dh1Var.w;
            if (aadVar != null) {
                aadVar.b(true);
            }
            dh1Var.G = false;
        }
        this.k0 = false;
        M0(false);
        if (this.l0) {
            this.l0 = false;
            ch1 ch1Var = this.F;
            if (ch1Var != null) {
                ch1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(p0c.v0(null, p0c.Tc, false));
            }
        } catch (Exception e) {
            zf4.g(e, true);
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
