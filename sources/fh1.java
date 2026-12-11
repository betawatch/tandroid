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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fh1 extends e implements nu7 {
    public static int R0 = 10;
    public static final int[] S0 = {ru7.V, ru7.r, ru7.s, ru7.C, ru7.I0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final tg1 D0;
    public n17 E;
    public wg1 E0;
    public ch1 F;
    public final ArrayList F0;
    public TextView G;
    public final vn6 G0;
    public nw1 H;
    public rg1 H0;
    public FrameLayout I;
    public int I0;
    public aa2 J;
    public ng1 J0;
    public LinearLayout K;
    public td2 K0;
    public ImageView L;
    public int L0;
    public zb M;
    public final eh1 M0;
    public mm1 N;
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
    public q02 X;
    public dh1 Y;
    public ca7 Z;
    public final w45 a;
    public TLRPC.ChannelParticipant a0;
    public final tm0 b;
    public FrameLayout b0;
    public final tm0 c;
    public ImageView c0;
    public final ct3 d;
    public kua d0;
    public final int e;
    public jd e0;
    public final TLRPC.Chat f;
    public fy f0;
    public TextureView g0;
    public final ArrayList h;
    private Path h0;
    public int i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public final vn6 m0;
    public FrameLayout n;
    public final vn6 n0;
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
    public bv w;
    public TLRPC.TL_channelAdminLogEventsFilter w0;
    public UndoView x;
    public String x0;
    public xs y;
    public vn6 y0;
    public final po z0;

    public fh1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new vn6();
        this.n0 = new vn6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new po(S0);
        this.A0 = new HashMap();
        this.D0 = new tg1(this);
        this.F0 = new ArrayList();
        this.G0 = new vn6();
        this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.M0 = new eh1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        y35 y35Var = this.glassEngine;
        y35Var.a = new kg1(this);
        w45 w45Var = new w45();
        this.a = w45Var;
        tm0 tm0Var = new tm0(w45Var, w45Var, w45Var);
        this.b = tm0Var;
        tm0Var.j = y35Var;
        if (Build.VERSION.SDK_INT < 31 || !uma.f()) {
            this.d = null;
            this.e = 0;
            tm0 tm0Var2 = new tm0(w45Var, w45Var, w45Var);
            this.c = tm0Var2;
            tm0Var2.j = this.glassEngine;
        } else {
            ct3 ct3Var = new ct3(false);
            this.d = ct3Var;
            this.glassEngine.a(ct3Var);
            v45 v45Var = new v45(w45Var);
            v45Var.d = ct3Var;
            v45Var.e = -3;
            v45Var.f = w45Var;
            if (ae6.e(262144)) {
                v45 v45Var2 = new v45(w45Var);
                v45Var2.d = ct3Var;
                v45Var2.e = -2;
                v45Var2.f = w45Var;
                tm0 tm0Var3 = new tm0(v45Var2, v45Var2, v45Var2);
                this.c = tm0Var3;
                tm0Var3.j = this.glassEngine;
                int M = ae6.e(262144) ? am.M(8.0f) : am.M(48.0f);
                tm0Var3.d = M;
                tm0Var3.e = M;
                tm0Var3.k = true;
                this.e = 0;
            } else {
                tm0 tm0Var4 = new tm0(v45Var, v45Var, v45Var);
                this.c = tm0Var4;
                tm0Var4.j = this.glassEngine;
                int M2 = ae6.e(262144) ? am.M(8.0f) : am.M(48.0f);
                tm0Var4.d = M2;
                tm0Var4.e = M2;
                this.e = am.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static f09 Q0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (wo2 wo2Var : (wo2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), wo2.class)) {
            if (wo2Var != null) {
                Drawable drawable = wo2Var.c;
                if (drawable instanceof f09) {
                    return (f09) drawable;
                }
            }
        }
        return null;
    }

    public static void e1(int i, ca7 ca7Var) {
        if (ca7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = ca7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = ca7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            ca7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = jh6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        ca7Var.k5();
    }

    public static CharSequence g1(SpannableStringBuilder spannableStringBuilder) {
        int t = am.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            em1.j();
            spannableStringBuilder.setSpan(em1.g(am.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final ca7 J0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        ca7 ca7Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            if (i >= arrayList2.size()) {
                ca7Var = null;
                break;
            }
            ca7Var = (ca7) arrayList2.get(i);
            if (ca7Var != null && ca7Var.U == 1 && ca7Var.J0 == j) {
                break;
            }
            i++;
        }
        if (ca7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((ca7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                lf4.g(e, true);
            }
            ca7Var = new ca7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        ca7Var.U = 1;
        if (!z2 || arrayList.size() <= 1) {
            ca7Var.J0 = -1L;
        } else {
            ca7Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ca7.G5(jh6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new g10(b2)).distinct().map(new lg1(this, b)).filter(new xh(b2)).limit(4L).toArray())), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            f09 Q0 = Q0(ca7Var.v);
            if (Q0 == null) {
                Q0 = new f09(jh6.M0(z ? 2131750995 : 2131750994, null));
                Typeface o = am.o();
                ho hoVar = Q0.a;
                hoVar.x(o);
                hoVar.w(am.M(10.0f));
                if (Q0.c != -1) {
                    Q0.c = -1;
                    Q0.invalidateSelf();
                }
                Q0.a(503316480);
            } else {
                Q0.a.t(jh6.M0(z ? 2131750995 : 2131750994, null), false, true);
            }
            Q0.setBounds(0, 0, Q0.getIntrinsicWidth(), am.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new wo2(0, Q0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        ca7Var.v = spannableStringBuilder;
        ca7 ca7Var2 = arrayList.size() > 0 ? (ca7) j10.g(1, arrayList) : null;
        if (ca7Var2 != null) {
            long j3 = ca7Var2.T;
            vn6 vn6Var = this.G0;
            if (!vn6Var.d(j3)) {
                long j4 = ca7Var2.T;
                int i2 = R0;
                R0 = i2 + 1;
                vn6Var.k(j4, Integer.valueOf(i2));
            }
            ca7Var.m1 = ((Integer) vn6Var.f(ca7Var2.T)).intValue();
        }
        return ca7Var;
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
        if (!chat.megagroup || this.v0 == null || !ve2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.v0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.v0.get(i);
            if (ca7.C1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void L0(ca7 ca7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(R.string.AppName, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
        if (ca7Var.D == 3) {
            ceVar.U = jh6.M0(2131747840, null);
        } else {
            ceVar.U = jh6.a0(null, null, 2131747867, ca7Var.F0().mime_type);
        }
        showDialog(ceVar);
    }

    public final void M0(boolean z) {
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
            Y0(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (rx6.d0(r1.currentAccount).D0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (rx6.d0(r1.currentAccount).O.containsKey(r10.short_name) == false) goto L89;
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
        TLRPC.User X1;
        fh1 fh1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        ca7 messageObject = view instanceof td2 ? ((td2) view).getMessageObject() : view instanceof mm1 ? ((mm1) view).getMessageObject() : null;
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
                if (ca7.R4(messageObject.k)) {
                    num = 5;
                } else if (messageObject.t4() || messageObject.K2()) {
                    num = 5;
                    TLRPC.InputStickerSet k1 = ca7.k1(messageObject.k);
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
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.F0() != null || messageObject.J3() || ca7.L4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            gf4 fileLoader = fh1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (gf4.O(message2, false, true).exists()) {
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
            fh1Var.Z = messageObject;
            if (fh1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ca7 ca7Var = messageObject;
            TLRPC.Chat chat = fh1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        ny5 ny5Var = new ny5(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().N0(chat.id), null, this, chat.id, false, ve2.V(chat));
                        ny5Var.a2 = false;
                        ny5Var.show();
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
                    if (view instanceof mm1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = fh1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(fh1Var.getThemedColor(jwb.vj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, am.M(10.0f), am.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) jh6.M0(2131750954, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) jh6.M0(2131752486, null));
                        spannableStringBuilder.setSpan(new j41(fh1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        e41 I = m41.b0(fh1Var).I(R.raw.msg_antispam, jh6.M0(2131752429, null), am.J2(jh6.M0(2131752430, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    j10.s(null, 2131745875, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            ca7 ca7Var2 = fh1Var.Z;
            if (ca7Var2.D == 0 || ca7Var2.z != null) {
                j10.t(null, 2131751726, arrayList, arrayList3, valueOf2);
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
                            showDialog(new adb(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        zi5 zi5Var = new zi5(chat.id, 0);
                        TLRPC.ChatFull N0 = fh1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            zi5Var.k0(N0);
                            fh1Var.presentFragment(zi5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && ve2.y(13, chat)) {
                        xk2 xk2Var = new xk2(fh1Var.getParentActivity(), chat);
                        xk2Var.r1 = new pg1(fh1Var);
                        fh1Var.showDialog(xk2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = fh1Var.Z.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && ca7.N3(messageMedia.webpage.document)) {
                    j10.t(null, 2131745586, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    j10.s(null, 2131754202, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(jh6.M0(2131745587, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(jh6.M0(2131745109, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        j10.s(null, 2131754200, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(jh6.M0(2131745587, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(jh6.M0(2131745109, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        j10.t(null, 2131745585, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(jh6.M0(2131745587, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(jh6.M0(2131745109, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = fh1Var.Z.k;
                        if (ca7.o1(message3) == null || !ca7.F3(ca7.o1(message3).document)) {
                            arrayList.add(jh6.M0(2131754362, null));
                        } else {
                            arrayList.add(jh6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = fh1Var.Z.k.media.user_id;
                        TLRPC.User X12 = j != 0 ? li7.s1(fh1Var.currentAccount).X1(Long.valueOf(j)) : null;
                        if (X12 != null && X12.id != djc.h(fh1Var.currentAccount).e() && px2.r(fh1Var.currentAccount).g0.get(Long.valueOf(X12.id)) == null) {
                            j10.s(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(fh1Var.Z.k.media.phone_number)) {
                            j10.t(null, 2131751726, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(jh6.M0(2131752609, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (ca7.L4(fh1Var.Z.k)) {
                j10.t(null, 2131745585, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(jh6.M0(2131745109, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (fh1Var.Z.J3()) {
                    j10.t(null, 2131745567, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(jh6.M0(2131745109, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (fh1Var.Z.F0() != null) {
                        if (ca7.N3(fh1Var.Z.F0())) {
                            str2 = null;
                            j10.t(null, 2131745586, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        j10.t(str2, 2131745587, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(jh6.M0(2131745109, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        j10.t(null, 2131745585, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            mg1 mg1Var = new mg1(fh1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (ve2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = ca7Var.k) != null && message.from_id != null && (X1 = fh1Var.getMessagesController().X1(Long.valueOf(fh1Var.Z.k.from_id.user_id))) != null && !rjc.D(X1)) {
                    fh1Var.getMessagesController().K0(chat, X1, new qv0(fh1Var, arrayList, arrayList3, arrayList2, mg1Var, (byte) 2));
                    return true;
                }
            }
            mg1Var.run();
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
            jd jdVar = new jd((byte) 7, (Context) getParentActivity(), (Object) this);
            this.e0 = jdVar;
            jdVar.setOutlineProvider(new rj((byte) 2));
            this.e0.setClipToOutline(true);
            this.e0.setWillNotDraw(false);
            this.e0.setVisibility(4);
            fy fyVar = new fy(getParentActivity());
            this.f0 = fyVar;
            fyVar.setBackgroundColor(0);
            if (z) {
                this.e0.addView(this.f0, b1f.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, b1f.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            dh1 dh1Var = this.Y;
            jd jdVar2 = this.e0;
            int i = am.u;
            dh1Var.addView(jdVar2, 1, new FrameLayout.LayoutParams(i, i));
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
            ca7 ca7Var = (ca7) arrayList4.get(i);
            long j = (ca7Var == null || (tL_channelAdminLogEvent2 = ca7Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (ca7Var.m1 <= 0) {
                int i2 = R0;
                R0 = i2 + 1;
                ca7Var.m1 = i2;
            }
            int i3 = i + 1;
            ca7 ca7Var2 = i3 < arrayList4.size() ? (ca7) arrayList4.get(i3) : null;
            long j2 = (ca7Var2 == null || (tL_channelAdminLogEvent = ca7Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(ca7Var);
            } else {
                arrayList2.add(ca7Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = ca7Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((ca7) arrayList3.get(size2)).U == 1; size2--) {
                    arrayList6.add((ca7) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    ca7 ca7Var3 = (ca7) j10.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.x0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(ca7Var3.T);
                    HashSet hashSet = this.r0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            e1(0, (ca7) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        e1(arrayList3.size() - 1, ca7Var3);
                        arrayList2.add(ca7Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = ca7Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        ca7Var3.M1 = true;
                        this.F.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.F.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = ca7Var.T;
                    ca7 J0 = J0(j3, ca7Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(J0);
                }
                if (!arrayList6.isEmpty()) {
                    ca7 ca7Var4 = (ca7) j10.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(J0(ca7Var4.T, ca7Var4.L1.user_id, arrayList6, true, false));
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
        ct3 ct3Var;
        if (Build.VERSION.SDK_INT < 31 || (ct3Var = this.d) == null) {
            return;
        }
        if (h2e.a(i, 4)) {
            i45 e = this.glassEngine.e();
            e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
            ct3Var.h(e);
        }
        dh1 dh1Var = this.Y;
        Objects.requireNonNull(dh1Var);
        ct3Var.e(new ic0(dh1Var, (byte) 3), this.Y.getWidth(), this.Y.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [ca7, org.telegram.tgnet.TLRPC$ChannelParticipant] */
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
        TLRPC.User X1;
        if (this.Z == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        rg1 rg1Var = this.H0;
        if (rg1Var != null) {
            rg1Var.dismiss();
        }
        ca7 ca7Var = this.Z;
        if (ca7Var != null) {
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
                    String str = ca7Var.k.attachPath;
                    if (str != null && str.length() > 0 && !kq1.u(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        gf4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.Z.k;
                        fileLoader.getClass();
                        str = gf4.O(message, false, true).toString();
                    }
                    int i2 = this.Z.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || o21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.Z = null;
                            this.a0 = null;
                            return;
                        }
                        MediaController.c0(str, getParentActivity(), this.Z.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = ca7Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.Z.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        gf4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.Z.k;
                        fileLoader2.getClass();
                        File O = gf4.O(message2, false, true);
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
                                    ie9 ie9Var = (ie9) this.w.L(K0);
                                    if (ie9Var != null) {
                                        this.j0 = ie9Var.a.getTop();
                                    } else {
                                        this.i0 = -1;
                                    }
                                } else {
                                    this.i0 = -1;
                                }
                            }
                            iwb u = jwb.u(file, this.Z.J0(), null, true);
                            if (u != null) {
                                presentFragment(new zyb(u));
                            } else {
                                this.i0 = -1;
                                if (getParentActivity() == null) {
                                    this.Z = null;
                                    this.a0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M02 = jh6.M0(R.string.AppName, null);
                                ce ceVar = alertDialog$Builder.a;
                                ceVar.S = M02;
                                ceVar.U = jh6.M0(2131748930, null);
                                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                                showDialog(ceVar);
                            }
                        } else if (jh6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M03 = jh6.M0(R.string.AppName, null);
                            ce ceVar2 = alertDialog$Builder2.a;
                            ceVar2.S = M03;
                            ceVar2.U = jh6.M0(2131748931, null);
                            alertDialog$Builder2.j(jh6.M0(2131747489, null), null);
                            showDialog(ceVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = ca7Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !kq1.u(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        gf4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.Z.k;
                        fileLoader3.getClass();
                        str3 = gf4.O(message3, false, true).toString();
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, jh6.M0(2131745109, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new adb(getParentActivity(), this, ca7.k1(this.Z.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !o21.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String C = gf4.C(this.Z.F0());
                                if (TextUtils.isEmpty(C)) {
                                    C = this.Z.T0();
                                }
                                String str4 = C;
                                String str5 = this.Z.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !kq1.u(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    gf4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.Z.k;
                                    fileLoader4.getClass();
                                    str5 = gf4.O(message4, false, true).toString();
                                }
                                MediaController.c0(str5, getParentActivity(), this.Z.J3() ? 3 : 2, str4, this.Z.F0() != null ? this.Z.F0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            break;
                        case 11:
                            li7.s1(this.currentAccount).F4(this.Z, ca7Var.F0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.Z.k.media.user_id);
                                    bundle.putString("phone", this.Z.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new gw2(bundle));
                                    break;
                                case 16:
                                    am.g(ca7Var.k.media.phone_number);
                                    m41.b0(this).i(jh6.M0(2131746953, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.Z.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        lf4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.a0 != null) {
                                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(fi3.n(this.a0.peer)));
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
                                            getConnectionsManager().sendRequest(tL_channels_reportAntiSpamFalsePositive, new jg1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().c0(chat.id, getMessagesController().m1(this.Z.k.from_id), false, new ng1(this, b));
                                            if ((this.Z.k.from_id instanceof TLRPC.TL_peerUser) && m41.a(this) && (X1 = getMessagesController().X1(Long.valueOf(this.Z.k.from_id.user_id))) != null) {
                                                m41.D(this, X1, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = ca7Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !kq1.u(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        gf4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.Z.k;
                        fileLoader5.getClass();
                        str6 = gf4.O(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || o21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.Z = null;
                        this.a0 = null;
                        return;
                    }
                    MediaController.c0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long a1 = ca7Var.a1();
                if (0 != a1) {
                    if (a1 > 0) {
                        TLRPC.User X13 = li7.s1(this.currentAccount).X1(Long.valueOf(a1));
                        if (X13 != null) {
                            spannableStringBuilder.append((CharSequence) px2.m(0, X13.first_name, X13.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (a1 < 0 && (M0 = li7.s1(this.currentAccount).M0(Long.valueOf(-a1))) != null) {
                        spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(ca7Var.v)) {
                    spannableStringBuilder.append((CharSequence) ca7Var.k.message);
                } else {
                    spannableStringBuilder.append(ca7Var.v);
                }
                am.g(spannableStringBuilder);
                m41.b0(this).i(jh6.M0(2131748316, null)).j();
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
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(am.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        hxb.h(jwb.G8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), b1f.o(-1, 8));
            } else {
                c8 c8Var = new c8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                c8Var.setMinimumWidth(am.M(200.0f));
                c8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    c8Var.d(getThemedColor(jwb.q7), getThemedColor(jwb.p7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8Var.setOnClickListener(new cg((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        qg1 qg1Var = new qg1(this, this.Y.getContext(), (byte) 0);
        qg1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, b1f.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        qg1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        rg1 rg1Var = new rg1(this, qg1Var);
        this.H0 = rg1Var;
        rg1Var.e = true;
        rg1Var.c = (short) 220;
        rg1Var.setOutsideTouchable(true);
        this.H0.setClippingEnabled(true);
        this.H0.setAnimationStyle(R.style.PopupContextAnimation);
        this.H0.setFocusable(true);
        qg1Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
        this.H0.setInputMethodMode(2);
        this.H0.setSoftInputMode(48);
        this.H0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - qg1Var.getMeasuredWidth()) + rect.left) - am.M(28.0f);
        if (left < am.M(6.0f)) {
            left = am.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - am.M(6.0f)) - qg1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - am.M(6.0f)) - qg1Var.getMeasuredWidth();
        }
        if (am.R1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.Y.getHeight();
        int M = am.M(48.0f) + qg1Var.getMeasuredHeight();
        int J = this.Y.J();
        if (J > am.M(20.0f)) {
            height += J;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > am.M(240.0f)) {
                i += am.M(240.0f) - M;
            }
            if (i < this.w.getY() + am.M(24.0f)) {
                i = (int) (this.w.getY() + am.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - am.M(8.0f)) {
                    i = i3 - am.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : am.m;
        }
        qg1Var.setMaxHeight(height - i);
        this.H0.showAtLocation(this.w, 51, left, i);
        this.H0.b();
    }

    public final void V0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().k4(tL_channels_channelParticipants.users, false);
            getMessagesController().d4(tL_channels_channelParticipants.chats, false);
            this.v0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                sg1 sg1Var = new sg1();
                sg1Var.user_id = getMessagesController().O3;
                sg1Var.peer = getMessagesController().y1(sg1Var.user_id);
                long j = getMessagesController().O3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new jg1(this, (byte) 1));
                }
                this.v0.add(0, sg1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof lb) {
                ((lb) dialog).U0(this.v0);
            }
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        ca7 ca7Var;
        int i = 0;
        this.E0.N = false;
        b1(false);
        li7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        li7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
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
            vn6 vn6Var = this.m0;
            if (vn6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                ca7 ca7Var2 = new ca7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (ca7Var2.U >= 0) {
                    vn6Var.k(tL_channelAdminLogEvent.id, ca7Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            ca7 ca7Var3 = (ca7) arrayList.get(size);
            if (ca7Var3 != null && ca7Var3.U != 0 && ca7Var3.M1() >= 0) {
                this.n0.k(ca7Var3.M1(), ca7Var3);
            }
            if (ca7Var3 != null && (message = ca7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            ca7Var = null;
                            break;
                        }
                        if (size != i3) {
                            ca7Var = (ca7) arrayList.get(i3);
                            if (ca7Var.U != 1 && ca7Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (ca7Var != null) {
                        ca7Var3.C = ca7Var;
                    }
                }
                arrayList2.add(ca7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            rx6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new ng1(this, b), getClassGuid(), null);
        }
        P0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        am.W3(this.n, false, 0.3f, true, true);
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
        li7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        li7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            vn6 vn6Var = this.m0;
            if (vn6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                ca7 ca7Var = new ca7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (ca7Var.U >= 0 && (((tL_channelAdminLogEvent = ca7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !vn6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, ca7Var);
                    vn6Var.k(tL_channelAdminLogEvent2.id, ca7Var);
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
                am.W3(frameLayout, true, 0.3f, true, true);
                this.I.setVisibility(4);
                this.w.setEmptyView(null);
            }
            this.m0.b();
            arrayList.clear();
            this.o0.clear();
            P0();
        }
        this.t0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = li7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(li7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        h1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new jg1(this, (byte) 3));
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
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = li7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(li7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new jg1(this, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.wj));
        hashSet.add(Integer.valueOf(jwb.vj));
        hashSet.add(Integer.valueOf(jwb.uj));
        hashSet.add(Integer.valueOf(jwb.wf));
        hashSet.add(Integer.valueOf(jwb.vf));
        hashSet.add(Integer.valueOf(jwb.Gc));
        hashSet.add(Integer.valueOf(jwb.hf));
        hashSet.add(Integer.valueOf(jwb.Ic));
        hashSet.add(Integer.valueOf(jwb.Hc));
        hashSet.add(Integer.valueOf(jwb.kf));
        hashSet.add(Integer.valueOf(jwb.jf));
        hashSet.add(Integer.valueOf(jwb.md));
        hashSet.add(Integer.valueOf(jwb.af));
        hashSet.add(Integer.valueOf(jwb.ld));
        hashSet.add(Integer.valueOf(jwb.Ze));
        hashSet.add(Integer.valueOf(jwb.Hb));
        hashSet.add(Integer.valueOf(jwb.Fc));
        hashSet.add(Integer.valueOf(jwb.Gb));
        hashSet.add(Integer.valueOf(jwb.Ec));
        hashSet.add(Integer.valueOf(jwb.Rb));
        hashSet.add(Integer.valueOf(jwb.Ld));
        hashSet.add(Integer.valueOf(jwb.Be));
        hashSet.add(Integer.valueOf(jwb.Cc));
        hashSet.add(Integer.valueOf(jwb.Ae));
        hashSet.add(Integer.valueOf(jwb.Bc));
        hashSet.add(Integer.valueOf(jwb.ze));
        hashSet.add(Integer.valueOf(jwb.Ac));
        hashSet.add(Integer.valueOf(jwb.ye));
        hashSet.add(Integer.valueOf(jwb.zc));
        hashSet.add(Integer.valueOf(jwb.xe));
        hashSet.add(Integer.valueOf(jwb.yc));
        hashSet.add(Integer.valueOf(jwb.we));
        hashSet.add(Integer.valueOf(jwb.xc));
        hashSet.add(Integer.valueOf(jwb.ve));
        hashSet.add(Integer.valueOf(jwb.wc));
        hashSet.add(Integer.valueOf(jwb.ue));
        hashSet.add(Integer.valueOf(jwb.vc));
        hashSet.add(Integer.valueOf(jwb.te));
        hashSet.add(Integer.valueOf(jwb.uc));
        hashSet.add(Integer.valueOf(jwb.se));
        hashSet.add(Integer.valueOf(jwb.tc));
        hashSet.add(Integer.valueOf(jwb.re));
        hashSet.add(Integer.valueOf(jwb.sc));
        hashSet.add(Integer.valueOf(jwb.qe));
        hashSet.add(Integer.valueOf(jwb.rc));
        hashSet.add(Integer.valueOf(jwb.pe));
        hashSet.add(Integer.valueOf(jwb.qc));
        hashSet.add(Integer.valueOf(jwb.me));
        hashSet.add(Integer.valueOf(jwb.oe));
        hashSet.add(Integer.valueOf(jwb.ne));
        hashSet.add(Integer.valueOf(jwb.le));
        hashSet.add(Integer.valueOf(jwb.mc));
        hashSet.add(Integer.valueOf(jwb.ke));
        hashSet.add(Integer.valueOf(jwb.lc));
        hashSet.add(Integer.valueOf(jwb.je));
        hashSet.add(Integer.valueOf(jwb.kc));
        hashSet.add(Integer.valueOf(jwb.ie));
        hashSet.add(Integer.valueOf(jwb.cc));
        hashSet.add(Integer.valueOf(jwb.ge));
        hashSet.add(Integer.valueOf(jwb.ec));
        hashSet.add(Integer.valueOf(jwb.fe));
        hashSet.add(Integer.valueOf(jwb.jc));
        hashSet.add(Integer.valueOf(jwb.ee));
        hashSet.add(Integer.valueOf(jwb.be));
        hashSet.add(Integer.valueOf(jwb.ic));
        hashSet.add(Integer.valueOf(jwb.ae));
        hashSet.add(Integer.valueOf(jwb.hc));
        hashSet.add(Integer.valueOf(jwb.Zd));
        hashSet.add(Integer.valueOf(jwb.Yd));
        hashSet.add(Integer.valueOf(jwb.Yb));
        hashSet.add(Integer.valueOf(jwb.Ud));
        hashSet.add(Integer.valueOf(jwb.Xb));
        hashSet.add(Integer.valueOf(jwb.Td));
        hashSet.add(Integer.valueOf(jwb.Sd));
        hashSet.add(Integer.valueOf(jwb.Wb));
        hashSet.add(Integer.valueOf(jwb.Rd));
        hashSet.add(Integer.valueOf(jwb.Vb));
        hashSet.add(Integer.valueOf(jwb.Qd));
        hashSet.add(Integer.valueOf(jwb.Ub));
        hashSet.add(Integer.valueOf(jwb.Pd));
        hashSet.add(Integer.valueOf(jwb.Od));
        hashSet.add(Integer.valueOf(jwb.Md));
        hashSet.add(Integer.valueOf(jwb.Id));
        hashSet.add(Integer.valueOf(jwb.Qb));
        hashSet.add(Integer.valueOf(jwb.Hd));
        hashSet.add(Integer.valueOf(jwb.Pb));
        hashSet.add(Integer.valueOf(jwb.Fd));
        hashSet.add(Integer.valueOf(jwb.Ed));
        hashSet.add(Integer.valueOf(jwb.Dd));
        hashSet.add(Integer.valueOf(jwb.Cd));
        hashSet.add(Integer.valueOf(jwb.Ob));
        hashSet.add(Integer.valueOf(jwb.Bd));
        hashSet.add(Integer.valueOf(jwb.Ad));
        hashSet.add(Integer.valueOf(jwb.zd));
        hashSet.add(Integer.valueOf(jwb.xd));
        hashSet.add(Integer.valueOf(jwb.wd));
        hashSet.add(Integer.valueOf(jwb.qa));
        hashSet.add(Integer.valueOf(jwb.r7));
        hashSet.add(Integer.valueOf(jwb.zb));
        hashSet.add(Integer.valueOf(jwb.vd));
        hashSet.add(Integer.valueOf(jwb.ud));
        hashSet.add(Integer.valueOf(jwb.Nb));
        hashSet.add(Integer.valueOf(jwb.Mb));
        hashSet.add(Integer.valueOf(jwb.td));
        hashSet.add(Integer.valueOf(jwb.sd));
        hashSet.add(Integer.valueOf(jwb.rd));
        hashSet.add(Integer.valueOf(jwb.Lb));
        hashSet.add(Integer.valueOf(jwb.Kb));
        hashSet.add(Integer.valueOf(jwb.qd));
        hashSet.add(Integer.valueOf(jwb.pd));
        hashSet.add(Integer.valueOf(jwb.od));
        hashSet.add(Integer.valueOf(jwb.Jb));
        hashSet.add(Integer.valueOf(jwb.Ib));
        hashSet.add(Integer.valueOf(jwb.jd));
        hashSet.add(Integer.valueOf(jwb.Db));
        hashSet.add(Integer.valueOf(jwb.Cb));
        hashSet.add(Integer.valueOf(jwb.Bb));
        hashSet.add(Integer.valueOf(jwb.Ab));
        hashSet.add(Integer.valueOf(jwb.Yc));
        hashSet.add(Integer.valueOf(jwb.Xc));
        hashSet.add(Integer.valueOf(jwb.Wc));
        hashSet.add(Integer.valueOf(jwb.Vc));
        hashSet.add(Integer.valueOf(jwb.dd));
        hashSet.add(Integer.valueOf(jwb.cd));
        hashSet.add(Integer.valueOf(jwb.bd));
        hashSet.add(Integer.valueOf(jwb.ad));
        hashSet.add(Integer.valueOf(jwb.sb));
        hashSet.add(Integer.valueOf(jwb.wb));
        hashSet.add(Integer.valueOf(jwb.vb));
        hashSet.add(Integer.valueOf(jwb.ub));
        hashSet.add(Integer.valueOf(jwb.rb));
        hashSet.add(Integer.valueOf(jwb.tb));
        hashSet.add(Integer.valueOf(jwb.ta));
        hashSet.add(Integer.valueOf(jwb.Uc));
        hashSet.add(Integer.valueOf(jwb.ra));
        hashSet.add(Integer.valueOf(jwb.o8));
        hashSet.add(Integer.valueOf(jwb.n8));
        hashSet.add(Integer.valueOf(jwb.m8));
        hashSet.add(Integer.valueOf(jwb.l8));
        hashSet.add(Integer.valueOf(jwb.k8));
        hashSet.add(Integer.valueOf(jwb.j8));
        hashSet.add(Integer.valueOf(jwb.i8));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.B8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    public final void b1(boolean z) {
        bv bvVar = this.w;
        if (bvVar == null || this.y == null || bvVar.getChildCount() <= 0) {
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
            this.N0 = view instanceof td2 ? ((td2) view).getMessageObject().T : view instanceof mm1 ? ((mm1) view).getMessageObject().T : 0L;
            this.O0 = i2;
            this.P0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    public final int c1(ca7 ca7Var) {
        td2 td2Var = this.K0;
        if (td2Var != null) {
            td2Var.Gd = 0;
            td2Var.Hd = null;
        }
        return 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new td2(context, this.currentAccount));
            }
        }
        this.V = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        jwb.J(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!am.R1());
        this.actionBar.setBackButtonDrawable(new oe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 21));
        aa2 aa2Var = new aa2(context, null, false, null);
        this.J = aa2Var;
        ut1 ut1Var = aa2Var.h;
        if (ut1Var != null) {
            ut1Var.setTextSizePx(am.M(17.5f));
        }
        ut1 ut1Var2 = aa2Var.r;
        if (ut1Var2 != null) {
            ut1Var2.setTextSizePx(am.M(13.5f));
        }
        aa2Var.m0 = true;
        this.J.setOccupyStatusBar(!am.R1());
        this.actionBar.addView(this.J, 0, b1f.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new y20(this, b2);
        this.O = a;
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        aa2 aa2Var2 = this.J;
        TLRPC.Chat chat = this.f;
        aa2Var2.setTitle(chat.title);
        this.J.setSubtitle(jh6.M0(2131751033, null));
        this.J.setChatAvatar(chat);
        vg1 vg1Var = new vg1(this, context);
        this.fragmentView = vg1Var;
        this.Y = vg1Var;
        vg1Var.setOccupyStatusBar(!am.R1());
        this.Y.P(jwb.r0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        zm0 o = o2e.o(this.resourceProvider);
        tm0 tm0Var = this.c;
        aVar.T(tm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, b1f.e(-1, -2, 17));
        this.I.setOnTouchListener(new r8((byte) 22));
        LinearLayout linearLayout = new LinearLayout(context);
        this.K = linearLayout;
        linearLayout.setBackground(new y1a(this.M, this.Y, am.M(12.0f), jwb.f2));
        this.K.setOrientation(1);
        ImageView imageView = new ImageView(context);
        this.L = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        this.L.setImageResource(R.drawable.large_log_actions);
        this.L.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        this.L.setVisibility(8);
        this.K.addView(this.L, b1f.t(54, 54, 17, 16, 20, 16, -4));
        zb zbVar = new zb(context, (byte) 14);
        this.M = zbVar;
        zbVar.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        zb zbVar2 = this.M;
        int i2 = jwb.Zc;
        hxb.X(zbVar2, i2, null);
        this.M.setPadding(am.M(8.0f), am.M(5.0f), am.M(8.0f), am.M(5.0f));
        this.K.addView(this.M, b1f.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, b1f.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        bv bvVar = new bv((byte) 5, context, (Object) this);
        this.w = bvVar;
        bvVar.setOnItemClickListener(new no6(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        bv bvVar2 = this.w;
        ch1 ch1Var = new ch1(this, context);
        this.F = ch1Var;
        bvVar2.setAdapter(ch1Var);
        this.w.setClipToPadding(false);
        bv bvVar3 = this.w;
        int i3 = am.m;
        int i4 = this.e;
        bvVar3.setPadding(0, am.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, am.M(60.0f) + i4 + am.n);
        bv bvVar4 = this.w;
        wg1 wg1Var = new wg1(this, this.w, this.resourceProvider);
        this.E0 = wg1Var;
        bvVar4.setItemAnimator(wg1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        xs xsVar = new xs(this);
        this.y = xsVar;
        xsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        n17 n17Var = new n17(this.w, this.y);
        this.E = n17Var;
        n17Var.h = new kg1(this);
        n17Var.i = this.M0;
        this.Y.addView(this.w, b1f.c(-1.0f, -1));
        this.w.setOnScrollListener(new y(this));
        this.glassEngine.b(this.w);
        int i5 = this.i0;
        if (i5 != -1) {
            this.y.g1(i5, this.j0);
            this.i0 = -1;
        }
        q02 q02Var = new q02(context);
        this.X = q02Var;
        q02Var.setup(this.b);
        this.X.setFadeZoneTop(am.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + am.m);
        this.X.setFadeHeightTop(am.M(60.0f));
        this.X.setFadeZoneBottom(am.M(7.0f) + am.M(44.0f) + am.M(9.0f) + am.n);
        this.X.setFadeHeightBottom(am.M(60.0f));
        this.Y.addView(this.X, b1f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, b1f.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(new y1a(this.r, this.Y, am.M(18.0f), jwb.f2));
        this.n.addView(this.r, b1f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(am.M(28.0f));
        this.s.setProgressColor(jwb.x0(null, i2, false));
        this.n.addView(this.s, b1f.e(32, 32, 17));
        mm1 mm1Var = new mm1(context);
        this.N = mm1Var;
        mm1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, b1f.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        ewb ewbVar = this.resourceProvider;
        nw1 nw1Var = new nw1(context, ewbVar, o2e.b(ewbVar), tm0Var);
        this.H = nw1Var;
        nw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-am.n);
        this.H.c(4, true, false);
        nw1 nw1Var2 = this.H;
        rm0 c = nw1Var2.n.c(nw1Var2, null, false);
        c.q(nw1Var2.r);
        zr8.r(c, am.M(22.0f), 6.0f);
        nw1Var2.w = c;
        this.Y.addView(this.H, b1f.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: og1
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
                            lb lbVar = new lb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            lbVar.U0(fh1Var.v0);
                            lbVar.X1 = new kg1(fh1Var);
                            fh1Var.showDialog(lbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        ce ceVar = alertDialog$Builder.a;
                        if (z) {
                            ceVar.U = am.V2(jh6.M0(2131750936, null));
                        } else {
                            ceVar.U = am.V2(jh6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                        ceVar.S = jh6.M0(2131750934, null);
                        fh1Var.showDialog(ceVar);
                        break;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            am.w1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((vy0) ck.o(fh1Var.getParentActivity(), new ig1(fh1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(am.o());
        hxb.X(this.G, jwb.sf, null);
        this.G.setText(jh6.M0(2131745639, null));
        this.G.setPadding(am.M(24.0f), 0, am.M(24.0f), 0);
        this.H.getContainer().addView(this.G, b1f.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) { // from class: og1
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
                            lb lbVar = new lb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            lbVar.U0(fh1Var.v0);
                            lbVar.X1 = new kg1(fh1Var);
                            fh1Var.showDialog(lbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        ce ceVar = alertDialog$Builder.a;
                        if (z) {
                            ceVar.U = am.V2(jh6.M0(2131750936, null));
                        } else {
                            ceVar.U = am.V2(jh6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                        ceVar.S = jh6.M0(2131750934, null);
                        fh1Var.showDialog(ceVar);
                        break;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            am.w1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((vy0) ck.o(fh1Var.getParentActivity(), new ig1(fh1Var, (byte) 0), null).a);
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
        this.b0.setPadding(0, am.M(3.0f), 0, 0);
        this.Y.addView(this.b0, b1f.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(R.drawable.msg_calendar);
        hxb.s(this.c0, jwb.pf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, b1f.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: og1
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
                            lb lbVar = new lb(fh1Var, fh1Var.w0, fh1Var.y0, fh1Var.f.megagroup);
                            lbVar.U0(fh1Var.v0);
                            lbVar.X1 = new kg1(fh1Var);
                            fh1Var.showDialog(lbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fh1Var.getParentActivity());
                        boolean z = fh1Var.f.megagroup;
                        ce ceVar = alertDialog$Builder.a;
                        if (z) {
                            ceVar.U = am.V2(jh6.M0(2131750936, null));
                        } else {
                            ceVar.U = am.V2(jh6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                        ceVar.S = jh6.M0(2131750934, null);
                        fh1Var.showDialog(ceVar);
                        break;
                    default:
                        if (fh1Var.getParentActivity() != null) {
                            am.w1(fh1Var.O.getSearchField());
                            fh1Var.showDialog((vy0) ck.o(fh1Var.getParentActivity(), new ig1(fh1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        kua kuaVar = new kua(context);
        this.d0 = kuaVar;
        hxb.W(kuaVar, jwb.qf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(am.o());
        this.b0.addView(this.d0, b1f.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.F.D(true);
        if (this.t0 && this.p0.isEmpty()) {
            am.W3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            am.W3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.I);
        }
        bv bvVar5 = this.w;
        bvVar5.X1 = true;
        bvVar5.Y1 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(am.M(51.0f));
        this.Y.addView(this.x, b1f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        h1();
        return this.fragmentView;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011f A[LOOP:1: B:31:0x0096->B:42:0x011f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(ca7 ca7Var) {
        int i;
        int i2;
        int indexOf;
        int r0;
        ca7 messageObject;
        ArrayList arrayList = this.q0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                ch1 ch1Var = this.F;
                int i3 = ch1Var.f;
                if (K0 >= i3 && K0 < ch1Var.h) {
                    ca7 ca7Var2 = (ca7) arrayList.get(K0 - i3);
                    if (ca7Var2.U != 1 && ca7Var2.M1() != 0 && !ca7Var2.r4()) {
                        i2 = K0 - this.F.f;
                        i = (ca7Var2.M1() < ca7Var.M1() ? 1 : 0) ^ 1;
                        this.E.b = i;
                        indexOf = arrayList.indexOf(ca7Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.E.b = i;
                            }
                            ng1 ng1Var = this.J0;
                            if (ng1Var != null) {
                                am.r(ng1Var);
                                this.J0 = null;
                            }
                            this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.I0 = ca7Var.M1();
                            int indexOf2 = arrayList.indexOf(ca7Var) + this.F.f;
                            j1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof td2) {
                                    ca7 messageObject2 = ((td2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.M1() == ca7Var.M1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        c1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-am.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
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
                                    if ((childAt instanceof mm1) && (messageObject = ((mm1) childAt).getMessageObject()) != null && messageObject.M1() == ca7Var.M1()) {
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
                                td2 td2Var = this.K0;
                                if (td2Var == null) {
                                    td2Var = new td2(getParentActivity(), this.currentAccount);
                                    this.K0 = td2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                td2Var.h6 = chat != null;
                                td2Var.m6 = ve2.T(chat) && chat.megagroup;
                                r0 = this.K0.r0(ca7Var, null, false);
                            }
                            int max = Math.max(-am.M(2.0f), (this.w.getMeasuredHeight() - r0) / 2);
                            c1(ca7Var);
                            eh1 eh1Var = this.M0;
                            eh1Var.a = ca7Var;
                            eh1Var.e = max;
                            n17 n17Var = this.E;
                            n17Var.b = i;
                            eh1Var.b = indexOf2;
                            eh1Var.d = max;
                            eh1Var.c = false;
                            n17Var.d(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(ca7Var);
        if (indexOf == -1) {
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        td2 td2Var;
        ca7 messageObject;
        td2 td2Var2;
        ca7 messageObject2;
        td2 td2Var3;
        ca7 messageObject3;
        boolean z;
        if (i == ru7.n4) {
            bv bvVar = this.w;
            if (bvVar != null) {
                bvVar.m1();
                return;
            }
            return;
        }
        if (i != ru7.j2) {
            if (i == ru7.h2 || i == ru7.i2) {
                bv bvVar2 = this.w;
                if (bvVar2 != null) {
                    int childCount = bvVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof td2) && (messageObject = (td2Var = (td2) childAt).getMessageObject()) != null) {
                            if (ca7.R4(messageObject.k) || messageObject.J3()) {
                                td2Var.T3(false, true, false);
                            } else if (messageObject.h4() && !MediaController.y().I(messageObject)) {
                                td2Var.p0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != ru7.g2) {
                if (i != ru7.E4 || this.fragmentView == null) {
                    return;
                }
                this.Y.P(jwb.r0());
                this.r.invalidate();
                zb zbVar = this.M;
                if (zbVar != null) {
                    zbVar.invalidate();
                }
                this.w.m1();
                return;
            }
            Integer num = (Integer) objArr[0];
            bv bvVar3 = this.w;
            if (bvVar3 != null) {
                int childCount2 = bvVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof td2) && (messageObject2 = (td2Var2 = (td2) childAt2).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                        ca7 ca7Var = MediaController.y().v0;
                        if (ca7Var != null) {
                            messageObject2.b0 = ca7Var.b0;
                            messageObject2.i0 = ca7Var.i0;
                            messageObject2.j0 = ca7Var.j0;
                            td2Var2.Y3();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((ca7) objArr[0]).h4()) {
            MediaController.y().p0(O0(true), this.f0, this.e0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof td2) {
                    td2 td2Var4 = (td2) childAt3;
                    ca7 messageObject4 = td2Var4.getMessageObject();
                    if (this.e0 != null && messageObject4.h4() && MediaController.y().I(messageObject4)) {
                        ImageReceiver photoImage = td2Var4.getPhotoImage();
                        this.e0.setTranslationX(photoImage.L0);
                        this.e0.setTranslationY(td2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.M0);
                        this.fragmentView.invalidate();
                        this.e0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.e0 != null) {
                ca7 ca7Var2 = MediaController.y().v0;
                if (z) {
                    MediaController.y().j0(true);
                } else {
                    this.e0.setTranslationY((-am.u) - 100);
                    this.fragmentView.invalidate();
                    if (ca7Var2 != null && ca7Var2.h4() && (this.W || MediaController.y().I0 != null)) {
                        MediaController.y().j0(false);
                    }
                }
            }
        }
        bv bvVar4 = this.w;
        if (bvVar4 != null) {
            int childCount4 = bvVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof td2) && (messageObject3 = (td2Var3 = (td2) childAt4).getMessageObject()) != null) {
                    if (ca7.R4(messageObject3.k) || messageObject3.J3()) {
                        td2Var3.T3(false, true, false);
                    } else if (messageObject3.h4()) {
                        td2Var3.p0(null, false);
                        if (!MediaController.y().I(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.I5();
                            td2Var3.invalidate();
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

    public final void f1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        li7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        ny5 ny5Var = new ny5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, ve2.T(chat));
        ny5Var.Z1 = new ug1(this);
        ny5Var.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Ee));
        arrayList.add(new jxb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.G8));
        arrayList.add(new jxb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.E8));
        arrayList.add(new jxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.F8));
        arrayList.add(new jxb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.A8));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Sb));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Nd));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Tb));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Vd));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Zb));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.Wd));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.ac));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.nc));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.pc));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.oc));
        arrayList.add(new jxb(this.w, 0, new Class[]{td2.class}, (Paint) null, (Drawable[]) null, (ixb) null, jwb.gf));
        arrayList.add(new jxb(this.w, 131072, new Class[]{zg2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (ixb) null, jwb.xf));
        View view = this.r;
        int i = jwb.cd;
        arrayList.add(new jxb(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.M, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(am.M(8.0f), am.M(3.0f), am.M(8.0f), am.M(3.0f));
            this.M.setText(am.V2(jh6.M0(2131747863, null)));
            return;
        }
        if (this.y0 != null || this.w0 != null) {
            this.L.setVisibility(8);
            this.M.setPadding(am.M(8.0f), am.M(3.0f), am.M(8.0f), am.M(3.0f));
            this.M.setText(am.V2(jh6.M0(2131747862, null)));
            return;
        }
        this.L.setVisibility(0);
        this.M.setPadding(am.M(16.0f), am.M(16.0f), am.M(16.0f), am.M(16.0f));
        boolean z = this.f.megagroup;
        zb zbVar = this.M;
        if (z) {
            SpannableStringBuilder V2 = am.V2(jh6.M0(2131750971, null));
            g1(V2);
            zbVar.setText(V2);
        } else {
            SpannableStringBuilder V22 = am.V2(jh6.M0(2131750970, null));
            g1(V22);
            zbVar.setText(V22);
        }
    }

    public final void i1() {
        bv bvVar = this.w;
        if (bvVar == null) {
            return;
        }
        int childCount = bvVar.getChildCount();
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
            if (childAt instanceof be2) {
                be2 be2Var = (be2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY();
                int backgroundSizeY = this.Y.getBackgroundSizeY();
                be2Var.f = y;
                be2Var.h = backgroundSizeY;
            } else if (childAt instanceof td2) {
                td2 td2Var = (td2) childAt;
                int top = td2Var.getTop();
                td2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = td2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                td2Var.F3(i4, measuredHeight2 - i4, (this.Y.getHeightWithKeyboard() - am.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                ca7 messageObject = td2Var.getMessageObject();
                if (this.e0 != null && messageObject.h4() && MediaController.y().I(messageObject)) {
                    ImageReceiver photoImage = td2Var.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof mm1) {
                mm1 mm1Var = (mm1) childAt;
                mm1Var.i0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (mm1Var.Q()) {
                    mm1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof td2) || (childAt instanceof mm1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                wg1 wg1Var = this.E0;
                if ((wg1Var == null || (!wg1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof mm1) && ((mm1) childAt).getMessageObject().l0) {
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
        jd jdVar = this.e0;
        if (jdVar != null) {
            if (z2) {
                MediaController.y().j0(true);
            } else {
                jdVar.setTranslationY((-am.u) - 100);
                this.fragmentView.invalidate();
                ca7 ca7Var = MediaController.y().v0;
                if (ca7Var != null && ca7Var.h4() && this.W) {
                    MediaController.y().j0(false);
                }
            }
        }
        if (view != null) {
            this.N.g0((view instanceof td2 ? ((td2) view).getMessageObject() : ((mm1) view).getMessageObject()).k.date, false, true);
        }
        this.Q = false;
        if (!(view3 instanceof td2) && !(view3 instanceof mm1)) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j1() {
        bv bvVar = this.w;
        if (bvVar != null) {
            int childCount = bvVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof td2) {
                    td2 td2Var = (td2) childAt;
                    ca7 messageObject = td2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            td2Var.setDrawSelectionBackground(false);
                            td2Var.n3(false, true);
                            td2Var.p3(false, false, true);
                        }
                        td2Var.setHighlighted(this.I0 != Integer.MAX_VALUE && messageObject.M1() == this.I0);
                        if (this.I0 != Integer.MAX_VALUE) {
                            ng1 ng1Var = this.J0;
                            if (ng1Var != null) {
                                am.r(ng1Var);
                            }
                            ng1 ng1Var2 = new ng1(this, b);
                            this.J0 = ng1Var2;
                            am.g3(ng1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.x0)) {
                            td2Var.w3(null);
                        } else {
                            td2Var.w3(this.x0);
                        }
                        td2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof mm1) {
                    mm1 mm1Var = (mm1) childAt;
                    mm1Var.setMessageObject(mm1Var.getMessageObject());
                    mm1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                }
            }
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
        ru7.e().b(this, ru7.n4);
        ru7.f(this.currentAccount).b(this, ru7.j2);
        ru7.f(this.currentAccount).b(this, ru7.i2);
        ru7.f(this.currentAccount).b(this, ru7.h2);
        ru7.f(this.currentAccount).b(this, ru7.g2);
        ru7.e().b(this, ru7.E4);
        Y0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = li7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = ru7.d3;
        byte b = 4;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new jg1(this, b)), this.classGuid);
        setBulletinDelegate(new yz(b));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.e().n(this, ru7.n4);
        ru7.f(this.currentAccount).n(this, ru7.j2);
        ru7.f(this.currentAccount).n(this, ru7.i2);
        ru7.f(this.currentAccount).n(this, ru7.h2);
        ru7.f(this.currentAccount).n(this, ru7.g2);
        ru7.e().n(this, ru7.E4);
        this.z0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        dh1 dh1Var = this.Y;
        if (dh1Var != null) {
            m4d m4dVar = dh1Var.w;
            if (m4dVar != null) {
                m4dVar.b(false);
            }
            dh1Var.G = true;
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
        hl4 t = hl4.t();
        if (t.a) {
            bd0 bd0Var = (bd0) t.d;
            int i = ld0.G;
            bd0Var.b(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRemoveFromParent() {
        MediaController.y().p0(this.g0, null, null, false);
        super.onRemoveFromParent();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        System.currentTimeMillis();
        dh1 dh1Var = this.Y;
        if (dh1Var != null) {
            m4d m4dVar = dh1Var.w;
            if (m4dVar != null) {
                m4dVar.b(true);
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
                radialProgressView.setProgressColor(jwb.x0(null, jwb.Zc, false));
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
