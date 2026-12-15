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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ih1 extends e implements qv7 {
    public static int R0 = 10;
    public static final int[] S0 = {uv7.V, uv7.r, uv7.s, uv7.C, uv7.I0};
    public final HashMap A0;
    public HashMap B0;
    public boolean C0;
    public final xg1 D0;
    public n27 E;
    public ah1 E0;
    public fh1 F;
    public final ArrayList F0;
    public TextView G;
    public final wo6 G0;
    public nw1 H;
    public vg1 H0;
    public FrameLayout I;
    public int I0;
    public aa2 J;
    public rg1 J0;
    public LinearLayout K;
    public yd2 K0;
    public ImageView L;
    public int L0;
    public ac M;
    public final hh1 M0;
    public lm1 N;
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
    public gh1 Y;
    public db7 Z;
    public final q55 a;
    public TLRPC.ChannelParticipant a0;
    public final tm0 b;
    public FrameLayout b0;
    public final tm0 c;
    public ImageView c0;
    public final tt3 d;
    public yva d0;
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
    public final wo6 m0;
    public FrameLayout n;
    public final wo6 n0;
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
    public wo6 y0;
    public final qo z0;

    public ih1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.U = new int[]{2};
        this.i0 = -1;
        this.j0 = 0;
        this.k0 = true;
        this.l0 = false;
        this.m0 = new wo6();
        this.n0 = new wo6();
        this.o0 = new HashMap();
        this.p0 = new ArrayList();
        this.q0 = new ArrayList();
        this.r0 = new HashSet();
        this.w0 = null;
        this.x0 = "";
        this.z0 = new qo(S0);
        this.A0 = new HashMap();
        this.D0 = new xg1(this);
        this.F0 = new ArrayList();
        this.G0 = new wo6();
        this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.M0 = new hh1(this);
        this.O0 = -1;
        this.Q0 = new RectF();
        o45 o45Var = this.glassEngine;
        o45Var.a = new og1(this);
        q55 q55Var = new q55();
        this.a = q55Var;
        tm0 tm0Var = new tm0(q55Var, q55Var, q55Var);
        this.b = tm0Var;
        tm0Var.j = o45Var;
        if (Build.VERSION.SDK_INT < 31 || !joa.f()) {
            this.d = null;
            this.e = 0;
            tm0 tm0Var2 = new tm0(q55Var, q55Var, q55Var);
            this.c = tm0Var2;
            tm0Var2.j = this.glassEngine;
        } else {
            tt3 tt3Var = new tt3(false);
            this.d = tt3Var;
            this.glassEngine.a(tt3Var);
            p55 p55Var = new p55(q55Var);
            p55Var.d = tt3Var;
            p55Var.e = -3;
            p55Var.f = q55Var;
            if (bf6.e(262144)) {
                p55 p55Var2 = new p55(q55Var);
                p55Var2.d = tt3Var;
                p55Var2.e = -2;
                p55Var2.f = q55Var;
                tm0 tm0Var3 = new tm0(p55Var2, p55Var2, p55Var2);
                this.c = tm0Var3;
                tm0Var3.j = this.glassEngine;
                int M = bf6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
                tm0Var3.d = M;
                tm0Var3.e = M;
                tm0Var3.k = true;
                this.e = 0;
            } else {
                tm0 tm0Var4 = new tm0(p55Var, p55Var, p55Var);
                this.c = tm0Var4;
                tm0Var4.j = this.glassEngine;
                int M2 = bf6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
                tm0Var4.d = M2;
                tm0Var4.e = M2;
                this.e = bm.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static n19 Q0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (ip2 ip2Var : (ip2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), ip2.class)) {
            if (ip2Var != null) {
                Drawable drawable = ip2Var.c;
                if (drawable instanceof n19) {
                    return (n19) drawable;
                }
            }
        }
        return null;
    }

    public static void e1(int i, db7 db7Var) {
        if (db7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = db7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = db7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            db7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = ki6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        db7Var.m5();
    }

    public static CharSequence g1(SpannableStringBuilder spannableStringBuilder) {
        int t = bm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            iw1.p();
            spannableStringBuilder.setSpan(iw1.g(bm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final db7 J0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        db7 db7Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.q0;
            if (i >= arrayList2.size()) {
                db7Var = null;
                break;
            }
            db7Var = (db7) arrayList2.get(i);
            if (db7Var != null && db7Var.U == bc2.b && db7Var.J0 == j) {
                break;
            }
            i++;
        }
        if (db7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((db7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                cg4.g(e, true);
            }
            db7Var = new db7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        db7Var.U = bc2.b;
        if (!z2 || arrayList.size() <= 1) {
            db7Var.J0 = -1L;
        } else {
            db7Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(db7.H5(ki6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new h10(b2)).distinct().map(new pg1(this, b)).filter(new yh(b2)).limit(4L).toArray())), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            n19 Q0 = Q0(db7Var.v);
            if (Q0 == null) {
                Q0 = new n19(ki6.M0(z ? 2131750995 : 2131750994, null));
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
                Q0.a.t(ki6.M0(z ? 2131750995 : 2131750994, null), false, true);
            }
            Q0.setBounds(0, 0, Q0.getIntrinsicWidth(), bm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new ip2(0, Q0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        db7Var.v = spannableStringBuilder;
        db7 db7Var2 = arrayList.size() > 0 ? (db7) o40.h(1, arrayList) : null;
        if (db7Var2 != null) {
            long j3 = db7Var2.T;
            wo6 wo6Var = this.G0;
            if (!wo6Var.d(j3)) {
                long j4 = db7Var2.T;
                int i2 = R0;
                R0 = i2 + 1;
                wo6Var.k(j4, Integer.valueOf(i2));
            }
            db7Var.m1 = ((Integer) wo6Var.f(db7Var2.T)).intValue();
        }
        return db7Var;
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
            if (db7.C1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void L0(db7 db7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(R.string.AppName, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
        if (db7Var.D == 3) {
            deVar.U = ki6.M0(2131747824, null);
        } else {
            deVar.U = ki6.a0(null, null, 2131747851, db7Var.F0().mime_type);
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
    
        if (sy6.d0(r1.currentAccount).D0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (sy6.d0(r1.currentAccount).O.containsKey(r10.short_name) == false) goto L89;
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
        ih1 ih1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        db7 messageObject = view instanceof yd2 ? ((yd2) view).getMessageObject() : view instanceof lm1 ? ((lm1) view).getMessageObject() : null;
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
                if (db7.T4(messageObject.k)) {
                    num = 5;
                } else if (messageObject.u4() || messageObject.L2()) {
                    num = 5;
                    TLRPC.InputStickerSet k1 = db7.k1(messageObject.k);
                    if (k1 instanceof TLRPC.TL_inputStickerSetID) {
                        num2 = 10;
                    } else {
                        num2 = 10;
                        if (k1 instanceof TLRPC.TL_inputStickerSetShortName) {
                        }
                        c = 2;
                    }
                } else {
                    if (messageObject.i4()) {
                        if (messageObject.i4()) {
                            boolean z2 = o21.a;
                        }
                        if (messageObject.D != 12) {
                            num = 5;
                            num2 = 10;
                            c = '\b';
                        } else {
                            num = 5;
                            num2 = 10;
                            if (messageObject.H3()) {
                                c = 3;
                            }
                            c = 2;
                        }
                    }
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.F0() != null || messageObject.K3() || db7.N4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            xf4 fileLoader = ih1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (xf4.O(message2, false, true).exists()) {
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
            ih1Var.Z = messageObject;
            if (ih1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            db7 db7Var = messageObject;
            TLRPC.Chat chat = ih1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        oz5 oz5Var = new oz5(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().N0(chat.id), null, this, chat.id, false, bf2.V(chat));
                        oz5Var.a2 = false;
                        oz5Var.show();
                        return true;
                    }
                }
                ih1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != ih1Var.getMessagesController().O3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof lm1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = ih1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(ih1Var.getThemedColor(gyb.pj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, bm.M(10.0f), bm.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) ki6.M0(2131750954, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) ki6.M0(2131752486, null));
                        spannableStringBuilder.setSpan(new j41(ih1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        e41 I = m41.b0(ih1Var).I(R.raw.msg_antispam, ki6.M0(2131752429, null), bm.J2(ki6.M0(2131752430, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    o40.t(null, 2131745859, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            db7 db7Var2 = ih1Var.Z;
            if (db7Var2.D == 0 || db7Var2.z != null) {
                o40.u(null, 2131751726, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = ih1Var.Z.L1;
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
                            showDialog(new seb(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        zj5 zj5Var = new zj5(chat.id, 0);
                        TLRPC.ChatFull N0 = ih1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            zj5Var.k0(N0);
                            ih1Var.presentFragment(zj5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && bf2.y(13, chat)) {
                        jl2 jl2Var = new jl2(ih1Var.getParentActivity(), chat);
                        jl2Var.r1 = new tg1(ih1Var);
                        ih1Var.showDialog(jl2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = ih1Var.Z.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && db7.O3(messageMedia.webpage.document)) {
                    o40.u(null, 2131745570, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    o40.t(null, 2131754202, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(ki6.M0(2131745571, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(ki6.M0(2131745093, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        o40.t(null, 2131754200, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(ki6.M0(2131745571, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(ki6.M0(2131745093, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        o40.u(null, 2131745569, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(ki6.M0(2131745571, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(ki6.M0(2131745093, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = ih1Var.Z.k;
                        if (db7.o1(message3) == null || !db7.G3(db7.o1(message3).document)) {
                            arrayList.add(ki6.M0(2131754362, null));
                        } else {
                            arrayList.add(ki6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = ih1Var.Z.k.media.user_id;
                        TLRPC.User X12 = j != 0 ? oj7.s1(ih1Var.currentAccount).X1(Long.valueOf(j)) : null;
                        if (X12 != null && X12.id != ilc.h(ih1Var.currentAccount).e() && by2.r(ih1Var.currentAccount).g0.get(Long.valueOf(X12.id)) == null) {
                            o40.t(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(ih1Var.Z.k.media.phone_number)) {
                            o40.u(null, 2131751726, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(ki6.M0(2131752609, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (db7.N4(ih1Var.Z.k)) {
                o40.u(null, 2131745569, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(ki6.M0(2131745093, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (ih1Var.Z.K3()) {
                    o40.u(null, 2131745551, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(ki6.M0(2131745093, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (ih1Var.Z.F0() != null) {
                        if (db7.O3(ih1Var.Z.F0())) {
                            str2 = null;
                            o40.u(null, 2131745570, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        o40.u(str2, 2131745571, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(ki6.M0(2131745093, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        o40.u(null, 2131745569, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            qg1 qg1Var = new qg1(ih1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (bf2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = db7Var.k) != null && message.from_id != null && (X1 = ih1Var.getMessagesController().X1(Long.valueOf(ih1Var.Z.k.from_id.user_id))) != null && !wlc.D(X1)) {
                    ih1Var.getMessagesController().K0(chat, X1, new qv0(ih1Var, arrayList, arrayList3, arrayList2, qg1Var, (byte) 2));
                    return true;
                }
            }
            qg1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        ih1Var.Z = messageObject;
        if (ih1Var.getParentActivity() != null) {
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
                this.e0.addView(this.f0, l3f.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.g0 = textureView;
            textureView.setOpaque(false);
            this.f0.addView(this.g0, l3f.c(-1.0f, -1));
        }
        if (this.e0.getParent() == null) {
            gh1 gh1Var = this.Y;
            kd kdVar2 = this.e0;
            int i = bm.u;
            gh1Var.addView(kdVar2, 1, new FrameLayout.LayoutParams(i, i));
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
            db7 db7Var = (db7) arrayList4.get(i);
            long j = (db7Var == null || (tL_channelAdminLogEvent2 = db7Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (db7Var.m1 <= 0) {
                int i2 = R0;
                R0 = i2 + 1;
                db7Var.m1 = i2;
            }
            int i3 = i + 1;
            db7 db7Var2 = i3 < arrayList4.size() ? (db7) arrayList4.get(i3) : null;
            long j2 = (db7Var2 == null || (tL_channelAdminLogEvent = db7Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(db7Var);
            } else {
                arrayList2.add(db7Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = db7Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((db7) arrayList3.get(size2)).U == bc2.b; size2--) {
                    arrayList6.add((db7) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    db7 db7Var3 = (db7) o40.h(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.x0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(db7Var3.T);
                    HashSet hashSet = this.r0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            e1(0, (db7) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        e1(arrayList3.size() - 1, db7Var3);
                        arrayList2.add(db7Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = db7Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        db7Var3.M1 = true;
                        this.F.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.F.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = db7Var.T;
                    db7 J0 = J0(j3, db7Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(J0);
                }
                if (!arrayList6.isEmpty()) {
                    db7 db7Var4 = (db7) o40.h(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(J0(db7Var4.T, db7Var4.L1.user_id, arrayList6, true, false));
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
            this.S.addListener(new o91((Object) this, (byte) 4));
            this.S.setStartDelay(500L);
            this.S.start();
        }
    }

    public final void S0(int i) {
        tt3 tt3Var;
        if (Build.VERSION.SDK_INT < 31 || (tt3Var = this.d) == null) {
            return;
        }
        if (n4e.a(i, 4)) {
            y45 e = this.glassEngine.e();
            e.b(this.w.getY(), this.Y.getWidth(), this.w.getY() + this.w.getHeight());
            tt3Var.h(e);
        }
        gh1 gh1Var = this.Y;
        Objects.requireNonNull(gh1Var);
        tt3Var.e(new jc0(gh1Var, (byte) 3), this.Y.getWidth(), this.Y.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [db7, org.telegram.tgnet.TLRPC$ChannelParticipant] */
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
        vg1 vg1Var = this.H0;
        if (vg1Var != null) {
            vg1Var.dismiss();
        }
        db7 db7Var = this.Z;
        if (db7Var != null) {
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
                    String str = db7Var.k.attachPath;
                    if (str != null && str.length() > 0 && !ds1.u(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        xf4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.Z.k;
                        fileLoader.getClass();
                        str = xf4.O(message, false, true).toString();
                    }
                    int i2 = this.Z.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || o21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.Z = null;
                            this.a0 = null;
                            return;
                        }
                        MediaController.b0(str, getParentActivity(), this.Z.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = db7Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.Z.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        xf4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.Z.k;
                        fileLoader2.getClass();
                        File O = xf4.O(message2, false, true);
                        if (O.exists()) {
                            file = O;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            ys ysVar = this.y;
                            if (ysVar != null) {
                                if (ysVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.i0 = K0;
                                    qf9 qf9Var = (qf9) this.w.M(K0);
                                    if (qf9Var != null) {
                                        this.j0 = qf9Var.a.getTop();
                                    } else {
                                        this.i0 = -1;
                                    }
                                } else {
                                    this.i0 = -1;
                                }
                            }
                            fyb r = gyb.r(file, this.Z.J0(), null, true);
                            if (r != null) {
                                presentFragment(new a1c(r));
                            } else {
                                this.i0 = -1;
                                if (getParentActivity() == null) {
                                    this.Z = null;
                                    this.a0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M02 = ki6.M0(R.string.AppName, null);
                                de deVar = alertDialog$Builder.a;
                                deVar.S = M02;
                                deVar.U = ki6.M0(2131748921, null);
                                alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                                showDialog(deVar);
                            }
                        } else if (ki6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M03 = ki6.M0(R.string.AppName, null);
                            de deVar2 = alertDialog$Builder2.a;
                            deVar2.S = M03;
                            deVar2.U = ki6.M0(2131748922, null);
                            alertDialog$Builder2.j(ki6.M0(2131747473, null), null);
                            showDialog(deVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = db7Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !ds1.u(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        xf4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.Z.k;
                        fileLoader3.getClass();
                        str3 = xf4.O(message3, false, true).toString();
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, ki6.M0(2131745093, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new seb(getParentActivity(), this, db7.k1(this.Z.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !o21.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String C = xf4.C(this.Z.F0());
                                if (TextUtils.isEmpty(C)) {
                                    C = this.Z.T0();
                                }
                                String str4 = C;
                                String str5 = this.Z.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !ds1.u(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    xf4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.Z.k;
                                    fileLoader4.getClass();
                                    str5 = xf4.O(message4, false, true).toString();
                                }
                                MediaController.b0(str5, getParentActivity(), this.Z.K3() ? 3 : 2, str4, this.Z.F0() != null ? this.Z.F0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.Z = null;
                                this.a0 = null;
                                return;
                            }
                            break;
                        case 11:
                            oj7.s1(this.currentAccount).F4(this.Z, db7Var.F0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.Z.k.media.user_id);
                                    bundle.putString("phone", this.Z.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new tw2(bundle));
                                    break;
                                case 16:
                                    bm.g(db7Var.k.media.phone_number);
                                    m41.b0(this).i(ki6.M0(2131746937, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.Z.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        cg4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.a0 != null) {
                                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(si3.n(this.a0.peer)));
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
                                            getConnectionsManager().sendRequest(tL_channels_reportAntiSpamFalsePositive, new ng1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().c0(chat.id, getMessagesController().m1(this.Z.k.from_id), false, new rg1(this, b));
                                            if ((this.Z.k.from_id instanceof TLRPC.TL_peerUser) && m41.a(this) && (X1 = getMessagesController().X1(Long.valueOf(this.Z.k.from_id.user_id))) != null) {
                                                m41.D(this, X1, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = db7Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !ds1.u(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        xf4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.Z.k;
                        fileLoader5.getClass();
                        str6 = xf4.O(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || o21.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.Z = null;
                        this.a0 = null;
                        return;
                    }
                    MediaController.b0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long a1 = db7Var.a1();
                if (0 != a1) {
                    if (a1 > 0) {
                        TLRPC.User X13 = oj7.s1(this.currentAccount).X1(Long.valueOf(a1));
                        if (X13 != null) {
                            spannableStringBuilder.append((CharSequence) by2.m(0, X13.first_name, X13.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (a1 < 0 && (M0 = oj7.s1(this.currentAccount).M0(Long.valueOf(-a1))) != null) {
                        spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(db7Var.v)) {
                    spannableStringBuilder.append((CharSequence) db7Var.k.message);
                } else {
                    spannableStringBuilder.append(db7Var.v);
                }
                bm.g(spannableStringBuilder);
                m41.b0(this).i(ki6.M0(2131748307, null)).j();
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
        izb.h(gyb.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), l3f.o(-1, 8));
            } else {
                c8 c8Var = new c8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                c8Var.setMinimumWidth(bm.M(200.0f));
                c8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    c8Var.d(getThemedColor(gyb.k7), getThemedColor(gyb.j7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8Var.setOnClickListener(new dg((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        ug1 ug1Var = new ug1(this, this.Y.getContext(), (byte) 0);
        ug1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, l3f.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        ug1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        vg1 vg1Var = new vg1(this, ug1Var);
        this.H0 = vg1Var;
        vg1Var.e = true;
        vg1Var.c = (short) 220;
        vg1Var.setOutsideTouchable(true);
        this.H0.setClippingEnabled(true);
        this.H0.setAnimationStyle(R.style.PopupContextAnimation);
        this.H0.setFocusable(true);
        ug1Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
        this.H0.setInputMethodMode(2);
        this.H0.setSoftInputMode(48);
        this.H0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - ug1Var.getMeasuredWidth()) + rect.left) - bm.M(28.0f);
        if (left < bm.M(6.0f)) {
            left = bm.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - bm.M(6.0f)) - ug1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - bm.M(6.0f)) - ug1Var.getMeasuredWidth();
        }
        if (bm.R1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.Y.getHeight();
        int M = bm.M(48.0f) + ug1Var.getMeasuredHeight();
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
        ug1Var.setMaxHeight(height - i);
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
                wg1 wg1Var = new wg1();
                wg1Var.user_id = getMessagesController().O3;
                wg1Var.peer = getMessagesController().y1(wg1Var.user_id);
                long j = getMessagesController().O3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new ng1(this, (byte) 1));
                }
                this.v0.add(0, wg1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).U0(this.v0);
            }
        }
    }

    public final void W0(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        db7 db7Var;
        int i = 0;
        this.E0.N = false;
        b1(false);
        oj7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        oj7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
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
            wo6 wo6Var = this.m0;
            if (wo6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent.id);
                db7 db7Var2 = new db7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.o0, this.f, this.U, false);
                if (db7Var2.U != bc2.y) {
                    wo6Var.k(tL_channelAdminLogEvent.id, db7Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            db7 db7Var3 = (db7) arrayList.get(size);
            if (db7Var3 != null && db7Var3.U != bc2.a && db7Var3.M1() >= 0) {
                this.n0.k(db7Var3.M1(), db7Var3);
            }
            if (db7Var3 != null && (message = db7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            db7Var = null;
                            break;
                        }
                        if (size != i3) {
                            db7Var = (db7) arrayList.get(i3);
                            if (db7Var.U != bc2.b && db7Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (db7Var != null) {
                        db7Var3.C = db7Var;
                    }
                }
                arrayList2.add(db7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            sy6.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new rg1(this, b), getClassGuid(), null);
        }
        P0();
        this.t0 = false;
        if (!z) {
            this.s0 = true;
        }
        bm.W3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.I);
        fh1 fh1Var = this.F;
        if (fh1Var != null) {
            fh1Var.f();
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
        oj7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        oj7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            wo6 wo6Var = this.m0;
            if (wo6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.P = Math.min(this.P, tL_channelAdminLogEvent2.id);
                db7 db7Var = new db7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.U, false);
                if (db7Var.U != bc2.y && (((tL_channelAdminLogEvent = db7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !wo6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.p0.add(0, db7Var);
                    wo6Var.k(tL_channelAdminLogEvent2.id, db7Var);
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
        fh1 fh1Var;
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
            P0();
        }
        this.t0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = oj7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(oj7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        h1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new ng1(this, (byte) 3));
        if (!z || (fh1Var = this.F) == null) {
            return;
        }
        fh1Var.f();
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
        tL_channels_getAdminLog.channel = oj7.i1(this.f);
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
                tL_channels_getAdminLog.admins.add(oj7.s1(this.currentAccount).q1((TLRPC.User) this.y0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new ng1(this, b));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.qj));
        hashSet.add(Integer.valueOf(gyb.pj));
        hashSet.add(Integer.valueOf(gyb.oj));
        hashSet.add(Integer.valueOf(gyb.qf));
        hashSet.add(Integer.valueOf(gyb.pf));
        hashSet.add(Integer.valueOf(gyb.Ac));
        hashSet.add(Integer.valueOf(gyb.bf));
        hashSet.add(Integer.valueOf(gyb.Cc));
        hashSet.add(Integer.valueOf(gyb.Bc));
        hashSet.add(Integer.valueOf(gyb.df));
        hashSet.add(Integer.valueOf(gyb.cf));
        hashSet.add(Integer.valueOf(gyb.gd));
        hashSet.add(Integer.valueOf(gyb.Ue));
        hashSet.add(Integer.valueOf(gyb.fd));
        hashSet.add(Integer.valueOf(gyb.Te));
        hashSet.add(Integer.valueOf(gyb.Bb));
        hashSet.add(Integer.valueOf(gyb.zc));
        hashSet.add(Integer.valueOf(gyb.Ab));
        hashSet.add(Integer.valueOf(gyb.yc));
        hashSet.add(Integer.valueOf(gyb.Lb));
        hashSet.add(Integer.valueOf(gyb.Fd));
        hashSet.add(Integer.valueOf(gyb.ve));
        hashSet.add(Integer.valueOf(gyb.wc));
        hashSet.add(Integer.valueOf(gyb.ue));
        hashSet.add(Integer.valueOf(gyb.vc));
        hashSet.add(Integer.valueOf(gyb.te));
        hashSet.add(Integer.valueOf(gyb.uc));
        hashSet.add(Integer.valueOf(gyb.se));
        hashSet.add(Integer.valueOf(gyb.tc));
        hashSet.add(Integer.valueOf(gyb.re));
        hashSet.add(Integer.valueOf(gyb.sc));
        hashSet.add(Integer.valueOf(gyb.qe));
        hashSet.add(Integer.valueOf(gyb.rc));
        hashSet.add(Integer.valueOf(gyb.pe));
        hashSet.add(Integer.valueOf(gyb.qc));
        hashSet.add(Integer.valueOf(gyb.oe));
        hashSet.add(Integer.valueOf(gyb.pc));
        hashSet.add(Integer.valueOf(gyb.ne));
        hashSet.add(Integer.valueOf(gyb.oc));
        hashSet.add(Integer.valueOf(gyb.me));
        hashSet.add(Integer.valueOf(gyb.nc));
        hashSet.add(Integer.valueOf(gyb.le));
        hashSet.add(Integer.valueOf(gyb.mc));
        hashSet.add(Integer.valueOf(gyb.ke));
        hashSet.add(Integer.valueOf(gyb.lc));
        hashSet.add(Integer.valueOf(gyb.je));
        hashSet.add(Integer.valueOf(gyb.kc));
        hashSet.add(Integer.valueOf(gyb.ge));
        hashSet.add(Integer.valueOf(gyb.ie));
        hashSet.add(Integer.valueOf(gyb.he));
        hashSet.add(Integer.valueOf(gyb.fe));
        hashSet.add(Integer.valueOf(gyb.gc));
        hashSet.add(Integer.valueOf(gyb.ee));
        hashSet.add(Integer.valueOf(gyb.fc));
        hashSet.add(Integer.valueOf(gyb.de));
        hashSet.add(Integer.valueOf(gyb.ec));
        hashSet.add(Integer.valueOf(gyb.ce));
        hashSet.add(Integer.valueOf(gyb.Wb));
        hashSet.add(Integer.valueOf(gyb.ae));
        hashSet.add(Integer.valueOf(gyb.Yb));
        hashSet.add(Integer.valueOf(gyb.Zd));
        hashSet.add(Integer.valueOf(gyb.dc));
        hashSet.add(Integer.valueOf(gyb.Yd));
        hashSet.add(Integer.valueOf(gyb.Vd));
        hashSet.add(Integer.valueOf(gyb.cc));
        hashSet.add(Integer.valueOf(gyb.Ud));
        hashSet.add(Integer.valueOf(gyb.bc));
        hashSet.add(Integer.valueOf(gyb.Td));
        hashSet.add(Integer.valueOf(gyb.Sd));
        hashSet.add(Integer.valueOf(gyb.Sb));
        hashSet.add(Integer.valueOf(gyb.Od));
        hashSet.add(Integer.valueOf(gyb.Rb));
        hashSet.add(Integer.valueOf(gyb.Nd));
        hashSet.add(Integer.valueOf(gyb.Md));
        hashSet.add(Integer.valueOf(gyb.Qb));
        hashSet.add(Integer.valueOf(gyb.Ld));
        hashSet.add(Integer.valueOf(gyb.Pb));
        hashSet.add(Integer.valueOf(gyb.Kd));
        hashSet.add(Integer.valueOf(gyb.Ob));
        hashSet.add(Integer.valueOf(gyb.Jd));
        hashSet.add(Integer.valueOf(gyb.Id));
        hashSet.add(Integer.valueOf(gyb.Gd));
        hashSet.add(Integer.valueOf(gyb.Cd));
        hashSet.add(Integer.valueOf(gyb.Kb));
        hashSet.add(Integer.valueOf(gyb.Bd));
        hashSet.add(Integer.valueOf(gyb.Jb));
        hashSet.add(Integer.valueOf(gyb.zd));
        hashSet.add(Integer.valueOf(gyb.yd));
        hashSet.add(Integer.valueOf(gyb.xd));
        hashSet.add(Integer.valueOf(gyb.wd));
        hashSet.add(Integer.valueOf(gyb.Ib));
        hashSet.add(Integer.valueOf(gyb.vd));
        hashSet.add(Integer.valueOf(gyb.ud));
        hashSet.add(Integer.valueOf(gyb.td));
        hashSet.add(Integer.valueOf(gyb.rd));
        hashSet.add(Integer.valueOf(gyb.qd));
        hashSet.add(Integer.valueOf(gyb.ka));
        hashSet.add(Integer.valueOf(gyb.l7));
        hashSet.add(Integer.valueOf(gyb.tb));
        hashSet.add(Integer.valueOf(gyb.pd));
        hashSet.add(Integer.valueOf(gyb.od));
        hashSet.add(Integer.valueOf(gyb.Hb));
        hashSet.add(Integer.valueOf(gyb.Gb));
        hashSet.add(Integer.valueOf(gyb.nd));
        hashSet.add(Integer.valueOf(gyb.md));
        hashSet.add(Integer.valueOf(gyb.ld));
        hashSet.add(Integer.valueOf(gyb.Fb));
        hashSet.add(Integer.valueOf(gyb.Eb));
        hashSet.add(Integer.valueOf(gyb.kd));
        hashSet.add(Integer.valueOf(gyb.jd));
        hashSet.add(Integer.valueOf(gyb.id));
        hashSet.add(Integer.valueOf(gyb.Db));
        hashSet.add(Integer.valueOf(gyb.Cb));
        hashSet.add(Integer.valueOf(gyb.dd));
        hashSet.add(Integer.valueOf(gyb.xb));
        hashSet.add(Integer.valueOf(gyb.wb));
        hashSet.add(Integer.valueOf(gyb.vb));
        hashSet.add(Integer.valueOf(gyb.ub));
        hashSet.add(Integer.valueOf(gyb.Sc));
        hashSet.add(Integer.valueOf(gyb.Rc));
        hashSet.add(Integer.valueOf(gyb.Qc));
        hashSet.add(Integer.valueOf(gyb.Pc));
        hashSet.add(Integer.valueOf(gyb.Xc));
        hashSet.add(Integer.valueOf(gyb.Wc));
        hashSet.add(Integer.valueOf(gyb.Vc));
        hashSet.add(Integer.valueOf(gyb.Uc));
        hashSet.add(Integer.valueOf(gyb.mb));
        hashSet.add(Integer.valueOf(gyb.qb));
        hashSet.add(Integer.valueOf(gyb.pb));
        hashSet.add(Integer.valueOf(gyb.ob));
        hashSet.add(Integer.valueOf(gyb.lb));
        hashSet.add(Integer.valueOf(gyb.nb));
        hashSet.add(Integer.valueOf(gyb.na));
        hashSet.add(Integer.valueOf(gyb.Oc));
        hashSet.add(Integer.valueOf(gyb.la));
        hashSet.add(Integer.valueOf(gyb.i8));
        hashSet.add(Integer.valueOf(gyb.h8));
        hashSet.add(Integer.valueOf(gyb.g8));
        hashSet.add(Integer.valueOf(gyb.f8));
        hashSet.add(Integer.valueOf(gyb.e8));
        hashSet.add(Integer.valueOf(gyb.d8));
        hashSet.add(Integer.valueOf(gyb.c8));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.v8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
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
            int T = RecyclerView.T(childAt);
            if (T >= 0) {
                int top = childAt.getTop();
                if (z) {
                    if (top >= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = T;
                } else {
                    if (top <= i) {
                    }
                    i = childAt.getTop();
                    view = childAt;
                    i2 = T;
                }
            }
        }
        if (view != null) {
            this.N0 = view instanceof yd2 ? ((yd2) view).getMessageObject().T : view instanceof lm1 ? ((lm1) view).getMessageObject().T : 0L;
            this.O0 = i2;
            this.P0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    public final int c1(db7 db7Var) {
        yd2 yd2Var = this.K0;
        if (yd2Var != null) {
            yd2Var.Rd = 0;
            yd2Var.Sd = null;
        }
        return 0;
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
        gyb.G(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!bm.R1());
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        aa2 aa2Var = new aa2(context, null, false, null);
        this.J = aa2Var;
        ut1 ut1Var = aa2Var.h;
        if (ut1Var != null) {
            ut1Var.setTextSizePx(bm.M(17.5f));
        }
        ut1 ut1Var2 = aa2Var.r;
        if (ut1Var2 != null) {
            ut1Var2.setTextSizePx(bm.M(13.5f));
        }
        aa2Var.m0 = true;
        this.J.setOccupyStatusBar(!bm.R1());
        this.actionBar.addView(this.J, 0, l3f.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.x().a(0, R.drawable.outline_header_search);
        a.N();
        a.I = new y20(this, b2);
        this.O = a;
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        this.O.setSearchPaddingStart(7);
        this.J.setEnabled(false);
        aa2 aa2Var2 = this.J;
        TLRPC.Chat chat = this.f;
        aa2Var2.setTitle(chat.title);
        this.J.setSubtitle(ki6.M0(2131751033, null));
        this.J.setChatAvatar(chat);
        zg1 zg1Var = new zg1(this, context);
        this.fragmentView = zg1Var;
        this.Y = zg1Var;
        zg1Var.setOccupyStatusBar(!bm.R1());
        this.Y.P(gyb.p0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        zm0 o = u4e.o(this.resourceProvider);
        tm0 tm0Var = this.c;
        aVar.T(tm0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setVisibility(4);
        this.Y.addView(this.I, l3f.e(-1, -2, 17));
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
        this.K.addView(this.L, l3f.t(54, 54, 17, 16, 20, 16, -4));
        this.M = new ac(context, (byte) 14);
        this.K.setBackground(gyb.e0(bm.M(12.0f), this.M, this.Y, null));
        this.M.setTextSize(1, 14.0f);
        this.M.setGravity(17);
        ac acVar = this.M;
        int i2 = gyb.Tc;
        izb.X(acVar, i2, null);
        this.M.setPadding(bm.M(8.0f), bm.M(5.0f), bm.M(8.0f), bm.M(5.0f));
        this.K.addView(this.M, l3f.t(-2, -2, 17, 0, 0, 0, 0));
        this.I.addView(this.K, l3f.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        cv cvVar = new cv((byte) 5, context, (Object) this);
        this.w = cvVar;
        cvVar.setOnItemClickListener(new aj9(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        cv cvVar2 = this.w;
        fh1 fh1Var = new fh1(this, context);
        this.F = fh1Var;
        cvVar2.setAdapter(fh1Var);
        this.w.setClipToPadding(false);
        cv cvVar3 = this.w;
        int i3 = bm.m;
        int i4 = this.e;
        cvVar3.setPadding(0, bm.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, bm.M(60.0f) + i4 + bm.n);
        cv cvVar4 = this.w;
        ah1 ah1Var = new ah1(this, this.w, this.resourceProvider);
        this.E0 = ah1Var;
        cvVar4.setItemAnimator(ah1Var);
        this.E0.Q = true;
        this.w.setLayoutAnimation(null);
        ys ysVar = new ys(this);
        this.y = ysVar;
        ysVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        n27 n27Var = new n27(this.w, this.y);
        this.E = n27Var;
        n27Var.h = new og1(this);
        n27Var.i = this.M0;
        this.Y.addView(this.w, l3f.c(-1.0f, -1));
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
        this.X.setFadeZoneTop(bm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + bm.m);
        this.X.setFadeHeightTop(bm.M(60.0f));
        this.X.setFadeZoneBottom(bm.M(7.0f) + bm.M(44.0f) + bm.M(9.0f) + bm.n);
        this.X.setFadeHeightBottom(bm.M(60.0f));
        this.Y.addView(this.X, l3f.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.Y.addView(this.n, l3f.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(gyb.e0(bm.M(18.0f), this.r, this.Y, null));
        this.n.addView(this.r, l3f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        this.s.setProgressColor(gyb.v0(null, i2, false));
        this.n.addView(this.s, l3f.e(32, 32, 17));
        lm1 lm1Var = new lm1(context);
        this.N = lm1Var;
        lm1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.N.setImportantForAccessibility(2);
        this.Y.addView(this.N, l3f.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.Y.addView(this.actionBar);
        cyb cybVar = this.resourceProvider;
        nw1 nw1Var = new nw1(context, cybVar, u4e.b(cybVar), tm0Var);
        this.H = nw1Var;
        nw1Var.setTotalVisibilityFactor(1.0f);
        this.H.setTranslationY(-bm.n);
        this.H.c(4, true, false);
        nw1 nw1Var2 = this.H;
        rm0 c = nw1Var2.n.c(nw1Var2, null, false);
        c.q(nw1Var2.r);
        ft8.s(c, bm.M(22.0f), 6.0f);
        nw1Var2.w = c;
        this.Y.addView(this.H, l3f.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.G = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: sg1
            public final /* synthetic */ ih1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                ih1 ih1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ih1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ih1Var, ih1Var.w0, ih1Var.y0, ih1Var.f.megagroup);
                            mbVar.U0(ih1Var.v0);
                            mbVar.X1 = new og1(ih1Var);
                            ih1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ih1Var.getParentActivity());
                        boolean z = ih1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(ki6.M0(2131750936, null));
                        } else {
                            deVar.U = bm.V2(ki6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                        deVar.S = ki6.M0(2131750934, null);
                        ih1Var.showDialog(deVar);
                        break;
                    default:
                        if (ih1Var.getParentActivity() != null) {
                            bm.w1(ih1Var.O.getSearchField());
                            ih1Var.showDialog((vy0) dk.o(ih1Var.getParentActivity(), new mg1(ih1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        this.G.setTextSize(1, 15.0f);
        this.G.setTypeface(bm.o());
        izb.X(this.G, gyb.mf, null);
        this.G.setText(ki6.M0(2131745623, null));
        this.G.setPadding(bm.M(24.0f), 0, bm.M(24.0f), 0);
        this.H.getContainer().addView(this.G, l3f.e(-2, -2, 17));
        this.H.f.add(this.G);
        this.H.d(false);
        this.H.b[4] = new View.OnClickListener(this) { // from class: sg1
            public final /* synthetic */ ih1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                ih1 ih1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ih1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ih1Var, ih1Var.w0, ih1Var.y0, ih1Var.f.megagroup);
                            mbVar.U0(ih1Var.v0);
                            mbVar.X1 = new og1(ih1Var);
                            ih1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ih1Var.getParentActivity());
                        boolean z = ih1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(ki6.M0(2131750936, null));
                        } else {
                            deVar.U = bm.V2(ki6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                        deVar.S = ki6.M0(2131750934, null);
                        ih1Var.showDialog(deVar);
                        break;
                    default:
                        if (ih1Var.getParentActivity() != null) {
                            bm.w1(ih1Var.O.getSearchField());
                            ih1Var.showDialog((vy0) dk.o(ih1Var.getParentActivity(), new mg1(ih1Var, (byte) 0), null).a);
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
        this.Y.addView(this.b0, l3f.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.c0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.c0.setImageResource(R.drawable.msg_calendar);
        izb.s(this.c0, gyb.jf, null, PorterDuff.Mode.MULTIPLY);
        this.b0.addView(this.c0, l3f.e(48, 48, 53));
        this.c0.setOnClickListener(new View.OnClickListener(this) { // from class: sg1
            public final /* synthetic */ ih1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                ih1 ih1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ih1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ih1Var, ih1Var.w0, ih1Var.y0, ih1Var.f.megagroup);
                            mbVar.U0(ih1Var.v0);
                            mbVar.X1 = new og1(ih1Var);
                            ih1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ih1Var.getParentActivity());
                        boolean z = ih1Var.f.megagroup;
                        de deVar = alertDialog$Builder.a;
                        if (z) {
                            deVar.U = bm.V2(ki6.M0(2131750936, null));
                        } else {
                            deVar.U = bm.V2(ki6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
                        deVar.S = ki6.M0(2131750934, null);
                        ih1Var.showDialog(deVar);
                        break;
                    default:
                        if (ih1Var.getParentActivity() != null) {
                            bm.w1(ih1Var.O.getSearchField());
                            ih1Var.showDialog((vy0) dk.o(ih1Var.getParentActivity(), new mg1(ih1Var, (byte) 0), null).a);
                            break;
                        }
                        break;
                }
            }
        });
        yva yvaVar = new yva(context);
        this.d0 = yvaVar;
        izb.W(yvaVar, gyb.kf, null);
        this.d0.setTextSize(15);
        this.d0.setTypeface(bm.o());
        this.b0.addView(this.d0, l3f.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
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
        this.Y.addView(this.x, l3f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        h1();
        return this.fragmentView;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0121 A[LOOP:1: B:31:0x0098->B:42:0x0121, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d1(db7 db7Var) {
        int i;
        int i2;
        int indexOf;
        int q0;
        db7 messageObject;
        ArrayList arrayList = this.q0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                fh1 fh1Var = this.F;
                int i3 = fh1Var.f;
                if (K0 >= i3 && K0 < fh1Var.h) {
                    db7 db7Var2 = (db7) arrayList.get(K0 - i3);
                    if (db7Var2.U != bc2.b && db7Var2.M1() != 0 && !db7Var2.s4()) {
                        i2 = K0 - this.F.f;
                        i = (db7Var2.M1() < db7Var.M1() ? 1 : 0) ^ 1;
                        this.E.b = i;
                        indexOf = arrayList.indexOf(db7Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.E.b = i;
                            }
                            rg1 rg1Var = this.J0;
                            if (rg1Var != null) {
                                bm.r(rg1Var);
                                this.J0 = null;
                            }
                            this.I0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.I0 = db7Var.M1();
                            int indexOf2 = arrayList.indexOf(db7Var) + this.F.f;
                            j1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof yd2) {
                                    db7 messageObject2 = ((yd2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.M1() == db7Var.M1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        c1(messageObject2);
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
                                            this.w.B0(0, top, null);
                                            this.w.setOverScrollMode(2);
                                        }
                                    }
                                } else {
                                    if ((childAt instanceof lm1) && (messageObject = ((lm1) childAt).getMessageObject()) != null && messageObject.M1() == db7Var.M1()) {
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
                                yd2 yd2Var = this.K0;
                                if (yd2Var == null) {
                                    yd2Var = new yd2(getParentActivity(), this.currentAccount);
                                    this.K0 = yd2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                yd2Var.i6 = chat != null;
                                yd2Var.n6 = bf2.T(chat) && chat.megagroup;
                                q0 = this.K0.q0(db7Var, null, false);
                            }
                            int max = Math.max(-bm.M(2.0f), (this.w.getMeasuredHeight() - q0) / 2);
                            c1(db7Var);
                            hh1 hh1Var = this.M0;
                            hh1Var.a = db7Var;
                            hh1Var.e = max;
                            n27 n27Var = this.E;
                            n27Var.b = i;
                            hh1Var.b = indexOf2;
                            hh1Var.d = max;
                            hh1Var.c = false;
                            n27Var.d(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(db7Var);
        if (indexOf == -1) {
        }
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yd2 yd2Var;
        db7 messageObject;
        yd2 yd2Var2;
        db7 messageObject2;
        yd2 yd2Var3;
        db7 messageObject3;
        boolean z;
        if (i == uv7.n4) {
            cv cvVar = this.w;
            if (cvVar != null) {
                cvVar.m1();
                return;
            }
            return;
        }
        if (i != uv7.j2) {
            if (i == uv7.h2 || i == uv7.i2) {
                cv cvVar2 = this.w;
                if (cvVar2 != null) {
                    int childCount = cvVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null) {
                            if (db7.T4(messageObject.k) || messageObject.K3()) {
                                yd2Var.W3(false, true, false);
                            } else if (messageObject.i4() && !MediaController.y().H(messageObject)) {
                                yd2Var.o0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != uv7.g2) {
                if (i != uv7.E4 || this.fragmentView == null) {
                    return;
                }
                this.Y.P(gyb.p0());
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
                    if ((childAt2 instanceof yd2) && (messageObject2 = (yd2Var2 = (yd2) childAt2).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                        db7 db7Var = MediaController.y().v0;
                        if (db7Var != null) {
                            messageObject2.b0 = db7Var.b0;
                            messageObject2.i0 = db7Var.i0;
                            messageObject2.j0 = db7Var.j0;
                            yd2Var2.b4();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((db7) objArr[0]).i4()) {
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
                    db7 messageObject4 = yd2Var4.getMessageObject();
                    if (this.e0 != null && messageObject4.i4() && MediaController.y().H(messageObject4)) {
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
                db7 db7Var2 = MediaController.y().v0;
                if (z) {
                    MediaController.y().i0(true);
                } else {
                    this.e0.setTranslationY((-bm.u) - 100);
                    this.fragmentView.invalidate();
                    if (db7Var2 != null && db7Var2.i4() && (this.W || MediaController.y().I0 != null)) {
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
                    if (db7.T4(messageObject3.k) || messageObject3.K3()) {
                        yd2Var3.W3(false, true, false);
                    } else if (messageObject3.i4()) {
                        yd2Var3.o0(null, false);
                        if (!MediaController.y().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.J5();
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

    public final void f1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        oj7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        oz5 oz5Var = new oz5(this.Y.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, bf2.T(chat));
        oz5Var.Z1 = new yg1(this);
        oz5Var.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.ye));
        arrayList.add(new kzb(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.A8));
        arrayList.add(new kzb(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.y8));
        arrayList.add(new kzb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.z8));
        arrayList.add(new kzb(this.J.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.u8));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Mb));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Hd));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Nb));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Pd));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Tb));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Qd));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Ub));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.hc));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.jc));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.ic));
        arrayList.add(new kzb(this.w, 0, new Class[]{yd2.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.af));
        arrayList.add(new kzb(this.w, 131072, new Class[]{jh2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (jzb) null, gyb.rf));
        View view = this.r;
        int i = gyb.Wc;
        arrayList.add(new kzb(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.M, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.M == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.x0)) {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.V2(ki6.M0(2131747847, null)));
            return;
        }
        if (this.y0 != null || this.w0 != null) {
            this.L.setVisibility(8);
            this.M.setPadding(bm.M(8.0f), bm.M(3.0f), bm.M(8.0f), bm.M(3.0f));
            this.M.setText(bm.V2(ki6.M0(2131747846, null)));
            return;
        }
        this.L.setVisibility(0);
        this.M.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
        boolean z = this.f.megagroup;
        ac acVar = this.M;
        if (z) {
            SpannableStringBuilder V2 = bm.V2(ki6.M0(2131750971, null));
            g1(V2);
            acVar.setText(V2);
        } else {
            SpannableStringBuilder V22 = bm.V2(ki6.M0(2131750970, null));
            g1(V22);
            acVar.setText(V22);
        }
    }

    public final void i1() {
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
                yd2Var.I3(i4, measuredHeight2 - i4, (this.Y.getHeightWithKeyboard() - bm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getMeasuredWidth(), this.Y.getBackgroundSizeY(), 0, 0, 0);
                db7 messageObject = yd2Var.getMessageObject();
                if (this.e0 != null && messageObject.i4() && MediaController.y().H(messageObject)) {
                    ImageReceiver photoImage = yd2Var.getPhotoImage();
                    this.e0.setTranslationX(photoImage.L0);
                    this.e0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.M0);
                    this.fragmentView.invalidate();
                    this.e0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof lm1) {
                lm1 lm1Var = (lm1) childAt;
                lm1Var.g0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.Y.getBackgroundTranslationY(), this.Y.getBackgroundSizeY());
                if (lm1Var.W()) {
                    lm1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof yd2) || (childAt instanceof lm1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                ah1 ah1Var = this.E0;
                if ((ah1Var == null || (!ah1Var.Z(childAt) && !this.E0.Y(childAt))) && (childAt instanceof lm1) && ((lm1) childAt).getMessageObject().l0) {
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
                db7 db7Var = MediaController.y().v0;
                if (db7Var != null && db7Var.i4() && this.W) {
                    MediaController.y().i0(false);
                }
            }
        }
        if (view != null) {
            this.N.d0((view instanceof yd2 ? ((yd2) view).getMessageObject() : ((lm1) view).getMessageObject()).k.date, false, true);
        }
        this.Q = false;
        if (!(view3 instanceof yd2) && !(view3 instanceof lm1)) {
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
        cv cvVar = this.w;
        if (cvVar != null) {
            int childCount = cvVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    db7 messageObject = yd2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.C()) {
                            yd2Var.setDrawSelectionBackground(false);
                            yd2Var.o3(false, true);
                            yd2Var.q3(false, false, true);
                        }
                        yd2Var.setHighlighted(this.I0 != Integer.MAX_VALUE && messageObject.M1() == this.I0);
                        if (this.I0 != Integer.MAX_VALUE) {
                            rg1 rg1Var = this.J0;
                            if (rg1Var != null) {
                                bm.r(rg1Var);
                            }
                            rg1 rg1Var2 = new rg1(this, b);
                            this.J0 = rg1Var2;
                            bm.g3(rg1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.x0)) {
                            yd2Var.x3(null);
                        } else {
                            yd2Var.x3(this.x0);
                        }
                        yd2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof lm1) {
                    lm1 lm1Var = (lm1) childAt;
                    lm1Var.setMessageObject(lm1Var.getMessageObject());
                    lm1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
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
        uv7.e().b(this, uv7.n4);
        uv7.f(this.currentAccount).b(this, uv7.j2);
        uv7.f(this.currentAccount).b(this, uv7.i2);
        uv7.f(this.currentAccount).b(this, uv7.h2);
        uv7.f(this.currentAccount).b(this, uv7.g2);
        uv7.e().b(this, uv7.E4);
        Y0(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = oj7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = uv7.d3;
        byte b = 4;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new ng1(this, b)), this.classGuid);
        setBulletinDelegate(new zz(b));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.e().n(this, uv7.n4);
        uv7.f(this.currentAccount).n(this, uv7.j2);
        uv7.f(this.currentAccount).n(this, uv7.i2);
        uv7.f(this.currentAccount).n(this, uv7.h2);
        uv7.f(this.currentAccount).n(this, uv7.g2);
        uv7.e().n(this, uv7.E4);
        this.z0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        gh1 gh1Var = this.Y;
        if (gh1Var != null) {
            t6d t6dVar = gh1Var.w;
            if (t6dVar != null) {
                t6dVar.b(false);
            }
            gh1Var.G = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.k0 = true;
        this.l0 = true;
        wl4 wl4Var = wl4.f;
        if (wl4Var == null || !wl4Var.a) {
            return;
        }
        wl4 t = wl4.t();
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
        gh1 gh1Var = this.Y;
        if (gh1Var != null) {
            t6d t6dVar = gh1Var.w;
            if (t6dVar != null) {
                t6dVar.b(true);
            }
            gh1Var.G = false;
        }
        this.k0 = false;
        M0(false);
        if (this.l0) {
            this.l0 = false;
            fh1 fh1Var = this.F;
            if (fh1Var != null) {
                fh1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(gyb.v0(null, gyb.Tc, false));
            }
        } catch (Exception e) {
            cg4.g(e, true);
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
