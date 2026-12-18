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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ci1 extends e implements r18 {
    public static int U0 = 10;
    public static final int[] V0 = {v18.V, v18.r, v18.s, v18.C, v18.I0};
    public String A0;
    public cu6 B0;
    public final ro C0;
    public final HashMap D0;
    public HashMap E0;
    public boolean F0;
    public final rh1 G0;
    public f87 H;
    public uh1 H0;
    public zh1 I;
    public final ArrayList I0;
    public TextView J;
    public final cu6 J0;
    public gx1 K;
    public ph1 K0;
    public FrameLayout L;
    public int L0;
    public db2 M;
    public lh1 M0;
    public LinearLayout N;
    public bf2 N0;
    public ImageView O;
    public int O0;
    public ac P;
    public final bi1 P0;
    public hn1 Q;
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
    public final da5 a;
    public s12 a0;
    public final jn0 b;
    public ai1 b0;
    public final jn0 c;
    public ug7 c0;
    public final jw3 d;
    public TLRPC.ChannelParticipant d0;
    public final int e;
    public FrameLayout e0;
    public final TLRPC.Chat f;
    public ImageView f0;
    public t3b g0;
    public final ArrayList h;
    public ld h0;
    public iy i0;
    public TextureView j0;
    private Path k0;
    public int l0;
    public int m0;
    public FrameLayout n;
    public boolean n0;
    public boolean o0;
    public final cu6 p0;
    public final cu6 q0;
    public View r;
    public final HashMap r0;
    public RadialProgressView s;
    public final ArrayList s0;
    public final ArrayList t0;
    public final HashSet u0;
    public boolean v0;
    public ev w;
    public boolean w0;
    public UndoView x;
    public boolean x0;
    public zs y;
    public ArrayList y0;
    public TLRPC.TL_channelAdminLogEventsFilter z0;

    public ci1(TLRPC.Chat chat) {
        super(null);
        this.h = new ArrayList();
        this.X = new int[]{2};
        this.l0 = -1;
        this.m0 = 0;
        this.n0 = true;
        this.o0 = false;
        this.p0 = new cu6();
        this.q0 = new cu6();
        this.r0 = new HashMap();
        this.s0 = new ArrayList();
        this.t0 = new ArrayList();
        this.u0 = new HashSet();
        this.z0 = null;
        this.A0 = "";
        this.C0 = new ro(V0);
        this.D0 = new HashMap();
        this.G0 = new rh1(this);
        this.I0 = new ArrayList();
        this.J0 = new cu6();
        this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.P0 = new bi1(this);
        this.R0 = -1;
        this.T0 = new RectF();
        b95 b95Var = this.glassEngine;
        b95Var.a = new ih1(this);
        da5 da5Var = new da5();
        this.a = da5Var;
        jn0 jn0Var = new jn0(da5Var, da5Var, da5Var);
        this.b = jn0Var;
        jn0Var.j = b95Var;
        if (Build.VERSION.SDK_INT < 31 || !hwa.f()) {
            this.d = null;
            this.e = 0;
            jn0 jn0Var2 = new jn0(da5Var, da5Var, da5Var);
            this.c = jn0Var2;
            jn0Var2.j = this.glassEngine;
        } else {
            jw3 jw3Var = new jw3(false);
            this.d = jw3Var;
            this.glassEngine.a(jw3Var);
            ca5 ca5Var = new ca5(da5Var);
            ca5Var.d = jw3Var;
            ca5Var.e = -3;
            ca5Var.f = da5Var;
            if (fk6.e(262144)) {
                ca5 ca5Var2 = new ca5(da5Var);
                ca5Var2.d = jw3Var;
                ca5Var2.e = -2;
                ca5Var2.f = da5Var;
                jn0 jn0Var3 = new jn0(ca5Var2, ca5Var2, ca5Var2);
                this.c = jn0Var3;
                jn0Var3.j = this.glassEngine;
                int M = fk6.e(262144) ? cm.M(8.0f) : cm.M(48.0f);
                jn0Var3.d = M;
                jn0Var3.e = M;
                jn0Var3.k = true;
                this.e = 0;
            } else {
                jn0 jn0Var4 = new jn0(ca5Var, ca5Var, ca5Var);
                this.c = jn0Var4;
                jn0Var4.j = this.glassEngine;
                int M2 = fk6.e(262144) ? cm.M(8.0f) : cm.M(48.0f);
                jn0Var4.d = M2;
                jn0Var4.e = M2;
                this.e = cm.M(48.0f);
            }
        }
        this.f = chat;
    }

    public static f89 X0(CharSequence charSequence) {
        if (!(charSequence instanceof Spannable)) {
            return null;
        }
        for (mq2 mq2Var : (mq2[]) ((Spannable) charSequence).getSpans(0, charSequence.length(), mq2.class)) {
            if (mq2Var != null) {
                Drawable drawable = mq2Var.c;
                if (drawable instanceof f89) {
                    return (f89) drawable;
                }
            }
        }
        return null;
    }

    public static void l1(int i, ug7 ug7Var) {
        if (ug7Var == null) {
            return;
        }
        if (i <= 0) {
            TLRPC.ReplyMarkup replyMarkup = ug7Var.k.reply_markup;
            if (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) {
                ((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.clear();
            }
            TLRPC.ReplyMarkup replyMarkup2 = ug7Var.k.reply_markup;
            if (replyMarkup2 instanceof TLRPC.TL_replyKeyboardMarkup) {
                ((TLRPC.TL_replyKeyboardMarkup) replyMarkup2).rows.clear();
            }
        } else {
            TLRPC.TL_replyInlineMarkup tL_replyInlineMarkup = new TLRPC.TL_replyInlineMarkup();
            ug7Var.k.reply_markup = tL_replyInlineMarkup;
            TL_keyboard.TL_keyboardInlineButtonRow tL_keyboardInlineButtonRow = new TL_keyboard.TL_keyboardInlineButtonRow();
            tL_replyInlineMarkup.rows.add(tL_keyboardInlineButtonRow);
            TL_keyboard.TL_keyboardInlineButton tL_keyboardInlineButton = new TL_keyboard.TL_keyboardInlineButton();
            tL_keyboardInlineButton.text = on6.G(i, "EventLogExpandMore", new Object[0]);
            tL_keyboardInlineButtonRow.buttons.add(tL_keyboardInlineButton);
        }
        ug7Var.p5();
    }

    public static CharSequence n1(SpannableStringBuilder spannableStringBuilder) {
        int t = cm.t(spannableStringBuilder, "\n\n");
        if (t >= 0 && Build.VERSION.SDK_INT >= 29) {
            bx1.p();
            spannableStringBuilder.setSpan(bx1.g(cm.M(8.0f)), t + 1, t + 2, 33);
        }
        return spannableStringBuilder;
    }

    public final ug7 Q0(long j, long j2, ArrayList arrayList, boolean z, boolean z2) {
        ug7 ug7Var;
        byte b = 0;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t0;
            if (i >= arrayList2.size()) {
                ug7Var = null;
                break;
            }
            ug7Var = (ug7) arrayList2.get(i);
            if (ug7Var != null && ug7Var.U == ed2.b && ug7Var.J0 == j) {
                break;
            }
            i++;
        }
        if (ug7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.dialog_id = -this.f.id;
            tL_message.id = -1;
            try {
                tL_message.date = ((ug7) arrayList.get(0)).k.date;
            } catch (Exception e) {
                pj4.g(e, true);
            }
            ug7Var = new ug7(this.currentAccount, tL_message, false, false);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
        ug7Var.U = ed2.b;
        if (!z2 || arrayList.size() <= 1) {
            ug7Var.J0 = -1L;
        } else {
            ug7Var.J0 = j;
        }
        byte b2 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ug7.K5(on6.G(arrayList.size(), z2 ? "EventLogDeletedMultipleMessagesToExpand" : "EventLogDeletedMultipleMessages", TextUtils.join(", ", Collection.-EL.stream(arrayList).map(new m10(b2)).distinct().map(new jh1(this, b)).filter(new zh(b2)).limit(4L).toArray())), "un1", X1));
        if (z2 && arrayList.size() > 1) {
            f89 X0 = X0(ug7Var.v);
            if (X0 == null) {
                X0 = new f89(on6.M0(z ? 2131750995 : 2131750994, null));
                Typeface o = cm.o();
                jo joVar = X0.a;
                joVar.x(o);
                joVar.w(cm.M(10.0f));
                if (X0.c != -1) {
                    X0.c = -1;
                    X0.invalidateSelf();
                }
                X0.a(503316480);
            } else {
                X0.a.t(on6.M0(z ? 2131750995 : 2131750994, null), false, true);
            }
            X0.setBounds(0, 0, X0.getIntrinsicWidth(), cm.M(17.33f));
            spannableStringBuilder.append((CharSequence) " S");
            spannableStringBuilder.setSpan(new mq2(0, X0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        ug7Var.v = spannableStringBuilder;
        ug7 ug7Var2 = arrayList.size() > 0 ? (ug7) y40.g(1, arrayList) : null;
        if (ug7Var2 != null) {
            long j3 = ug7Var2.T;
            cu6 cu6Var = this.J0;
            if (!cu6Var.d(j3)) {
                long j4 = ug7Var2.T;
                int i2 = U0;
                U0 = i2 + 1;
                cu6Var.k(j4, Integer.valueOf(i2));
            }
            ug7Var.m1 = ((Integer) cu6Var.f(ug7Var2.T)).intValue();
        }
        return ug7Var;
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
        if (!chat.megagroup || this.y0 == null || !dg2.w(2, chat)) {
            return;
        }
        int i = 0;
        while (true) {
            if (i >= this.y0.size()) {
                break;
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.y0.get(i);
            if (ug7.C1(channelParticipant.peer) != j) {
                i++;
            } else if (!channelParticipant.can_edit) {
                return;
            }
        }
    }

    public final void S0(ug7 ug7Var) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(R.string.AppName, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        if (ug7Var.D == 3) {
            eeVar.X = on6.M0(2131747788, null);
        } else {
            eeVar.X = on6.a0(null, null, 2131747815, ug7Var.F0().mime_type);
        }
        showDialog(eeVar);
    }

    public final void T0(boolean z) {
        zs zsVar = this.y;
        if (zsVar == null || this.n0) {
            return;
        }
        int K0 = zsVar.K0();
        if ((K0 == -1 ? 0 : Math.abs(this.y.M0() - K0) + 1) > 0) {
            this.I.getClass();
            if (K0 > (z ? 4 : 1) || this.w0 || this.v0) {
                return;
            }
            f1(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:220:0x018c, code lost:
    
        if (l47.d0(r1.currentAccount).D0(r10.id, true) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01a5, code lost:
    
        r10 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x01a3, code lost:
    
        if (l47.d0(r1.currentAccount).R.containsKey(r10.short_name) == false) goto L89;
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
        TLRPC.User X1;
        ci1 ci1Var = this;
        Integer valueOf = Integer.valueOf(R.drawable.msg_gif);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_copy);
        Integer valueOf3 = Integer.valueOf(R.drawable.msg_gallery);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_download);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_share);
        ug7 messageObject = view instanceof bf2 ? ((bf2) view).getMessageObject() : view instanceof hn1 ? ((hn1) view).getMessageObject() : null;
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
                if (ug7.W4(messageObject.k)) {
                    num = 5;
                } else if (messageObject.x4() || messageObject.O2()) {
                    num = 5;
                    TLRPC.InputStickerSet k1 = ug7.k1(messageObject.k);
                    if (k1 instanceof TLRPC.TL_inputStickerSetID) {
                        num2 = 10;
                    } else {
                        num2 = 10;
                        if (k1 instanceof TLRPC.TL_inputStickerSetShortName) {
                        }
                        c = 2;
                    }
                } else {
                    if (messageObject.l4()) {
                        if (messageObject.l4()) {
                            boolean z2 = g31.a;
                        }
                        if (messageObject.D != 12) {
                            num = 5;
                            num2 = 10;
                            c = '\b';
                        } else {
                            num = 5;
                            num2 = 10;
                            if (messageObject.K3()) {
                                c = 3;
                            }
                            c = 2;
                        }
                    }
                    if ((messageObject.k.media instanceof TLRPC.TL_messageMediaPhoto) || messageObject.F0() != null || messageObject.N3() || ug7.Q4(messageObject.k)) {
                        String str3 = messageObject.k.attachPath;
                        boolean z3 = (str3 == null || str3.length() == 0 || !new File(messageObject.k.attachPath).exists()) ? false : true;
                        if (z3) {
                            num = 5;
                            z = z3;
                        } else {
                            kj4 fileLoader = ci1Var.getFileLoader();
                            z = z3;
                            TLRPC.Message message2 = messageObject.k;
                            fileLoader.getClass();
                            num = 5;
                            if (kj4.O(message2, false, true).exists()) {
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
            ci1Var.c0 = messageObject;
            if (ci1Var.getParentActivity() != null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ug7 ug7Var = messageObject;
            TLRPC.Chat chat = ci1Var.f;
            if (chat == null || tL_channelAdminLogEvent2 == null) {
                num3 = valueOf4;
            } else {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                num3 = valueOf4;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) {
                    TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite tL_channelAdminLogEventActionParticipantJoinByInvite = (TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) channelAdminLogEventAction;
                    if (tL_channelAdminLogEventActionParticipantJoinByInvite.invite != null) {
                        r46 r46Var = new r46(getParentActivity(), tL_channelAdminLogEventActionParticipantJoinByInvite.invite, getMessagesController().N0(chat.id), null, this, chat.id, false, dg2.V(chat));
                        r46Var.d2 = false;
                        r46Var.show();
                        return true;
                    }
                }
                ci1Var = this;
            }
            if (tL_channelAdminLogEvent2 != null) {
                num4 = 4;
                if ((!(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || tL_channelAdminLogEvent2.user_id != ci1Var.getMessagesController().R3) && !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionToggleAntiSpam)) {
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                } else {
                    if (view instanceof hn1) {
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = ci1Var.getParentActivity().getResources().getDrawable(R.drawable.attach_arrow_right).mutate();
                        mutate.setColorFilter(new PorterDuffColorFilter(ci1Var.getThemedColor(j6c.pj), PorterDuff.Mode.MULTIPLY));
                        mutate.setBounds(0, 0, cm.M(10.0f), cm.M(10.0f));
                        spannableString.setSpan(new ImageSpan(mutate, 2), 0, spannableString.length(), 33);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) on6.M0(2131750954, null)).append((CharSequence) "\u2009").append((CharSequence) spannableString).append((CharSequence) "\u2009").append((CharSequence) on6.M0(2131752486, null));
                        spannableStringBuilder.setSpan(new a51(ci1Var, (byte) 2), 0, spannableStringBuilder.length(), 33);
                        w41 I = d51.b0(ci1Var).I(R.raw.msg_antispam, on6.M0(2131752429, null), cm.J2(on6.M0(2131752430, null), spannableStringBuilder, "%s"));
                        I.j = 5000;
                        I.j();
                        return true;
                    }
                    tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                    y40.t(null, 2131745823, arrayList, R.drawable.msg_notspam, arrayList3);
                    arrayList2.add(34);
                    arrayList.add(null);
                    arrayList3.add(null);
                    arrayList2.add(null);
                }
            } else {
                tL_channelAdminLogEvent = tL_channelAdminLogEvent2;
                num4 = 4;
            }
            ug7 ug7Var2 = ci1Var.c0;
            if (ug7Var2.D == 0 || ug7Var2.z != null) {
                y40.u(null, 2131751726, arrayList, arrayList3, valueOf2);
                arrayList2.add(3);
            }
            if (c == 1) {
                TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent3 = ci1Var.c0.L1;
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
                            showDialog(new lmb(getParentActivity(), this, inputStickerSet2, null, null, null));
                            return true;
                        }
                    } else if (channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeEmojiStickerSet) {
                        ro5 ro5Var = new ro5(chat.id, 0);
                        TLRPC.ChatFull N0 = ci1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            ro5Var.q0(N0);
                            ci1Var.presentFragment(ro5Var);
                        }
                    } else if ((channelAdminLogEventAction2 instanceof TLRPC.TL_channelAdminLogEventActionChangeHistoryTTL) && dg2.y(13, chat)) {
                        mm2 mm2Var = new mm2(ci1Var.getParentActivity(), chat);
                        mm2Var.u1 = new nh1(ci1Var);
                        ci1Var.showDialog(mm2Var);
                    }
                }
            } else if (c == 3) {
                TLRPC.MessageMedia messageMedia = ci1Var.c0.k.media;
                if ((messageMedia instanceof TLRPC.TL_messageMediaWebPage) && ug7.R3(messageMedia.webpage.document)) {
                    y40.u(null, 2131745534, arrayList, arrayList3, valueOf);
                    arrayList2.add(11);
                }
            } else if (c != 4) {
                Integer num5 = num2;
                Integer num6 = num3;
                if (c == 5) {
                    y40.t(null, 2131754202, arrayList, R.drawable.msg_language, arrayList3);
                    arrayList2.add(num);
                    arrayList.add(on6.M0(2131745535, null));
                    arrayList3.add(num6);
                    arrayList2.add(num5);
                    arrayList.add(on6.M0(2131745057, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num7 = num;
                    if (c == '\n') {
                        y40.t(null, 2131754200, arrayList, R.drawable.msg_theme, arrayList3);
                        arrayList2.add(num7);
                        arrayList.add(on6.M0(2131745535, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(on6.M0(2131745057, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 6) {
                        y40.u(null, 2131745533, arrayList, arrayList3, valueOf3);
                        arrayList2.add(7);
                        arrayList.add(on6.M0(2131745535, null));
                        arrayList3.add(num6);
                        arrayList2.add(num5);
                        arrayList.add(on6.M0(2131745057, null));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else if (c == 7) {
                        TLRPC.Message message3 = ci1Var.c0.k;
                        if (ug7.o1(message3) == null || !ug7.J3(ug7.o1(message3).document)) {
                            arrayList.add(on6.M0(2131754362, null));
                        } else {
                            arrayList.add(on6.M0(2131754364, null));
                        }
                        arrayList3.add(Integer.valueOf(R.drawable.msg_sticker));
                        arrayList2.add(9);
                    } else if (c == '\b') {
                        long j = ci1Var.c0.k.media.user_id;
                        TLRPC.User X12 = j != 0 ? ep7.s1(ci1Var.currentAccount).X1(Long.valueOf(j)) : null;
                        if (X12 != null && X12.id != ztc.h(ci1Var.currentAccount).e() && gz2.r(ci1Var.currentAccount).j0.get(Long.valueOf(X12.id)) == null) {
                            y40.t(null, 2131754437, arrayList, R.drawable.msg_addcontact, arrayList3);
                            arrayList2.add(15);
                        }
                        if (!TextUtils.isEmpty(ci1Var.c0.k.media.phone_number)) {
                            y40.u(null, 2131751726, arrayList, arrayList3, valueOf2);
                            arrayList2.add(16);
                            arrayList.add(on6.M0(2131752609, null));
                            arrayList3.add(Integer.valueOf(R.drawable.msg_calls));
                            arrayList2.add(17);
                        }
                    }
                }
            } else if (ug7.Q4(ci1Var.c0.k)) {
                y40.u(null, 2131745533, arrayList, arrayList3, valueOf3);
                arrayList2.add(num4);
                arrayList.add(on6.M0(2131745057, null));
                arrayList3.add(valueOf5);
                arrayList2.add(6);
            } else {
                Integer num8 = num4;
                if (ci1Var.c0.N3()) {
                    y40.u(null, 2131745515, arrayList, arrayList3, num3);
                    arrayList2.add(num2);
                    arrayList.add(on6.M0(2131745057, null));
                    arrayList3.add(valueOf5);
                    arrayList2.add(6);
                } else {
                    Integer num9 = num2;
                    Integer num10 = num3;
                    if (ci1Var.c0.F0() != null) {
                        if (ug7.R3(ci1Var.c0.F0())) {
                            str2 = null;
                            y40.u(null, 2131745534, arrayList, arrayList3, valueOf);
                            arrayList2.add(11);
                        } else {
                            str2 = null;
                        }
                        y40.u(str2, 2131745535, arrayList, arrayList3, num10);
                        arrayList2.add(num9);
                        arrayList.add(on6.M0(2131745057, str2));
                        arrayList3.add(valueOf5);
                        arrayList2.add(6);
                    } else {
                        y40.u(null, 2131745533, arrayList, arrayList3, valueOf3);
                        arrayList2.add(num8);
                    }
                }
            }
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent4 = tL_channelAdminLogEvent;
            kh1 kh1Var = new kh1(ci1Var, arrayList2, arrayList, arrayList3, view, f, f2);
            if (dg2.w(2, chat) && tL_channelAdminLogEvent4 != null) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction3 = tL_channelAdminLogEvent4.action;
                if (((channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionEditMessage) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoin) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByInvite) || (channelAdminLogEventAction3 instanceof TLRPC.TL_channelAdminLogEventActionParticipantJoinByRequest)) && (message = ug7Var.k) != null && message.from_id != null && (X1 = ci1Var.getMessagesController().X1(Long.valueOf(ci1Var.c0.k.from_id.user_id))) != null && !muc.D(X1)) {
                    ci1Var.getMessagesController().K0(chat, X1, new ew0(ci1Var, arrayList, arrayList3, arrayList2, kh1Var, (byte) 2));
                    return true;
                }
            }
            kh1Var.run();
            return true;
        }
        num = 5;
        num2 = 10;
        c = 65535;
        ci1Var.c0 = messageObject;
        if (ci1Var.getParentActivity() != null) {
        }
    }

    public final TextureView V0(boolean z) {
        if (this.parentLayout == null) {
            return null;
        }
        if (this.h0 == null) {
            ld ldVar = new ld((byte) 7, (Context) getParentActivity(), (Object) this);
            this.h0 = ldVar;
            ldVar.setOutlineProvider(new tj((byte) 2));
            this.h0.setClipToOutline(true);
            this.h0.setWillNotDraw(false);
            this.h0.setVisibility(4);
            iy iyVar = new iy(getParentActivity());
            this.i0 = iyVar;
            iyVar.setBackgroundColor(0);
            if (z) {
                this.h0.addView(this.i0, zdf.c(-1.0f, -1));
            }
            TextureView textureView = new TextureView(getParentActivity());
            this.j0 = textureView;
            textureView.setOpaque(false);
            this.i0.addView(this.j0, zdf.c(-1.0f, -1));
        }
        if (this.h0.getParent() == null) {
            ai1 ai1Var = this.b0;
            ld ldVar2 = this.h0;
            int i = cm.u;
            ai1Var.addView(ldVar2, 1, new FrameLayout.LayoutParams(i, i));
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
            ug7 ug7Var = (ug7) arrayList4.get(i);
            long j = (ug7Var == null || (tL_channelAdminLogEvent2 = ug7Var.L1) == null || !(tL_channelAdminLogEvent2.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent2.user_id;
            if (ug7Var.m1 <= 0) {
                int i2 = U0;
                U0 = i2 + 1;
                ug7Var.m1 = i2;
            }
            int i3 = i + 1;
            ug7 ug7Var2 = i3 < arrayList4.size() ? (ug7) arrayList4.get(i3) : null;
            long j2 = (ug7Var2 == null || (tL_channelAdminLogEvent = ug7Var2.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) ? 0L : tL_channelAdminLogEvent.user_id;
            if (j != 0) {
                arrayList3.add(ug7Var);
            } else {
                arrayList2.add(ug7Var);
            }
            if (j == j2 || arrayList3.isEmpty()) {
                arrayList = arrayList3;
            } else {
                TLRPC.ReplyMarkup replyMarkup = ug7Var.k.reply_markup;
                boolean z = (replyMarkup instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup).rows.isEmpty();
                int size = arrayList2.size();
                ArrayList arrayList6 = new ArrayList();
                for (int size2 = arrayList3.size() - 1; size2 >= 0 && ((ug7) arrayList3.get(size2)).U == ed2.b; size2--) {
                    arrayList6.add((ug7) arrayList3.remove(size2));
                }
                if (arrayList3.isEmpty()) {
                    arrayList = arrayList3;
                } else {
                    ug7 ug7Var3 = (ug7) y40.g(1, arrayList3);
                    boolean z2 = TextUtils.isEmpty(this.A0) && arrayList3.size() > 3;
                    Long valueOf = Long.valueOf(ug7Var3.T);
                    HashSet hashSet = this.u0;
                    if (hashSet.contains(valueOf) || !z2) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            l1(0, (ug7) arrayList3.get(i4));
                        }
                        arrayList2.addAll(arrayList3);
                    } else {
                        l1(arrayList3.size() - 1, ug7Var3);
                        arrayList2.add(ug7Var3);
                    }
                    TLRPC.ReplyMarkup replyMarkup2 = ug7Var3.k.reply_markup;
                    if (z != ((replyMarkup2 instanceof TLRPC.TL_replyInlineMarkup) && !((TLRPC.TL_replyInlineMarkup) replyMarkup2).rows.isEmpty())) {
                        ug7Var3.M1 = true;
                        this.I.g((z ? arrayList3.size() - 1 : 0) + size);
                        this.I.g(size + (z ? arrayList3.size() - 1 : 0) + 1);
                    }
                    long j3 = ug7Var.T;
                    ug7 Q0 = Q0(j3, ug7Var.L1.user_id, arrayList3, hashSet.contains(Long.valueOf(j3)), z2);
                    arrayList = arrayList3;
                    arrayList2.add(Q0);
                }
                if (!arrayList6.isEmpty()) {
                    ug7 ug7Var4 = (ug7) y40.g(1, arrayList6);
                    arrayList2.addAll(arrayList6);
                    arrayList2.add(Q0(ug7Var4.T, ug7Var4.L1.user_id, arrayList6, true, false));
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
            this.V.addListener(new fa1((Object) this, (byte) 4));
            this.V.setStartDelay(500L);
            this.V.start();
        }
    }

    public final void Z0(int i) {
        jw3 jw3Var;
        if (Build.VERSION.SDK_INT < 31 || (jw3Var = this.d) == null) {
            return;
        }
        if (dfe.a(i, 4)) {
            l95 e = this.glassEngine.e();
            e.b(this.w.getY(), this.b0.getWidth(), this.w.getY() + this.w.getHeight());
            jw3Var.h(e);
        }
        ai1 ai1Var = this.b0;
        Objects.requireNonNull(ai1Var);
        jw3Var.e(new uc0(ai1Var, (byte) 3), this.b0.getWidth(), this.b0.getHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x036a, code lost:
    
        if (r0.exists() == false) goto L127;
     */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [org.telegram.tgnet.TLRPC$ChannelParticipant, ug7] */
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
        TLRPC.Chat M0;
        File file;
        TLRPC.User X1;
        if (this.c0 == null || i >= arrayList.size()) {
            return;
        }
        int intValue = num.intValue();
        ph1 ph1Var = this.K0;
        if (ph1Var != null) {
            ph1Var.dismiss();
        }
        ug7 ug7Var = this.c0;
        if (ug7Var != null) {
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
                    String str = ug7Var.k.attachPath;
                    if (str != null && str.length() > 0 && !fr1.t(str)) {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        kj4 fileLoader = getFileLoader();
                        TLRPC.Message message = this.c0.k;
                        fileLoader.getClass();
                        str = kj4.O(message, false, true).toString();
                    }
                    int i2 = this.c0.D;
                    if (i2 == 3 || i2 == 1) {
                        if ((Build.VERSION.SDK_INT <= 28 || g31.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                            this.c0 = null;
                            this.d0 = null;
                            return;
                        }
                        MediaController.b0(str, getParentActivity(), this.c0.D != 3 ? 0 : 1, null, null, null);
                        r8 = 0;
                    }
                } else if (intValue == 5) {
                    String str2 = ug7Var.k.attachPath;
                    if (str2 != null && str2.length() != 0) {
                        file = new File(this.c0.k.attachPath);
                    }
                    file = null;
                    if (file == null) {
                        kj4 fileLoader2 = getFileLoader();
                        TLRPC.Message message2 = this.c0.k;
                        fileLoader2.getClass();
                        File O = kj4.O(message2, false, true);
                        if (O.exists()) {
                            file = O;
                        }
                    }
                    if (file != null) {
                        if (file.getName().toLowerCase().endsWith("attheme")) {
                            zs zsVar = this.y;
                            if (zsVar != null) {
                                if (zsVar.M0() < this.y.A() - 1) {
                                    int K0 = this.y.K0();
                                    this.l0 = K0;
                                    lm9 lm9Var = (lm9) this.w.N(K0);
                                    if (lm9Var != null) {
                                        this.m0 = lm9Var.a.getTop();
                                    } else {
                                        this.l0 = -1;
                                    }
                                } else {
                                    this.l0 = -1;
                                }
                            }
                            i6c r = j6c.r(file, this.c0.J0(), null, true);
                            if (r != null) {
                                presentFragment(new f9c(r));
                            } else {
                                this.l0 = -1;
                                if (getParentActivity() == null) {
                                    this.c0 = null;
                                    this.d0 = null;
                                    return;
                                }
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                                String M02 = on6.M0(R.string.AppName, null);
                                ee eeVar = alertDialog$Builder.a;
                                eeVar.V = M02;
                                eeVar.X = on6.M0(2131748885, null);
                                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                showDialog(eeVar);
                            }
                        } else if (on6.D0().e(file, this.currentAccount)) {
                            presentFragment(new LanguageSelectActivity());
                        } else {
                            if (getParentActivity() == null) {
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                            String M03 = on6.M0(R.string.AppName, null);
                            ee eeVar2 = alertDialog$Builder2.a;
                            eeVar2.V = M03;
                            eeVar2.X = on6.M0(2131748886, null);
                            alertDialog$Builder2.j(on6.M0(2131747437, null), null);
                            showDialog(eeVar2);
                        }
                    }
                } else if (intValue == 6) {
                    String str3 = ug7Var.k.attachPath;
                    if (str3 != null && str3.length() > 0 && !fr1.t(str3)) {
                        str3 = null;
                    }
                    if (str3 == null || str3.length() == 0) {
                        kj4 fileLoader3 = getFileLoader();
                        TLRPC.Message message3 = this.c0.k;
                        fileLoader3.getClass();
                        str3 = kj4.O(message3, false, true).toString();
                    }
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType(this.c0.F0().mime_type);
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
                        getParentActivity().startActivityForResult(Intent.createChooser(intent, on6.M0(2131745057, null)), 500);
                    } catch (Exception unused2) {
                    }
                } else if (intValue != 7) {
                    byte b = 2;
                    switch (intValue) {
                        case 9:
                            showDialog(new lmb(getParentActivity(), this, ug7.k1(this.c0.k), null, null, null));
                            break;
                        case 10:
                            if ((Build.VERSION.SDK_INT > 28 && !g31.b) || getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                                String C = kj4.C(this.c0.F0());
                                if (TextUtils.isEmpty(C)) {
                                    C = this.c0.T0();
                                }
                                String str4 = C;
                                String str5 = this.c0.k.attachPath;
                                if (str5 != null && str5.length() > 0 && !fr1.t(str5)) {
                                    str5 = null;
                                }
                                if (str5 == null || str5.length() == 0) {
                                    kj4 fileLoader4 = getFileLoader();
                                    TLRPC.Message message4 = this.c0.k;
                                    fileLoader4.getClass();
                                    str5 = kj4.O(message4, false, true).toString();
                                }
                                MediaController.b0(str5, getParentActivity(), this.c0.N3() ? 3 : 2, str4, this.c0.F0() != null ? this.c0.F0().mime_type : "", null);
                                break;
                            } else {
                                getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                                this.c0 = null;
                                this.d0 = null;
                                return;
                            }
                            break;
                        case 11:
                            ep7.s1(this.currentAccount).F4(this.c0, ug7Var.F0());
                            break;
                        default:
                            switch (intValue) {
                                case 15:
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", this.c0.k.media.user_id);
                                    bundle.putString("phone", this.c0.k.media.phone_number);
                                    bundle.putBoolean("addContact", true);
                                    presentFragment(new yx2(bundle));
                                    break;
                                case 16:
                                    cm.g(ug7Var.k.media.phone_number);
                                    d51.b0(this).i(on6.M0(2131746901, null)).j();
                                    break;
                                case 17:
                                    try {
                                        Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + this.c0.k.media.phone_number));
                                        intent2.addFlags(TLObject.FLAG_28);
                                        getParentActivity().startActivityForResult(intent2, 500);
                                        break;
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                        break;
                                    }
                                default:
                                    TLRPC.Chat chat = this.f;
                                    switch (intValue) {
                                        case 33:
                                            if (this.d0 != null) {
                                                TLRPC.User X12 = getMessagesController().X1(Long.valueOf(gl3.n(this.d0.peer)));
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
                                                getMessagesController().b5(chat.id, X12, null, this.d0.banned_rights, true, getFragmentForAlert(1), new m21(this, X12, (byte) 20));
                                                break;
                                            }
                                            break;
                                        case 34:
                                            TLRPC.TL_channels_reportAntiSpamFalsePositive tL_channels_reportAntiSpamFalsePositive = new TLRPC.TL_channels_reportAntiSpamFalsePositive();
                                            tL_channels_reportAntiSpamFalsePositive.channel = getMessagesController().h1(chat.id);
                                            tL_channels_reportAntiSpamFalsePositive.msg_id = this.c0.M1();
                                            getConnectionsManager().sendRequest(tL_channels_reportAntiSpamFalsePositive, new hh1(this, b));
                                            break;
                                        case 35:
                                            getMessagesController().c0(chat.id, getMessagesController().m1(this.c0.k.from_id), false, new lh1(this, b));
                                            if ((this.c0.k.from_id instanceof TLRPC.TL_peerUser) && d51.a(this) && (X1 = getMessagesController().X1(Long.valueOf(this.c0.k.from_id.user_id))) != null) {
                                                d51.D(this, X1, chat.title).j();
                                                break;
                                            }
                                            break;
                                    }
                            }
                    }
                } else {
                    String str6 = ug7Var.k.attachPath;
                    if (str6 != null && str6.length() > 0 && !fr1.t(str6)) {
                        str6 = null;
                    }
                    if (str6 == null || str6.length() == 0) {
                        kj4 fileLoader5 = getFileLoader();
                        TLRPC.Message message5 = this.c0.k;
                        fileLoader5.getClass();
                        str6 = kj4.O(message5, false, true).toString();
                    }
                    if ((Build.VERSION.SDK_INT <= 28 || g31.b) && getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        this.c0 = null;
                        this.d0 = null;
                        return;
                    }
                    MediaController.b0(str6, getParentActivity(), 0, null, null, null);
                }
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                long a1 = ug7Var.a1();
                if (0 != a1) {
                    if (a1 > 0) {
                        TLRPC.User X13 = ep7.s1(this.currentAccount).X1(Long.valueOf(a1));
                        if (X13 != null) {
                            spannableStringBuilder.append((CharSequence) gz2.m(0, X13.first_name, X13.last_name)).append((CharSequence) ":\n");
                        }
                    } else if (a1 < 0 && (M0 = ep7.s1(this.currentAccount).M0(Long.valueOf(-a1))) != null) {
                        spannableStringBuilder.append((CharSequence) M0.title).append((CharSequence) ":\n");
                    }
                }
                if (TextUtils.isEmpty(ug7Var.v)) {
                    spannableStringBuilder.append((CharSequence) ug7Var.k.message);
                } else {
                    spannableStringBuilder.append(ug7Var.v);
                }
                cm.g(spannableStringBuilder);
                d51.b0(this).i(on6.M0(2131748271, null)).j();
            }
            this.c0 = r8;
            this.d0 = r8;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.qj));
        hashSet.add(Integer.valueOf(j6c.pj));
        hashSet.add(Integer.valueOf(j6c.oj));
        hashSet.add(Integer.valueOf(j6c.qf));
        hashSet.add(Integer.valueOf(j6c.pf));
        hashSet.add(Integer.valueOf(j6c.Ac));
        hashSet.add(Integer.valueOf(j6c.bf));
        hashSet.add(Integer.valueOf(j6c.Cc));
        hashSet.add(Integer.valueOf(j6c.Bc));
        hashSet.add(Integer.valueOf(j6c.df));
        hashSet.add(Integer.valueOf(j6c.cf));
        hashSet.add(Integer.valueOf(j6c.gd));
        hashSet.add(Integer.valueOf(j6c.Ue));
        hashSet.add(Integer.valueOf(j6c.fd));
        hashSet.add(Integer.valueOf(j6c.Te));
        hashSet.add(Integer.valueOf(j6c.Bb));
        hashSet.add(Integer.valueOf(j6c.zc));
        hashSet.add(Integer.valueOf(j6c.Ab));
        hashSet.add(Integer.valueOf(j6c.yc));
        hashSet.add(Integer.valueOf(j6c.Lb));
        hashSet.add(Integer.valueOf(j6c.Fd));
        hashSet.add(Integer.valueOf(j6c.ve));
        hashSet.add(Integer.valueOf(j6c.wc));
        hashSet.add(Integer.valueOf(j6c.ue));
        hashSet.add(Integer.valueOf(j6c.vc));
        hashSet.add(Integer.valueOf(j6c.te));
        hashSet.add(Integer.valueOf(j6c.uc));
        hashSet.add(Integer.valueOf(j6c.se));
        hashSet.add(Integer.valueOf(j6c.tc));
        hashSet.add(Integer.valueOf(j6c.re));
        hashSet.add(Integer.valueOf(j6c.sc));
        hashSet.add(Integer.valueOf(j6c.qe));
        hashSet.add(Integer.valueOf(j6c.rc));
        hashSet.add(Integer.valueOf(j6c.pe));
        hashSet.add(Integer.valueOf(j6c.qc));
        hashSet.add(Integer.valueOf(j6c.oe));
        hashSet.add(Integer.valueOf(j6c.pc));
        hashSet.add(Integer.valueOf(j6c.ne));
        hashSet.add(Integer.valueOf(j6c.oc));
        hashSet.add(Integer.valueOf(j6c.me));
        hashSet.add(Integer.valueOf(j6c.nc));
        hashSet.add(Integer.valueOf(j6c.le));
        hashSet.add(Integer.valueOf(j6c.mc));
        hashSet.add(Integer.valueOf(j6c.ke));
        hashSet.add(Integer.valueOf(j6c.lc));
        hashSet.add(Integer.valueOf(j6c.je));
        hashSet.add(Integer.valueOf(j6c.kc));
        hashSet.add(Integer.valueOf(j6c.ge));
        hashSet.add(Integer.valueOf(j6c.ie));
        hashSet.add(Integer.valueOf(j6c.he));
        hashSet.add(Integer.valueOf(j6c.fe));
        hashSet.add(Integer.valueOf(j6c.gc));
        hashSet.add(Integer.valueOf(j6c.ee));
        hashSet.add(Integer.valueOf(j6c.fc));
        hashSet.add(Integer.valueOf(j6c.de));
        hashSet.add(Integer.valueOf(j6c.ec));
        hashSet.add(Integer.valueOf(j6c.ce));
        hashSet.add(Integer.valueOf(j6c.Wb));
        hashSet.add(Integer.valueOf(j6c.ae));
        hashSet.add(Integer.valueOf(j6c.Yb));
        hashSet.add(Integer.valueOf(j6c.Zd));
        hashSet.add(Integer.valueOf(j6c.dc));
        hashSet.add(Integer.valueOf(j6c.Yd));
        hashSet.add(Integer.valueOf(j6c.Vd));
        hashSet.add(Integer.valueOf(j6c.cc));
        hashSet.add(Integer.valueOf(j6c.Ud));
        hashSet.add(Integer.valueOf(j6c.bc));
        hashSet.add(Integer.valueOf(j6c.Td));
        hashSet.add(Integer.valueOf(j6c.Sd));
        hashSet.add(Integer.valueOf(j6c.Sb));
        hashSet.add(Integer.valueOf(j6c.Od));
        hashSet.add(Integer.valueOf(j6c.Rb));
        hashSet.add(Integer.valueOf(j6c.Nd));
        hashSet.add(Integer.valueOf(j6c.Md));
        hashSet.add(Integer.valueOf(j6c.Qb));
        hashSet.add(Integer.valueOf(j6c.Ld));
        hashSet.add(Integer.valueOf(j6c.Pb));
        hashSet.add(Integer.valueOf(j6c.Kd));
        hashSet.add(Integer.valueOf(j6c.Ob));
        hashSet.add(Integer.valueOf(j6c.Jd));
        hashSet.add(Integer.valueOf(j6c.Id));
        hashSet.add(Integer.valueOf(j6c.Gd));
        hashSet.add(Integer.valueOf(j6c.Cd));
        hashSet.add(Integer.valueOf(j6c.Kb));
        hashSet.add(Integer.valueOf(j6c.Bd));
        hashSet.add(Integer.valueOf(j6c.Jb));
        hashSet.add(Integer.valueOf(j6c.zd));
        hashSet.add(Integer.valueOf(j6c.yd));
        hashSet.add(Integer.valueOf(j6c.xd));
        hashSet.add(Integer.valueOf(j6c.wd));
        hashSet.add(Integer.valueOf(j6c.Ib));
        hashSet.add(Integer.valueOf(j6c.vd));
        hashSet.add(Integer.valueOf(j6c.ud));
        hashSet.add(Integer.valueOf(j6c.td));
        hashSet.add(Integer.valueOf(j6c.rd));
        hashSet.add(Integer.valueOf(j6c.qd));
        hashSet.add(Integer.valueOf(j6c.ka));
        hashSet.add(Integer.valueOf(j6c.l7));
        hashSet.add(Integer.valueOf(j6c.tb));
        hashSet.add(Integer.valueOf(j6c.pd));
        hashSet.add(Integer.valueOf(j6c.od));
        hashSet.add(Integer.valueOf(j6c.Hb));
        hashSet.add(Integer.valueOf(j6c.Gb));
        hashSet.add(Integer.valueOf(j6c.nd));
        hashSet.add(Integer.valueOf(j6c.md));
        hashSet.add(Integer.valueOf(j6c.ld));
        hashSet.add(Integer.valueOf(j6c.Fb));
        hashSet.add(Integer.valueOf(j6c.Eb));
        hashSet.add(Integer.valueOf(j6c.kd));
        hashSet.add(Integer.valueOf(j6c.jd));
        hashSet.add(Integer.valueOf(j6c.id));
        hashSet.add(Integer.valueOf(j6c.Db));
        hashSet.add(Integer.valueOf(j6c.Cb));
        hashSet.add(Integer.valueOf(j6c.dd));
        hashSet.add(Integer.valueOf(j6c.xb));
        hashSet.add(Integer.valueOf(j6c.wb));
        hashSet.add(Integer.valueOf(j6c.vb));
        hashSet.add(Integer.valueOf(j6c.ub));
        hashSet.add(Integer.valueOf(j6c.Sc));
        hashSet.add(Integer.valueOf(j6c.Rc));
        hashSet.add(Integer.valueOf(j6c.Qc));
        hashSet.add(Integer.valueOf(j6c.Pc));
        hashSet.add(Integer.valueOf(j6c.Xc));
        hashSet.add(Integer.valueOf(j6c.Wc));
        hashSet.add(Integer.valueOf(j6c.Vc));
        hashSet.add(Integer.valueOf(j6c.Uc));
        hashSet.add(Integer.valueOf(j6c.mb));
        hashSet.add(Integer.valueOf(j6c.qb));
        hashSet.add(Integer.valueOf(j6c.pb));
        hashSet.add(Integer.valueOf(j6c.ob));
        hashSet.add(Integer.valueOf(j6c.lb));
        hashSet.add(Integer.valueOf(j6c.nb));
        hashSet.add(Integer.valueOf(j6c.na));
        hashSet.add(Integer.valueOf(j6c.Oc));
        hashSet.add(Integer.valueOf(j6c.la));
        hashSet.add(Integer.valueOf(j6c.i8));
        hashSet.add(Integer.valueOf(j6c.h8));
        hashSet.add(Integer.valueOf(j6c.g8));
        hashSet.add(Integer.valueOf(j6c.f8));
        hashSet.add(Integer.valueOf(j6c.e8));
        hashSet.add(Integer.valueOf(j6c.d8));
        hashSet.add(Integer.valueOf(j6c.c8));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.v8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    public final void b1(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        int i;
        ArrayList arrayList4 = arrayList;
        if (arrayList4.isEmpty() || getParentActivity() == null) {
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, getResourceProvider(), getParentActivity());
        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(cm.M(200.0f));
        Rect rect = new Rect();
        getParentActivity().getResources().getDrawable(R.drawable.popup_fixed_alert).mutate().getPadding(rect);
        m7c.h(j6c.A8, getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            if (arrayList4.get(i2) == null) {
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(getParentActivity(), getResourceProvider()), zdf.o(-1, 8));
            } else {
                c8 c8Var = new c8(0, getResourceProvider(), getParentActivity(), i2 == 0, i2 == size + (-1));
                c8Var.setMinimumWidth(cm.M(200.0f));
                c8Var.k((CharSequence) arrayList2.get(i2), ((Integer) arrayList3.get(i2)).intValue(), null);
                if (((Integer) arrayList4.get(i2)).intValue() == 35) {
                    c8Var.d(getThemedColor(j6c.k7), getThemedColor(j6c.j7));
                }
                Integer num = (Integer) arrayList4.get(i2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8Var.setOnClickListener(new eg((Object) this, i2, (Object) arrayList4, (Object) num, (byte) 1));
            }
            i2++;
            arrayList4 = arrayList;
        }
        oh1 oh1Var = new oh1(this, this.b0.getContext(), (byte) 0);
        oh1Var.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, zdf.u(-2.0f, -2.0f, 3, 0.0f, 0.0f, 0.0f, 0.0f));
        oh1Var.setPopupWindowLayout(actionBarPopupWindow$ActionBarPopupWindowLayout);
        ph1 ph1Var = new ph1(this, oh1Var);
        this.K0 = ph1Var;
        ph1Var.e = true;
        ph1Var.c = (short) 220;
        ph1Var.setOutsideTouchable(true);
        this.K0.setClippingEnabled(true);
        this.K0.setAnimationStyle(R.style.PopupContextAnimation);
        this.K0.setFocusable(true);
        oh1Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
        this.K0.setInputMethodMode(2);
        this.K0.setSoftInputMode(48);
        this.K0.getContentView().setFocusableInTouchMode(true);
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        int left = (((view.getLeft() + ((int) f)) - oh1Var.getMeasuredWidth()) + rect.left) - cm.M(28.0f);
        if (left < cm.M(6.0f)) {
            left = cm.M(6.0f);
        } else if (left > (this.w.getMeasuredWidth() - cm.M(6.0f)) - oh1Var.getMeasuredWidth()) {
            left = (this.w.getMeasuredWidth() - cm.M(6.0f)) - oh1Var.getMeasuredWidth();
        }
        if (cm.R1()) {
            int[] iArr = new int[2];
            this.fragmentView.getLocationInWindow(iArr);
            left += iArr[0];
        }
        int height = this.b0.getHeight();
        int M = cm.M(48.0f) + oh1Var.getMeasuredHeight();
        int J = this.b0.J();
        if (J > cm.M(20.0f)) {
            height += J;
        }
        if (M < height) {
            i = (int) (this.w.getY() + view.getTop() + f2);
            if ((M - rect.top) - rect.bottom > cm.M(240.0f)) {
                i += cm.M(240.0f) - M;
            }
            if (i < this.w.getY() + cm.M(24.0f)) {
                i = (int) (this.w.getY() + cm.M(24.0f));
            } else {
                int i3 = height - M;
                if (i > i3 - cm.M(8.0f)) {
                    i = i3 - cm.M(8.0f);
                }
            }
        } else {
            i = this.inBubbleMode ? 0 : cm.m;
        }
        oh1Var.setMaxHeight(height - i);
        this.K0.showAtLocation(this.w, 51, left, i);
        this.K0.b();
    }

    public final void c1(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.ChatFull N0;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            getMessagesController().k4(tL_channels_channelParticipants.users, false);
            getMessagesController().d4(tL_channels_channelParticipants.chats, false);
            this.y0 = tL_channels_channelParticipants.participants;
            TLRPC.Chat chat = this.f;
            if (chat != null && (N0 = getMessagesController().N0(chat.id)) != null && N0.antispam) {
                qh1 qh1Var = new qh1();
                qh1Var.user_id = getMessagesController().R3;
                qh1Var.peer = getMessagesController().y1(qh1Var.user_id);
                long j = getMessagesController().R3;
                if (getMessagesController().X1(Long.valueOf(j)) == null) {
                    TLRPC.TL_users_getUsers tL_users_getUsers = new TLRPC.TL_users_getUsers();
                    TLRPC.TL_inputUser tL_inputUser = new TLRPC.TL_inputUser();
                    tL_inputUser.user_id = j;
                    tL_users_getUsers.id.add(tL_inputUser);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_getUsers, new hh1(this, (byte) 1));
                }
                this.y0.add(0, qh1Var);
            }
            Dialog dialog = this.visibleDialog;
            if (dialog instanceof mb) {
                ((mb) dialog).U0(this.y0);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList = this.h;
        final byte b = 0;
        if (arrayList.isEmpty()) {
            for (int i = 0; i < 8; i++) {
                arrayList.add(new bf2(context, this.currentAccount));
            }
        }
        this.Y = false;
        final byte b2 = 1;
        this.hasOwnBackground = true;
        j6c.G(context, false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setCastShadows(false);
        this.actionBar.setBackground(null);
        this.actionBar.setOccupyStatusBar(!cm.R1());
        this.actionBar.setBackButtonDrawable(new af0(false));
        this.actionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 21));
        db2 db2Var = new db2(context, null, false, null);
        this.M = db2Var;
        mu1 mu1Var = db2Var.h;
        if (mu1Var != null) {
            mu1Var.setTextSizePx(cm.M(17.5f));
        }
        mu1 mu1Var2 = db2Var.r;
        if (mu1Var2 != null) {
            mu1Var2.setTextSizePx(cm.M(13.5f));
        }
        db2Var.p0 = true;
        this.M.setOccupyStatusBar(!cm.R1());
        this.actionBar.addView(this.M, 0, zdf.d(-2, -1.0f, 51, 54.0f, 0.0f, 52.0f, 0.0f));
        t7 a = this.actionBar.w().a(0, R.drawable.outline_header_search);
        a.N();
        a.L = new i30(this, b2);
        this.R = a;
        a.setSearchFieldHint(on6.M0(2131745440, null));
        this.R.setSearchPaddingStart(7);
        this.M.setEnabled(false);
        db2 db2Var2 = this.M;
        TLRPC.Chat chat = this.f;
        db2Var2.setTitle(chat.title);
        this.M.setSubtitle(on6.M0(2131751033, null));
        this.M.setChatAvatar(chat);
        th1 th1Var = new th1(this, context);
        this.fragmentView = th1Var;
        this.b0 = th1Var;
        th1Var.setOccupyStatusBar(!cm.R1());
        this.b0.O(j6c.p0());
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        qn0 o = pfe.o(this.resourceProvider);
        jn0 jn0Var = this.c;
        aVar.S(jn0Var, o, false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setVisibility(4);
        this.b0.addView(this.L, zdf.e(-1, -2, 17));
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
        this.N.addView(this.O, zdf.t(54, 54, 17, 16, 20, 16, -4));
        this.P = new ac(context, (byte) 14);
        this.N.setBackground(j6c.e0(cm.M(12.0f), this.P, this.b0, null));
        this.P.setTextSize(1, 14.0f);
        this.P.setGravity(17);
        ac acVar = this.P;
        int i2 = j6c.Tc;
        m7c.X(acVar, i2, null);
        this.P.setPadding(cm.M(8.0f), cm.M(5.0f), cm.M(8.0f), cm.M(5.0f));
        this.N.addView(this.P, zdf.t(-2, -2, 17, 0, 0, 0, 0));
        this.L.addView(this.N, zdf.d(-2, -2.0f, 17, 20.0f, 0.0f, 20.0f, 0.0f));
        ev evVar = new ev((byte) 5, context, (Object) this);
        this.w = evVar;
        evVar.setOnItemClickListener(new uu6(this));
        this.w.setTag(1);
        this.w.setVerticalScrollBarEnabled(true);
        ev evVar2 = this.w;
        zh1 zh1Var = new zh1(this, context);
        this.I = zh1Var;
        evVar2.setAdapter(zh1Var);
        this.w.setClipToPadding(false);
        ev evVar3 = this.w;
        int i3 = cm.m;
        int i4 = this.e;
        evVar3.setPadding(0, cm.M(4.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + i3 + i4, 0, cm.M(60.0f) + i4 + cm.n);
        ev evVar4 = this.w;
        uh1 uh1Var = new uh1(this, this.w, this.resourceProvider);
        this.H0 = uh1Var;
        evVar4.setItemAnimator(uh1Var);
        this.H0.Q = true;
        this.w.setLayoutAnimation(null);
        zs zsVar = new zs(this);
        this.y = zsVar;
        zsVar.i1(1);
        this.y.k1(true);
        this.w.setLayoutManager(this.y);
        f87 f87Var = new f87(this.w, this.y);
        this.H = f87Var;
        f87Var.h = new ih1(this);
        f87Var.i = this.P0;
        this.b0.addView(this.w, zdf.c(-1.0f, -1));
        this.w.setOnScrollListener(new x(this));
        this.glassEngine.b(this.w);
        int i5 = this.l0;
        if (i5 != -1) {
            this.y.g1(i5, this.m0);
            this.l0 = -1;
        }
        s12 s12Var = new s12(context);
        this.a0 = s12Var;
        s12Var.setup(this.b);
        this.a0.setFadeZoneTop(cm.M(2.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + cm.m);
        this.a0.setFadeHeightTop(cm.M(60.0f));
        this.a0.setFadeZoneBottom(cm.M(7.0f) + cm.M(44.0f) + cm.M(9.0f) + cm.n);
        this.a0.setFadeHeightBottom(cm.M(60.0f));
        this.b0.addView(this.a0, zdf.c(-1.0f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.n = frameLayout2;
        frameLayout2.setVisibility(4);
        this.b0.addView(this.n, zdf.e(-1, -1, 51));
        View view = new View(context);
        this.r = view;
        view.setBackground(j6c.e0(cm.M(18.0f), this.r, this.b0, null));
        this.n.addView(this.r, zdf.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(cm.M(28.0f));
        this.s.setProgressColor(j6c.v0(null, i2, false));
        this.n.addView(this.s, zdf.e(32, 32, 17));
        hn1 hn1Var = new hn1(context);
        this.Q = hn1Var;
        hn1Var.setAlpha(0.0f);
        final byte b3 = 2;
        this.Q.setImportantForAccessibility(2);
        this.b0.addView(this.Q, zdf.d(-2, -2.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        this.b0.addView(this.actionBar);
        f6c f6cVar = this.resourceProvider;
        gx1 gx1Var = new gx1(context, f6cVar, pfe.b(f6cVar), jn0Var);
        this.K = gx1Var;
        gx1Var.setTotalVisibilityFactor(1.0f);
        this.K.setTranslationY(-cm.n);
        this.K.c(4, true, false);
        gx1 gx1Var2 = this.K;
        hn0 c = gx1Var2.n.c(gx1Var2, null, false);
        c.q(gx1Var2.r);
        wz8.s(c, cm.M(22.0f), 6.0f);
        gx1Var2.w = c;
        this.b0.addView(this.K, zdf.d(-1, 56.0f, 80, 54.0f, 0.0f, 0.0f, 3.0f));
        TextView textView = new TextView(context);
        this.J = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: mh1
            public final /* synthetic */ ci1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b;
                ci1 ci1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ci1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ci1Var, ci1Var.z0, ci1Var.B0, ci1Var.f.megagroup);
                            mbVar.U0(ci1Var.y0);
                            mbVar.a2 = new ih1(ci1Var);
                            ci1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ci1Var.getParentActivity());
                        boolean z = ci1Var.f.megagroup;
                        ee eeVar = alertDialog$Builder.a;
                        if (z) {
                            eeVar.X = cm.V2(on6.M0(2131750936, null));
                        } else {
                            eeVar.X = cm.V2(on6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        eeVar.V = on6.M0(2131750934, null);
                        ci1Var.showDialog(eeVar);
                        break;
                    default:
                        if (ci1Var.getParentActivity() != null) {
                            cm.w1(ci1Var.R.getSearchField());
                            ci1Var.showDialog((jz0) ek.o(ci1Var.getParentActivity(), new gh1(ci1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        this.J.setTextSize(1, 15.0f);
        this.J.setTypeface(cm.o());
        m7c.X(this.J, j6c.mf, null);
        this.J.setText(on6.M0(2131745587, null));
        this.J.setPadding(cm.M(24.0f), 0, cm.M(24.0f), 0);
        this.K.getContainer().addView(this.J, zdf.e(-2, -2, 17));
        this.K.f.add(this.J);
        this.K.d(false);
        this.K.b[4] = new View.OnClickListener(this) { // from class: mh1
            public final /* synthetic */ ci1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b2;
                ci1 ci1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ci1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ci1Var, ci1Var.z0, ci1Var.B0, ci1Var.f.megagroup);
                            mbVar.U0(ci1Var.y0);
                            mbVar.a2 = new ih1(ci1Var);
                            ci1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ci1Var.getParentActivity());
                        boolean z = ci1Var.f.megagroup;
                        ee eeVar = alertDialog$Builder.a;
                        if (z) {
                            eeVar.X = cm.V2(on6.M0(2131750936, null));
                        } else {
                            eeVar.X = cm.V2(on6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        eeVar.V = on6.M0(2131750934, null);
                        ci1Var.showDialog(eeVar);
                        break;
                    default:
                        if (ci1Var.getParentActivity() != null) {
                            cm.w1(ci1Var.R.getSearchField());
                            ci1Var.showDialog((jz0) ek.o(ci1Var.getParentActivity(), new gh1(ci1Var, (byte) 0), null).b);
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
        this.e0.setPadding(0, cm.M(3.0f), 0, 0);
        this.b0.addView(this.e0, zdf.e(-1, 51, 80));
        ImageView imageView2 = new ImageView(context);
        this.f0 = imageView2;
        imageView2.setScaleType(scaleType);
        this.f0.setImageResource(R.drawable.msg_calendar);
        m7c.s(this.f0, j6c.jf, null, PorterDuff.Mode.MULTIPLY);
        this.e0.addView(this.f0, zdf.e(48, 48, 53));
        this.f0.setOnClickListener(new View.OnClickListener(this) { // from class: mh1
            public final /* synthetic */ ci1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b4 = b3;
                ci1 ci1Var = this.b;
                switch (b4) {
                    case 0:
                        if (ci1Var.getParentActivity() != null) {
                            mb mbVar = new mb(ci1Var, ci1Var.z0, ci1Var.B0, ci1Var.f.megagroup);
                            mbVar.U0(ci1Var.y0);
                            mbVar.a2 = new ih1(ci1Var);
                            ci1Var.showDialog(mbVar);
                            break;
                        }
                        break;
                    case 1:
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ci1Var.getParentActivity());
                        boolean z = ci1Var.f.megagroup;
                        ee eeVar = alertDialog$Builder.a;
                        if (z) {
                            eeVar.X = cm.V2(on6.M0(2131750936, null));
                        } else {
                            eeVar.X = cm.V2(on6.M0(2131750935, null));
                        }
                        alertDialog$Builder.j(on6.M0(2131747437, null), null);
                        eeVar.V = on6.M0(2131750934, null);
                        ci1Var.showDialog(eeVar);
                        break;
                    default:
                        if (ci1Var.getParentActivity() != null) {
                            cm.w1(ci1Var.R.getSearchField());
                            ci1Var.showDialog((jz0) ek.o(ci1Var.getParentActivity(), new gh1(ci1Var, (byte) 0), null).b);
                            break;
                        }
                        break;
                }
            }
        });
        t3b t3bVar = new t3b(context);
        this.g0 = t3bVar;
        m7c.W(t3bVar, j6c.kf, null);
        this.g0.setTextSize(15);
        this.g0.setTypeface(cm.o());
        this.e0.addView(this.g0, zdf.d(-1, -2.0f, 19, 108.0f, 0.0f, 0.0f, 0.0f));
        this.I.D(true);
        if (this.w0 && this.s0.isEmpty()) {
            cm.W3(this.n, true, 0.3f, true, true);
            this.w.setEmptyView(null);
        } else {
            cm.W3(this.n, false, 0.3f, true, true);
            this.w.setEmptyView(this.L);
        }
        ev evVar5 = this.w;
        evVar5.a2 = true;
        evVar5.b2 = true;
        UndoView undoView = new UndoView(context);
        this.x = undoView;
        undoView.setAdditionalTranslationY(cm.M(51.0f));
        this.b0.addView(this.x, zdf.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        o1();
        return this.fragmentView;
    }

    public final void d1(TLRPC.TL_channels_adminLogResults tL_channels_adminLogResults) {
        byte b;
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        ug7 ug7Var;
        int i = 0;
        this.H0.N = false;
        i1(false);
        ep7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        ep7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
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
            cu6 cu6Var = this.p0;
            if (cu6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent.id);
                ug7 ug7Var2 = new ug7(this.currentAccount, tL_channelAdminLogEvent, arrayList, this.r0, this.f, this.X, false);
                if (ug7Var2.U != ed2.y) {
                    cu6Var.k(tL_channelAdminLogEvent.id, ug7Var2);
                }
                z = true;
            }
            i2++;
        }
        arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            ug7 ug7Var3 = (ug7) arrayList.get(size);
            if (ug7Var3 != null && ug7Var3.U != ed2.a && ug7Var3.M1() >= 0) {
                this.q0.k(ug7Var3.M1(), ug7Var3);
            }
            if (ug7Var3 != null && (message = ug7Var3.k) != null && (messageReplyHeader = message.reply_to) != null) {
                if (messageReplyHeader.reply_to_peer_id == null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            ug7Var = null;
                            break;
                        }
                        if (size != i3) {
                            ug7Var = (ug7) arrayList.get(i3);
                            if (ug7Var.U != ed2.b && ug7Var.M1() == messageReplyHeader.reply_to_msg_id) {
                                break;
                            }
                        }
                        i3++;
                    }
                    if (ug7Var != null) {
                        ug7Var3.C = ug7Var;
                    }
                }
                arrayList2.add(ug7Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            l47.d0(this.currentAccount).Z0(arrayList2, -this.f.id, 0, 0L, new lh1(this, b), getClassGuid(), null);
        }
        W0();
        this.w0 = false;
        if (!z) {
            this.v0 = true;
        }
        cm.W3(this.n, false, 0.3f, true, true);
        this.w.setEmptyView(this.L);
        zh1 zh1Var = this.I;
        if (zh1Var != null) {
            zh1Var.f();
        }
        t7 t7Var = this.R;
        if (t7Var != null) {
            if (this.t0.isEmpty() && TextUtils.isEmpty(this.A0)) {
                i = 8;
            }
            t7Var.setVisibility(i);
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bf2 bf2Var;
        ug7 messageObject;
        bf2 bf2Var2;
        ug7 messageObject2;
        bf2 bf2Var3;
        ug7 messageObject3;
        boolean z;
        if (i == v18.n4) {
            ev evVar = this.w;
            if (evVar != null) {
                evVar.m1();
                return;
            }
            return;
        }
        if (i != v18.j2) {
            if (i == v18.h2 || i == v18.i2) {
                ev evVar2 = this.w;
                if (evVar2 != null) {
                    int childCount = evVar2.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        View childAt = this.w.getChildAt(i3);
                        if ((childAt instanceof bf2) && (messageObject = (bf2Var = (bf2) childAt).getMessageObject()) != null) {
                            if (ug7.W4(messageObject.k) || messageObject.N3()) {
                                bf2Var.Y3(false, true, false);
                            } else if (messageObject.l4() && !MediaController.x().H(messageObject)) {
                                bf2Var.n0(null, true);
                            }
                        }
                    }
                    return;
                }
                return;
            }
            if (i != v18.g2) {
                if (i != v18.E4 || this.fragmentView == null) {
                    return;
                }
                this.b0.O(j6c.p0());
                this.r.invalidate();
                ac acVar = this.P;
                if (acVar != null) {
                    acVar.invalidate();
                }
                this.w.m1();
                return;
            }
            Integer num = (Integer) objArr[0];
            ev evVar3 = this.w;
            if (evVar3 != null) {
                int childCount2 = evVar3.getChildCount();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = this.w.getChildAt(i4);
                    if ((childAt2 instanceof bf2) && (messageObject2 = (bf2Var2 = (bf2) childAt2).getMessageObject()) != null && messageObject2.f1() == num.intValue()) {
                        ug7 ug7Var = MediaController.x().y0;
                        if (ug7Var != null) {
                            messageObject2.b0 = ug7Var.b0;
                            messageObject2.i0 = ug7Var.i0;
                            messageObject2.j0 = ug7Var.j0;
                            bf2Var2.d4();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (((ug7) objArr[0]).l4()) {
            MediaController.x().o0(V0(true), this.i0, this.h0, true);
            int childCount3 = this.w.getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount3) {
                    z = false;
                    break;
                }
                View childAt3 = this.w.getChildAt(i5);
                if (childAt3 instanceof bf2) {
                    bf2 bf2Var4 = (bf2) childAt3;
                    ug7 messageObject4 = bf2Var4.getMessageObject();
                    if (this.h0 != null && messageObject4.l4() && MediaController.x().H(messageObject4)) {
                        ImageReceiver photoImage = bf2Var4.getPhotoImage();
                        this.h0.setTranslationX(photoImage.O0);
                        this.h0.setTranslationY(bf2Var4.getTop() + this.fragmentView.getPaddingTop() + photoImage.P0);
                        this.fragmentView.invalidate();
                        this.h0.invalidate();
                        z = true;
                        break;
                    }
                }
                i5++;
            }
            if (this.h0 != null) {
                ug7 ug7Var2 = MediaController.x().y0;
                if (z) {
                    MediaController.x().i0(true);
                } else {
                    this.h0.setTranslationY((-cm.u) - 100);
                    this.fragmentView.invalidate();
                    if (ug7Var2 != null && ug7Var2.l4() && (this.Z || MediaController.x().L0 != null)) {
                        MediaController.x().i0(false);
                    }
                }
            }
        }
        ev evVar4 = this.w;
        if (evVar4 != null) {
            int childCount4 = evVar4.getChildCount();
            for (int i6 = 0; i6 < childCount4; i6++) {
                View childAt4 = this.w.getChildAt(i6);
                if ((childAt4 instanceof bf2) && (messageObject3 = (bf2Var3 = (bf2) childAt4).getMessageObject()) != null) {
                    if (ug7.W4(messageObject3.k) || messageObject3.N3()) {
                        bf2Var3.Y3(false, true, false);
                    } else if (messageObject3.l4()) {
                        bf2Var3.n0(null, false);
                        if (!MediaController.x().H(messageObject3) && messageObject3.b0 != 0.0f) {
                            messageObject3.M5();
                            bf2Var3.invalidate();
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
        ep7.s1(this.currentAccount).k4(tL_channels_adminLogResults.users, false);
        ep7.s1(this.currentAccount).d4(tL_channels_adminLogResults.chats, false);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        boolean z = false;
        for (int i = 0; i < tL_channels_adminLogResults.events.size(); i++) {
            TLRPC.TL_channelAdminLogEvent tL_channelAdminLogEvent2 = tL_channels_adminLogResults.events.get(i);
            long j = tL_channelAdminLogEvent2.id;
            cu6 cu6Var = this.p0;
            if (cu6Var.h(j) < 0) {
                TLRPC.ChannelAdminLogEventAction channelAdminLogEventAction = tL_channelAdminLogEvent2.action;
                if (channelAdminLogEventAction instanceof TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) {
                    TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin tL_channelAdminLogEventActionParticipantToggleAdmin = (TLRPC.TL_channelAdminLogEventActionParticipantToggleAdmin) channelAdminLogEventAction;
                    if ((tL_channelAdminLogEventActionParticipantToggleAdmin.prev_participant instanceof TLRPC.TL_channelParticipantCreator) && !(tL_channelAdminLogEventActionParticipantToggleAdmin.new_participant instanceof TLRPC.TL_channelParticipantCreator)) {
                    }
                }
                this.S = Math.min(this.S, tL_channelAdminLogEvent2.id);
                ug7 ug7Var = new ug7(this.currentAccount, tL_channelAdminLogEvent2, arrayList, hashMap, this.f, this.X, false);
                if (ug7Var.U != ed2.y && (((tL_channelAdminLogEvent = ug7Var.L1) == null || !(tL_channelAdminLogEvent.action instanceof TLRPC.TL_channelAdminLogEventActionDeleteMessage)) && !cu6Var.d(tL_channelAdminLogEvent2.id))) {
                    this.s0.add(0, ug7Var);
                    cu6Var.k(tL_channelAdminLogEvent2.id, ug7Var);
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
        zh1 zh1Var;
        if (this.w0) {
            return;
        }
        ArrayList arrayList = this.s0;
        if (z) {
            this.S = Long.MAX_VALUE;
            FrameLayout frameLayout = this.n;
            if (frameLayout != null) {
                cm.W3(frameLayout, true, 0.3f, true, true);
                this.L.setVisibility(4);
                this.w.setEmptyView(null);
            }
            this.p0.b();
            arrayList.clear();
            this.r0.clear();
            W0();
        }
        this.w0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = ep7.i1(this.f);
        tL_channels_getAdminLog.q = this.A0;
        tL_channels_getAdminLog.limit = 50;
        if (z || arrayList.isEmpty()) {
            tL_channels_getAdminLog.max_id = 0L;
        } else {
            tL_channels_getAdminLog.max_id = this.S;
        }
        tL_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.z0;
        if (tL_channelAdminLogEventsFilter != null) {
            tL_channels_getAdminLog.flags |= 1;
            tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        if (this.B0 != null) {
            tL_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                tL_channels_getAdminLog.admins.add(ep7.s1(this.currentAccount).q1((TLRPC.User) this.B0.n(i)));
            }
        }
        o1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new hh1(this, (byte) 3));
        if (!z || (zh1Var = this.I) == null) {
            return;
        }
        zh1Var.f();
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
        arrayList.add(new o7c(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.ye));
        arrayList.add(new o7c(this.actionBar, TLObject.FLAG_31, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A8));
        arrayList.add(new o7c(this.actionBar, TLObject.FLAG_30, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.y8));
        arrayList.add(new o7c(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.z8));
        arrayList.add(new o7c(this.M.getTitleTextView(), 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.u8));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Mb));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Hd));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Nb));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Pd));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Tb));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Qd));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Ub));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.hc));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.jc));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.ic));
        arrayList.add(new o7c(this.w, 0, new Class[]{bf2.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.af));
        arrayList.add(new o7c(this.w, 131072, new Class[]{mi2.class}, new String[]{"backgroundLayout"}, (Drawable[]) null, (n7c) null, j6c.rf));
        View view = this.r;
        int i = j6c.Wc;
        arrayList.add(new o7c(view, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.P, TLObject.FLAG_29, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        return arrayList;
    }

    public final void h1() {
        if (this.x0) {
            return;
        }
        this.x0 = true;
        TLRPC.TL_channels_getAdminLog tL_channels_getAdminLog = new TLRPC.TL_channels_getAdminLog();
        tL_channels_getAdminLog.channel = ep7.i1(this.f);
        tL_channels_getAdminLog.q = this.A0;
        tL_channels_getAdminLog.limit = 10;
        tL_channels_getAdminLog.max_id = 0L;
        tL_channels_getAdminLog.min_id = 0L;
        TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = this.z0;
        if (tL_channelAdminLogEventsFilter != null) {
            tL_channels_getAdminLog.flags |= 1;
            tL_channels_getAdminLog.events_filter = tL_channelAdminLogEventsFilter;
        }
        byte b = 0;
        if (this.B0 != null) {
            tL_channels_getAdminLog.flags |= 2;
            for (int i = 0; i < this.B0.m(); i++) {
                tL_channels_getAdminLog.admins.add(ep7.s1(this.currentAccount).q1((TLRPC.User) this.B0.n(i)));
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getAdminLog, new hh1(this, b));
    }

    public final void i1(boolean z) {
        ev evVar = this.w;
        if (evVar == null || this.y == null || evVar.getChildCount() <= 0) {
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
            this.Q0 = view instanceof bf2 ? ((bf2) view).getMessageObject().T : view instanceof hn1 ? ((hn1) view).getMessageObject().T : 0L;
            this.R0 = i2;
            this.S0 = (this.w.getMeasuredHeight() - view.getBottom()) - this.w.getPaddingBottom();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final int j1(ug7 ug7Var) {
        bf2 bf2Var = this.N0;
        if (bf2Var != null) {
            bf2Var.Yd = 0;
            bf2Var.Zd = null;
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
    public final void k1(ug7 ug7Var) {
        int i;
        int i2;
        int indexOf;
        int p0;
        ug7 messageObject;
        ArrayList arrayList = this.t0;
        if (arrayList.size() > 0) {
            int M0 = this.y.M0();
            for (int K0 = this.y.K0(); K0 <= M0; K0++) {
                zh1 zh1Var = this.I;
                int i3 = zh1Var.f;
                if (K0 >= i3 && K0 < zh1Var.h) {
                    ug7 ug7Var2 = (ug7) arrayList.get(K0 - i3);
                    if (ug7Var2.U != ed2.b && ug7Var2.M1() != 0 && !ug7Var2.v4()) {
                        i2 = K0 - this.I.f;
                        i = (ug7Var2.M1() < ug7Var.M1() ? 1 : 0) ^ 1;
                        this.H.b = i;
                        indexOf = arrayList.indexOf(ug7Var);
                        if (indexOf == -1) {
                            if (i2 > 0) {
                                i = i2 > indexOf ? 0 : 1;
                                this.H.b = i;
                            }
                            lh1 lh1Var = this.M0;
                            if (lh1Var != null) {
                                cm.r(lh1Var);
                                this.M0 = null;
                            }
                            this.L0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            this.L0 = ug7Var.M1();
                            int indexOf2 = arrayList.indexOf(ug7Var) + this.I.f;
                            q1();
                            int childCount = this.w.getChildCount();
                            int i4 = 0;
                            boolean z = false;
                            while (true) {
                                if (i4 >= childCount) {
                                    break;
                                }
                                View childAt = this.w.getChildAt(i4);
                                if (childAt instanceof bf2) {
                                    ug7 messageObject2 = ((bf2) childAt).getMessageObject();
                                    if (messageObject2 != null && messageObject2.M1() == ug7Var.M1()) {
                                        childAt.sendAccessibilityEvent(8);
                                        j1(messageObject2);
                                        z = true;
                                    }
                                    if (z) {
                                        i4++;
                                    } else {
                                        int top = childAt.getTop() - Math.max(-cm.M(2.0f), (this.w.getMeasuredHeight() - childAt.getHeight()) / 2);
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
                                    if ((childAt instanceof hn1) && (messageObject = ((hn1) childAt).getMessageObject()) != null && messageObject.M1() == ug7Var.M1()) {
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
                                bf2 bf2Var = this.N0;
                                if (bf2Var == null) {
                                    bf2Var = new bf2(getParentActivity(), this.currentAccount);
                                    this.N0 = bf2Var;
                                }
                                TLRPC.Chat chat = this.f;
                                bf2Var.l6 = chat != null;
                                bf2Var.q6 = dg2.T(chat) && chat.megagroup;
                                p0 = this.N0.p0(ug7Var, null, false);
                            }
                            int max = Math.max(-cm.M(2.0f), (this.w.getMeasuredHeight() - p0) / 2);
                            j1(ug7Var);
                            bi1 bi1Var = this.P0;
                            bi1Var.a = ug7Var;
                            bi1Var.e = max;
                            f87 f87Var = this.H;
                            f87Var.b = i;
                            bi1Var.b = indexOf2;
                            bi1Var.d = max;
                            bi1Var.c = false;
                            f87Var.d(indexOf2, max, false, false);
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
        indexOf = arrayList.indexOf(ug7Var);
        if (indexOf == -1) {
        }
    }

    public final void m1(TLRPC.TL_messages_exportedChatInvite tL_messages_exportedChatInvite, HashMap hashMap) {
        ep7 messagesController = getMessagesController();
        TLRPC.Chat chat = this.f;
        TLRPC.ChatFull N0 = messagesController.N0(chat.id);
        r46 r46Var = new r46(this.b0.getContext(), (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvite.invite, N0, hashMap, this, N0.id, false, dg2.T(chat));
        r46Var.c2 = new sh1(this);
        r46Var.show();
    }

    public final void o1() {
        if (this.P == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.A0)) {
            this.O.setVisibility(8);
            this.P.setPadding(cm.M(8.0f), cm.M(3.0f), cm.M(8.0f), cm.M(3.0f));
            this.P.setText(cm.V2(on6.M0(2131747811, null)));
            return;
        }
        if (this.B0 != null || this.z0 != null) {
            this.O.setVisibility(8);
            this.P.setPadding(cm.M(8.0f), cm.M(3.0f), cm.M(8.0f), cm.M(3.0f));
            this.P.setText(cm.V2(on6.M0(2131747810, null)));
            return;
        }
        this.O.setVisibility(0);
        this.P.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        boolean z = this.f.megagroup;
        ac acVar = this.P;
        if (z) {
            SpannableStringBuilder V2 = cm.V2(on6.M0(2131750971, null));
            n1(V2);
            acVar.setText(V2);
        } else {
            SpannableStringBuilder V22 = cm.V2(on6.M0(2131750970, null));
            n1(V22);
            acVar.setText(V22);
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
        v18.e().b(this, v18.n4);
        v18.f(this.currentAccount).b(this, v18.j2);
        v18.f(this.currentAccount).b(this, v18.i2);
        v18.f(this.currentAccount).b(this, v18.h2);
        v18.f(this.currentAccount).b(this, v18.g2);
        v18.e().b(this, v18.E4);
        f1(true);
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        tL_channels_getParticipants.channel = ep7.i1(this.f);
        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = v18.d3;
        byte b = 4;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_getParticipants, new hh1(this, b)), this.classGuid);
        setBulletinDelegate(new f00(b));
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.e().n(this, v18.n4);
        v18.f(this.currentAccount).n(this, v18.j2);
        v18.f(this.currentAccount).n(this, v18.i2);
        v18.f(this.currentAccount).n(this, v18.h2);
        v18.f(this.currentAccount).n(this, v18.g2);
        v18.e().n(this, v18.E4);
        this.C0.e();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ai1 ai1Var = this.b0;
        if (ai1Var != null) {
            bhd bhdVar = ai1Var.w;
            if (bhdVar != null) {
                bhdVar.b(false);
            }
            ai1Var.J = true;
        }
        UndoView undoView = this.x;
        if (undoView != null) {
            undoView.d(0, true);
        }
        this.n0 = true;
        this.o0 = true;
        pp4 pp4Var = pp4.f;
        if (pp4Var == null || !pp4Var.a) {
            return;
        }
        pp4 p = pp4.p();
        if (p.a) {
            nd0 nd0Var = (nd0) p.d;
            int i = xd0.J;
            nd0Var.b(false);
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
        ai1 ai1Var = this.b0;
        if (ai1Var != null) {
            bhd bhdVar = ai1Var.w;
            if (bhdVar != null) {
                bhdVar.b(true);
            }
            ai1Var.J = false;
        }
        this.n0 = false;
        T0(false);
        if (this.o0) {
            this.o0 = false;
            zh1 zh1Var = this.I;
            if (zh1Var != null) {
                zh1Var.f();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            RadialProgressView radialProgressView = this.s;
            if (radialProgressView != null) {
                radialProgressView.setProgressColor(j6c.v0(null, j6c.Tc, false));
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
        ev evVar = this.w;
        if (evVar == null) {
            return;
        }
        int childCount = evVar.getChildCount();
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
            if (childAt instanceof jf2) {
                jf2 jf2Var = (jf2) childAt;
                float y = (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY();
                int backgroundSizeY = this.b0.getBackgroundSizeY();
                jf2Var.f = y;
                jf2Var.h = backgroundSizeY;
            } else if (childAt instanceof bf2) {
                bf2 bf2Var = (bf2) childAt;
                int top = bf2Var.getTop();
                bf2Var.getBottom();
                int i4 = top >= 0 ? 0 : -top;
                int measuredHeight2 = bf2Var.getMeasuredHeight();
                if (measuredHeight2 > measuredHeight) {
                    measuredHeight2 = i4 + measuredHeight;
                }
                bf2Var.K3(i4, measuredHeight2 - i4, (this.b0.getHeightWithKeyboard() - cm.M(48.0f)) - this.w.getTop(), 0.0f, (childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getMeasuredWidth(), this.b0.getBackgroundSizeY(), 0, 0, 0);
                ug7 messageObject = bf2Var.getMessageObject();
                if (this.h0 != null && messageObject.l4() && MediaController.x().H(messageObject)) {
                    ImageReceiver photoImage = bf2Var.getPhotoImage();
                    this.h0.setTranslationX(photoImage.O0);
                    this.h0.setTranslationY(this.fragmentView.getPaddingTop() + top + photoImage.P0);
                    this.fragmentView.invalidate();
                    this.h0.invalidate();
                    z2 = true;
                }
            } else if (childAt instanceof hn1) {
                hn1 hn1Var = (hn1) childAt;
                hn1Var.g0((childAt.getY() + this.actionBar.getMeasuredHeight()) - this.b0.getBackgroundTranslationY(), this.b0.getBackgroundSizeY());
                if (hn1Var.V()) {
                    hn1Var.invalidate();
                }
            }
            if (childAt.getBottom() > this.w.getPaddingTop()) {
                int bottom = childAt.getBottom();
                if (bottom < i) {
                    if ((childAt instanceof bf2) || (childAt instanceof hn1)) {
                        view = childAt;
                    }
                    i = bottom;
                    view3 = childAt;
                }
                uh1 uh1Var = this.H0;
                if ((uh1Var == null || (!uh1Var.Z(childAt) && !this.H0.Y(childAt))) && (childAt instanceof hn1) && ((hn1) childAt).getMessageObject().l0) {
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
        ld ldVar = this.h0;
        if (ldVar != null) {
            if (z2) {
                MediaController.x().i0(true);
            } else {
                ldVar.setTranslationY((-cm.u) - 100);
                this.fragmentView.invalidate();
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null && ug7Var.l4() && this.Z) {
                    MediaController.x().i0(false);
                }
            }
        }
        if (view != null) {
            this.Q.c0((view instanceof bf2 ? ((bf2) view).getMessageObject() : ((hn1) view).getMessageObject()).k.date, false, true);
        }
        this.T = false;
        if (!(view3 instanceof bf2) && !(view3 instanceof hn1)) {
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
        ev evVar = this.w;
        if (evVar != null) {
            int childCount = evVar.getChildCount();
            byte b = 0;
            for (int i = 0; i < childCount; i++) {
                View childAt = this.w.getChildAt(i);
                if (childAt instanceof bf2) {
                    bf2 bf2Var = (bf2) childAt;
                    ug7 messageObject = bf2Var.getMessageObject();
                    if (messageObject != null) {
                        if (!this.actionBar.B()) {
                            bf2Var.setDrawSelectionBackground(false);
                            bf2Var.q3(false, true);
                            bf2Var.s3(false, false, true);
                        }
                        bf2Var.setHighlighted(this.L0 != Integer.MAX_VALUE && messageObject.M1() == this.L0);
                        if (this.L0 != Integer.MAX_VALUE) {
                            lh1 lh1Var = this.M0;
                            if (lh1Var != null) {
                                cm.r(lh1Var);
                            }
                            lh1 lh1Var2 = new lh1(this, b);
                            this.M0 = lh1Var2;
                            cm.g3(lh1Var2, 1000L);
                        }
                        if (TextUtils.isEmpty(this.A0)) {
                            bf2Var.z3(null);
                        } else {
                            bf2Var.z3(this.A0);
                        }
                        bf2Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                    }
                } else if (childAt instanceof hn1) {
                    hn1 hn1Var = (hn1) childAt;
                    hn1Var.setMessageObject(hn1Var.getMessageObject());
                    hn1Var.setSpoilersSuppressed(this.w.getScrollState() != 0);
                }
            }
        }
    }
}
