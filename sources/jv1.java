// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.util.Base64;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewSwitcher;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Objects;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
import org.telegram.tlgen.TLMethod_messages_getEmojiGameInfo;
import org.telegram.tlgen.TLMethod_messages_getRichMessage;
import org.telegram.tlgen.TLMethod_messages_getStickerSet;
import org.telegram.tlgen.TLMethod_messages_toggleTodoCompleted;
import org.telegram.tlgen.TLMethod_payments_getPaymentForm;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class jv1 implements rd2 {
    public final /* synthetic */ zv1 a;

    public jv1(zv1 zv1Var) {
        this.a = zv1Var;
    }

    @Override // rd2
    public final boolean A0(yd2 yd2Var) {
        int i;
        fc7 messageObject;
        TLRPC.Message message;
        if (yd2Var == null) {
            return false;
        }
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() == null) {
            return false;
        }
        i = ((e) zv1Var).currentAccount;
        if (!pk7.u1(i).G4() || (messageObject = yd2Var.getMessageObject()) == null || (message = messageObject.k) == null || message.rich_message == null) {
            return false;
        }
        if (!messageObject.M2 || message.translatedRichMessage == null) {
            return messageObject.u(zv1Var.e);
        }
        return false;
    }

    @Override // rd2
    public final void A1(yd2 yd2Var, int i) {
        int i2;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        TL_stories.StoryItem storyItem;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.User user;
        String f;
        int i4;
        TLRPC.User user2;
        int i5;
        TLRPC.WebPage webPage;
        TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway;
        fc7 messageObject = yd2Var.getMessageObject();
        File file = null;
        byte b = 1;
        if (i == 19) {
            r11 r11Var = this.a.Ec;
            if (r11Var != null) {
                r11Var.a(true);
            }
            this.a.Ec = yd2Var.getMessageObject() != null ? new cv1(this, yd2Var, (byte) 2) : null;
            zv1 zv1Var = this.a;
            final r11 r11Var2 = zv1Var.Ec;
            final Activity parentActivity = zv1Var.getParentActivity();
            final k0c resourceProvider = this.a.getResourceProvider();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            r11Var2.d();
            r11Var2.b = new bo0(atomicBoolean, (byte) 0);
            TLRPC.MessageMedia messageMedia3 = messageObject.k.media;
            if (messageMedia3 instanceof TLRPC.TL_messageMediaGiveawayResults) {
                TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = (TLRPC.TL_messageMediaGiveawayResults) messageMedia3;
                tL_messageMediaGiveaway = new TLRPC.TL_messageMediaGiveaway();
                tL_messageMediaGiveaway.prize_description = tL_messageMediaGiveawayResults.prize_description;
                tL_messageMediaGiveaway.months = tL_messageMediaGiveawayResults.months;
                tL_messageMediaGiveaway.quantity = tL_messageMediaGiveawayResults.winners_count + tL_messageMediaGiveawayResults.unclaimed_count;
                tL_messageMediaGiveaway.only_new_subscribers = tL_messageMediaGiveawayResults.only_new_subscribers;
                tL_messageMediaGiveaway.until_date = tL_messageMediaGiveawayResults.until_date;
                tL_messageMediaGiveaway.stars = tL_messageMediaGiveawayResults.stars;
                tL_messageMediaGiveaway.flags = tL_messageMediaGiveawayResults.flags;
            } else {
                tL_messageMediaGiveaway = (TLRPC.TL_messageMediaGiveaway) messageMedia3;
            }
            final TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway2 = tL_messageMediaGiveaway;
            final String b2 = fo0.b(messageObject);
            TLRPC.Chat M0 = pk7.u1(znc.t0).M0(Long.valueOf(-messageObject.d1()));
            final boolean z = M0 != null && bf2.V(M0);
            final long j = messageObject.k.date * 1000;
            vo0.e(messageObject, new cqc(atomicBoolean, r11Var2, z, b2, j, tL_messageMediaGiveaway2, parentActivity, resourceProvider) { // from class: co0
                public final /* synthetic */ AtomicBoolean a;
                public final /* synthetic */ r11 b;
                public final /* synthetic */ boolean c;
                public final /* synthetic */ String d;
                public final /* synthetic */ TLRPC.TL_messageMediaGiveaway e;
                public final /* synthetic */ Activity f;
                public final /* synthetic */ k0c g;

                {
                    this.e = tL_messageMediaGiveaway2;
                    this.f = parentActivity;
                    this.g = resourceProvider;
                }

                @Override // cqc
                public final void a(Object obj) {
                    TLRPC.payments_GiveawayInfo payments_giveawayinfo = (TLRPC.payments_GiveawayInfo) obj;
                    if (this.a.get()) {
                        return;
                    }
                    this.b.b();
                    boolean z2 = payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfo;
                    boolean z3 = this.c;
                    String str = this.d;
                    TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway3 = this.e;
                    Activity activity = this.f;
                    k0c k0cVar = this.g;
                    if (z2) {
                        fo0.d(z3, str, (TLRPC.TL_payments_giveawayInfo) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, k0cVar);
                    } else if (payments_giveawayinfo instanceof TLRPC.TL_payments_giveawayInfoResults) {
                        fo0.e(z3, str, (TLRPC.TL_payments_giveawayInfoResults) payments_giveawayinfo, tL_messageMediaGiveaway3, activity, k0cVar);
                    }
                }
            }, new un0(atomicBoolean, r11Var2, (byte) 0));
            return;
        }
        if (i == 21) {
            a.t();
            boolean z2 = l21.a;
            a.q();
            s11.u(this.a.getParentActivity(), l21.g);
            return;
        }
        if (i == 84) {
            this.a.Ja(yd2Var);
            return;
        }
        if (i == 80) {
            zv1 zv1Var2 = this.a;
            pn pnVar = it8.H1;
            if (zv1Var2.getParentActivity() != null) {
                zv1Var2.showDialog(new it8(zv1Var2.getContext(), zv1Var2.getCurrentAccount(), messageObject, zv1Var2.getResourceProvider()));
                return;
            }
            return;
        }
        if (i == 0) {
            TLRPC.MessageMedia messageMedia4 = messageObject.k.media;
            if (messageMedia4 == null || (webPage = messageMedia4.webpage) == null || webPage.cached_page == null) {
                return;
            }
            s02 s02Var = this.a.d4;
            if (s02Var != null) {
                String str = webPage.url;
                je4 je4Var = s02Var.n;
                long uptimeMillis = SystemClock.uptimeMillis();
                if (str == null || !str.equals(je4Var.a) || uptimeMillis - je4Var.b >= 1000) {
                    je4Var.a = str;
                    je4Var.b = uptimeMillis;
                    s02Var.a(messageObject, "open_iv", null, null, false);
                }
            }
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.L1.P().k(messageObject) == null) {
                this.a.createArticleViewer(false).L(messageObject, null, null, null);
                return;
            }
            return;
        }
        byte b3 = 5;
        if (i == 5) {
            long j2 = messageObject.k.media.user_id;
            if (j2 != 0) {
                i5 = ((e) this.a).currentAccount;
                user2 = pk7.u1(i5).Z1(Long.valueOf(j2));
            } else {
                user2 = null;
            }
            zv1 zv1Var3 = this.a;
            TLRPC.MessageMedia messageMedia5 = messageObject.k.media;
            String str2 = messageMedia5.phone_number;
            String str3 = messageMedia5.vcard;
            String str4 = messageMedia5.first_name;
            String str5 = messageMedia5.last_name;
            if (user2 != null) {
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user2.id);
                bundle.putBoolean("show_add_to_contacts", true);
                bundle.putString("vcard", str3);
                bundle.putString("vcard_phone", str2);
                bundle.putString("vcard_first_name", str4);
                bundle.putString("vcard_last_name", str5);
                zv1Var3.presentFragment(new ProfileActivity(bundle, null));
                return;
            }
            try {
                if (!TextUtils.isEmpty(str3)) {
                    File j1 = bm.j1();
                    j1.mkdirs();
                    file = new File(j1, "vcard.vcf");
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                    bufferedWriter.write(str3);
                    bufferedWriter.close();
                }
                zv1Var3.showDialog(new zh8(zv1Var3, null, user2, null, file, mh8.i(str2, false), str4, str5, zv1Var3.Ia));
                return;
            } catch (Exception e) {
                zf4.g(e, true);
                return;
            }
        }
        if (i == 30) {
            this.a.presentFragment(new zv1(j47.k(messageObject.k.media.user_id, "user_id")));
            return;
        }
        if (i == 31) {
            long j3 = messageObject.k.media.user_id;
            if (j3 != 0) {
                i4 = ((e) this.a).currentAccount;
                user = pk7.u1(i4).Z1(Long.valueOf(j3));
            } else {
                user = null;
            }
            if (user != null) {
                if (!TextUtils.isEmpty(messageObject.a2)) {
                    f = messageObject.a2.toString();
                } else if (TextUtils.isEmpty(user.phone)) {
                    String str6 = fc7.r1(messageObject.k).phone_number;
                    f = !TextUtils.isEmpty(str6) ? mh8.g().f(str6) : wi6.M0(2131747425, null);
                } else {
                    f = m0c.k(new StringBuilder("+"), user.phone, mh8.g());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putLong("user_id", user.id);
                bundle2.putString("phone", f);
                bundle2.putBoolean("addContact", true);
                this.a.presentFragment(new qw2(bundle2));
                return;
            }
            return;
        }
        if (i == 23 || i == 24) {
            boolean z3 = i == 24;
            TLRPC.Message message2 = messageObject.k;
            TLRPC.WebPage webPage2 = (message2 == null || (messageMedia = message2.media) == null) ? null : messageMedia.webpage;
            if (webPage2 == null || webPage2.url == null) {
                return;
            }
            Matcher matcher = Pattern.compile("^https?\\:\\/\\/t\\.me\\/add(?:emoji|stickers)\\/(.+)$").matcher(webPage2.url);
            r11 r11Var3 = this.a.Ec;
            if (r11Var3 != null) {
                r11Var3.a(true);
            }
            this.a.Ec = yd2Var.getMessageObject() != null ? new cv1(this, yd2Var, (byte) 3) : null;
            if (matcher.matches() && matcher.groupCount() > 1 && matcher.group(1) != null) {
                String group = matcher.group(1);
                i2 = ((e) this.a).currentAccount;
                if (uz6.e0(i2).r0(group) == null) {
                    this.a.Ec.d();
                    TLMethod_messages_getStickerSet tLMethod_messages_getStickerSet = new TLMethod_messages_getStickerSet();
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_inputStickerSetShortName.short_name = group;
                    tLMethod_messages_getStickerSet.stickerset = tL_inputStickerSetShortName;
                    i3 = ((e) this.a).currentAccount;
                    this.a.Ec.b = new be((Object) this, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_messages_getStickerSet, new ca1(b, this, z3)), (byte) 22);
                    return;
                }
            }
            s11.t(this.a.getParentActivity(), Uri.parse(webPage2.url), true, true, false, this.a.Ec, null, false, true, false, false);
            return;
        }
        if (messageObject.A4()) {
            this.a.X9(messageObject, false, false);
            if (messageObject.T0 != null) {
                r11 r11Var4 = this.a.Ec;
                if (r11Var4 != null) {
                    r11Var4.a(true);
                }
                this.a.Ec = yd2Var.getMessageObject() != null ? new cv1(this, yd2Var, (byte) 4) : null;
                Activity parentActivity2 = this.a.getParentActivity();
                Uri parse = Uri.parse(messageObject.T0);
                zv1 zv1Var4 = this.a;
                s11.t(parentActivity2, parse, true, false, false, zv1Var4.Ec, null, false, zv1Var4.getMessagesController().n4.P2.f, false, false);
                return;
            }
            return;
        }
        TLRPC.WebPage a2 = messageObject.a2();
        if (a2 == null && (message = messageObject.k) != null && (messageMedia2 = message.media) != null) {
            a2 = messageMedia2.webpage;
        }
        TLRPC.WebPage webPage3 = a2;
        if (webPage3 != null) {
            if (webPage3.attributes != null) {
                for (int i6 = 0; i6 < webPage3.attributes.size(); i6++) {
                    if ((webPage3.attributes.get(i6) instanceof TLRPC.TL_webPageAttributeStory) && (storyItem = (tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) webPage3.attributes.get(i6)).storyItem) != null) {
                        storyItem.dialogId = qi3.n(tL_webPageAttributeStory.peer);
                        tL_webPageAttributeStory.storyItem.messageId = messageObject.i1();
                        tL_webPageAttributeStory.storyItem.messageType = 1;
                        this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), tL_webPageAttributeStory.storyItem, gib.a(this.a.B0));
                        return;
                    }
                }
            }
            if (this.a.sa(webPage3.url, yd2Var, null, messageObject.i1(), 2)) {
                return;
            }
            r11 r11Var5 = this.a.Ec;
            if (r11Var5 != null) {
                r11Var5.a(true);
            }
            this.a.Ec = yd2Var.getMessageObject() != null ? new cv1(this, yd2Var, b3) : null;
            s11.t(this.a.getParentActivity(), Uri.parse(webPage3.url), true, true, false, this.a.Ec, null, false, true, false, false);
        }
    }

    @Override // rd2
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
        int i;
        int i2;
        gu5 b;
        String str2;
        boolean isEmpty = TextUtils.isEmpty(str);
        zv1 zv1Var = this.a;
        if (!isEmpty) {
            s11.u(zv1Var.getParentActivity(), "https://" + zv1Var.getMessagesController().P2 + "/nft/" + str);
            return;
        }
        i = ((e) zv1Var).currentAccount;
        yv8 yv8Var = new yv8(zv1Var, i, user, null, null, zv1Var.Ia);
        yd2Var.getLocationOnScreen(new int[2]);
        yv8Var.m2 = yd2Var.getNameStatusX();
        yv8Var.n2 = yd2Var.getNameStatusY();
        yv8Var.q2 = yd2Var.getScaleX();
        yv8Var.o2 = yd2Var.getLeft();
        yv8Var.p2 = yd2Var.getTop();
        yv8Var.r2 = yd2Var;
        int f = moc.f(user);
        if (f < 7) {
            yv8Var.l2 = Integer.valueOf(zv1Var.getThemedColor(p0c.l8[f]));
        } else {
            i2 = ((e) zv1Var).currentAccount;
            gk7 gk7Var = pk7.u1(i2).H3;
            fk7 d = gk7Var != null ? gk7Var.d(f) : null;
            yv8Var.l2 = d != null ? Integer.valueOf(d.f()) : null;
        }
        om omVar = yd2Var.Ia;
        if (omVar != null && (omVar.f[0] instanceof qm)) {
            yv8Var.q2 *= 0.95f;
            if (document != null) {
                mf0 mf0Var = new mf0(zv1Var.getParentActivity());
                tsb d2 = os3.d(document.thumbs, p0c.g6, 0.2f, false);
                TLRPC.PhotoSize y = uf4.y(document.thumbs, 90, false, null, false);
                if ("video/webm".equals(document.mime_type)) {
                    b = gu5.b(document);
                    if (d2 != null) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    str2 = "160_160_g";
                } else {
                    if (d2 != null && fc7.Q2(document, false)) {
                        d2.d = 512;
                        d2.e = 512;
                    }
                    b = gu5.b(document);
                    str2 = "160_160";
                }
                gu5 gu5Var = b;
                String str3 = str2;
                mf0Var.setLayerNum(7);
                mf0Var.setRoundRadius(bm.M(4.0f));
                mf0Var.k(gu5Var, str3, gu5.c(y, document), "140_140", d2, document);
                if (fc7.L4(document)) {
                    Integer num = yv8Var.l2;
                    mf0Var.setColorFilter(new PorterDuffColorFilter(num != null ? num.intValue() : zv1Var.getThemedColor(p0c.p6), PorterDuff.Mode.SRC_IN));
                    yv8Var.t2 = fc7.m1(document);
                } else {
                    yv8Var.t2 = fc7.m1(document);
                }
                yv8Var.s2 = mf0Var;
                yv8Var.v2 = true;
            }
        }
        zv1Var.showDialog(yv8Var);
    }

    @Override // rd2
    public final int B0() {
        zv1 zv1Var = this.a;
        yr1 yr1Var = zv1Var.B0;
        if (yr1Var == null) {
            return 0;
        }
        return (yr1Var.getMeasuredHeight() - zv1Var.B0.getPaddingBottom()) - ((int) zv1Var.T9);
    }

    @Override // rd2
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
        e(yd2Var, z, false, z2);
    }

    @Override // rd2
    public final void C(yd2 yd2Var) {
        fc7 messageObject;
        if (yd2Var == null || (messageObject = yd2Var.getMessageObject()) == null || messageObject.k == null) {
            return;
        }
        int i1 = messageObject.i1();
        zv1 zv1Var = this.a;
        if (zv1Var.Ac == i1 && zv1Var.Bc == 7) {
            return;
        }
        TLRPC.InputPeer l1 = zv1Var.getMessagesController().l1(fc7.E0(messageObject.k));
        TLMethod_messages_getRichMessage tLMethod_messages_getRichMessage = new TLMethod_messages_getRichMessage();
        tLMethod_messages_getRichMessage.peer = l1;
        tLMethod_messages_getRichMessage.id = i1;
        r11 r11Var = zv1Var.Ec;
        if (r11Var != null) {
            r11Var.a(true);
            zv1Var.Ec = null;
        }
        int[] iArr = new int[1];
        fr1 fr1Var = new fr1(zv1Var, i1, yd2Var, (byte) 2);
        fr1Var.b = new ek1(zv1Var, iArr, (byte) 12);
        zv1Var.Ec = fr1Var;
        fr1Var.d();
        iArr[0] = zv1Var.getConnectionsManager().sendRequestTyped(tLMethod_messages_getRichMessage, new tc((byte) 0), new tn1(zv1Var, fr1Var, iArr, yd2Var, messageObject, (byte) 2));
    }

    @Override // rd2
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
        try {
            zv1 zv1Var = this.a;
            ly3.E0(zv1Var, fc7Var, zv1Var.kb, str2, str3, str4, str, i, i2, -1, zv1Var.V7());
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override // rd2
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        Uri parse;
        if (str == null || (parse = Uri.parse(str)) == null) {
            return;
        }
        boolean z2 = (z || !s11.j(str, false, false)) ? z : true;
        zv1 zv1Var = this.a;
        s02 s02Var = zv1Var.d4;
        if (s02Var != null) {
            s02Var.b(yd2Var.getMessageObject(), str);
        }
        r11 r11Var = zv1Var.Ec;
        if (r11Var != null) {
            r11Var.a(true);
        }
        zv1Var.Ec = yd2Var.getMessageObject() == null ? null : new fv1(this, yd2Var);
        if (z2 || s11.g(parse, false, null)) {
            s11.t(zv1Var.getParentActivity(), parse, true, true, false, zv1Var.Ec, null, false, true, false, false);
        } else {
            dk.o0(zv1Var, str, true, true, true, !z2, zv1Var.Ec, webPage, zv1Var.Ia);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x04f7, code lost:
    
        if (r10.paid_reactions_available == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x04fd, code lost:
    
        if (r11.isEmpty() != false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0538, code lost:
    
        if (r6.f != null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0540, code lost:
    
        if (bf2.p0(r6.e) == false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0546, code lost:
    
        if (r11.isEmpty() != false) goto L158;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x06d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0828 A[LOOP:2: B:227:0x0826->B:228:0x0828, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x092e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04c7  */
    /* JADX WARN: Type inference failed for: r10v40, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, byte] */
    @Override // rd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        j6c j6cVar;
        TLRPC.TodoItem todoItem2;
        final int i;
        TLRPC.TodoCompletion todoCompletion;
        fc7 fc7Var;
        final boolean z;
        String str;
        zv1 zv1Var;
        j6c j6cVar2;
        int i2;
        fc7 fc7Var2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        ViewGroup viewGroup;
        boolean z6;
        boolean z7;
        boolean z8;
        fc7 fc7Var3;
        ArrayList arrayList;
        zv1 zv1Var2;
        ArrayList arrayList2;
        g16 g16Var;
        lm1 lm1Var;
        boolean z9;
        sm0 sm0Var;
        m6c m6cVar;
        int size;
        int i3;
        ViewGroup viewGroup2;
        m6c m6cVar2;
        boolean z10;
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        String str2;
        final byte b;
        String str3;
        int i4;
        int i5;
        Calendar calendar;
        int i6;
        int i7;
        final zv1 zv1Var3 = this.a;
        if (zv1Var3.getParentActivity() != null && zv1Var3.getParentActivity() != null) {
            in5 in5Var = zv1Var3.N1;
            if (in5Var != null && in5Var.W) {
                in5Var.f(true);
            }
            yt1 yt1Var = zv1Var3.R1;
            if (yt1Var != null && yt1Var.W) {
                yt1Var.f(true);
            }
            fc7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia q1 = fc7.q1(primaryMessageObject);
            if (primaryMessageObject != null && (q1 instanceof TLRPC.TL_messageMediaToDo)) {
                zv1Var3.w5 = primaryMessageObject;
                zv1Var3.x5 = null;
                final m6c m6cVar3 = new m6c(zv1Var3.getParentActivity(), zv1Var3.getResourceProvider());
                final int i8 = todoItem.id;
                m6cVar3.L = yd2Var;
                m6cVar3.P = i8;
                fc7 messageObject = yd2Var.getMessageObject();
                m6cVar3.H = messageObject;
                m6cVar3.I = messageObject != null && messageObject.Y3();
                yd2 yd2Var2 = m6cVar3.L;
                j6c j6cVar3 = m6cVar3.c;
                if (yd2Var2 != null) {
                    m6cVar3.M = zv1Var3.T9 - bm.M(4.0f);
                    m6cVar3.N = yd2Var.h;
                    if (yd2Var.getParent() instanceof View) {
                        View view = (View) yd2Var.getParent();
                        m6cVar3.M = view.getY() + m6cVar3.M;
                        m6cVar3.N = view.getY() + m6cVar3.N;
                    }
                    int width = m6cVar3.L.getWidth();
                    int height = m6cVar3.L.getHeight();
                    m6cVar3.L.getHeight();
                    k6c k6cVar = new k6c(m6cVar3, m6cVar3.getContext(), znc.t0, m6cVar3.L.getResourcesProvider(), i8, width, height);
                    m6cVar3.J = k6cVar;
                    m6cVar3.L.s0(k6cVar);
                    m6cVar3.J.t0(m6cVar3.L);
                    m6cVar3.J.setDelegate(new l6c(m6cVar3));
                    k6c k6cVar2 = m6cVar3.J;
                    fc7 fc7Var4 = m6cVar3.H;
                    ac7 currentMessagesGroup = m6cVar3.L.getCurrentMessagesGroup();
                    yd2 yd2Var3 = m6cVar3.L;
                    k6cVar2.L3(fc7Var4, currentMessagesGroup, yd2Var3.F, yd2Var3.E, yd2Var3.G, false);
                    j6cVar3.addView(m6cVar3.J, new FrameLayout.LayoutParams(m6cVar3.L.getWidth(), height, 51));
                    vs8 vs8Var = new vs8(m6cVar3.getContext(), znc.t0, m6cVar3.L.getResourcesProvider(), width, height, (byte) 1);
                    m6cVar3.K = vs8Var;
                    m6cVar3.L.u0(vs8Var);
                    m6cVar3.L.s0(m6cVar3.K);
                    m6cVar3.K.t0(m6cVar3.L);
                    m6cVar3.K.setDelegate(new gxf((byte) 27));
                    vs8 vs8Var2 = m6cVar3.K;
                    fc7 fc7Var5 = m6cVar3.H;
                    ac7 currentMessagesGroup2 = m6cVar3.L.getCurrentMessagesGroup();
                    yd2 yd2Var4 = m6cVar3.L;
                    vs8Var2.L3(fc7Var5, currentMessagesGroup2, yd2Var4.F, yd2Var4.E, yd2Var4.G, false);
                    j6cVar3.addView(m6cVar3.K, new FrameLayout.LayoutParams(m6cVar3.L.getWidth(), height, 51));
                }
                ks1 ks1Var = m6cVar3.e;
                ks1Var.bringToFront();
                j6c j6cVar4 = m6cVar3.d;
                j6cVar4.bringToFront();
                m6cVar3.h.bringToFront();
                ks1Var.w(false);
                k0c k0cVar = m6cVar3.a;
                g16 I = g16.I(j6cVar3, k0cVar, null);
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) fc7.q1(m6cVar3.H);
                int i9 = 0;
                while (true) {
                    j6cVar = j6cVar3;
                    if (i9 >= tL_messageMediaToDo.todo.list.size()) {
                        todoItem2 = null;
                        i = -1;
                        break;
                    }
                    if (tL_messageMediaToDo.todo.list.get(i9).id == i8) {
                        todoItem2 = tL_messageMediaToDo.todo.list.get(i9);
                        i = i9;
                        break;
                    }
                    i9++;
                    j6cVar3 = j6cVar;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= tL_messageMediaToDo.completions.size()) {
                        todoCompletion = null;
                        break;
                    }
                    if (tL_messageMediaToDo.completions.get(i10).id == i8) {
                        todoCompletion = tL_messageMediaToDo.completions.get(i10);
                        break;
                    }
                    i10++;
                }
                if (!m6cVar3.H.q()) {
                    fc7Var = primaryMessageObject;
                    z = 0;
                    str = null;
                } else if (todoCompletion != null) {
                    long j = todoCompletion.date * 1000;
                    try {
                        calendar = Calendar.getInstance();
                        i6 = calendar.get(6);
                        i7 = calendar.get(1);
                        calendar.setTimeInMillis(j);
                        fc7Var = primaryMessageObject;
                    } catch (Exception e) {
                        e = e;
                        fc7Var = primaryMessageObject;
                    }
                    try {
                        int i11 = calendar.get(6);
                        int i12 = calendar.get(1);
                        str3 = (i11 == i6 && i7 == i12) ? wi6.a0(null, null, 2131743556, wi6.D0().o0().format(new Date(j))) : (i11 + 1 == i6 && i7 == i12) ? wi6.a0(null, null, 2131743555, wi6.D0().o0().format(new Date(j))) : Math.abs(System.currentTimeMillis() - j) < 31536000000L ? wi6.a0(null, null, 2131743557, wi6.D0().p0().format(new Date(j)), wi6.D0().o0().format(new Date(j))) : wi6.a0(null, null, 2131743557, wi6.D0().B0().format(new Date(j)), wi6.D0().o0().format(new Date(j)));
                        i4 = 14;
                        i5 = -1;
                        b = 1;
                    } catch (Exception e2) {
                        e = e2;
                        b = 1;
                        zf4.g(e, true);
                        str3 = "LOC_ERR";
                        i4 = 14;
                        i5 = -1;
                        I.p(i4, i5, str3);
                        I.k();
                        str = null;
                        z = 0;
                        I.b(R.drawable.msg_cancel, wi6.M0(2131743527, null), new Runnable() { // from class: f6c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                int i13 = i8;
                                zv1 zv1Var4 = zv1Var3;
                                m6c m6cVar4 = m6cVar3;
                                switch (b2) {
                                    case 0:
                                        js8 js8Var = new js8(zv1Var4);
                                        js8Var.t0(fc7.q1(m6cVar4.H), false, i13);
                                        js8Var.f0 = new n2a(m6cVar4, zv1Var4, (byte) 16);
                                        zv1Var4.presentFragment(js8Var);
                                        m6cVar4.b(false);
                                        break;
                                    case 1:
                                        if (zv1Var4.U7()) {
                                            Toast.makeText(m6cVar4.getContext(), wi6.M0(2131748162, null), 1).show();
                                        } else {
                                            k6c k6cVar3 = m6cVar4.J;
                                            k6cVar3.e4(k6cVar3.i2(i13), false);
                                        }
                                        m6cVar4.b(true);
                                        break;
                                    default:
                                        if (zv1Var4.U7()) {
                                            Toast.makeText(m6cVar4.getContext(), wi6.M0(2131748162, null), 1).show();
                                        } else {
                                            k6c k6cVar4 = m6cVar4.J;
                                            k6cVar4.e4(k6cVar4.i2(i13), false);
                                        }
                                        m6cVar4.b(true);
                                        break;
                                }
                            }
                        }, false);
                        if (todoItem2 != null) {
                        }
                        if (m6cVar3.H.u(zv1Var3.e)) {
                        }
                        zv1Var = zv1Var3;
                        j6cVar2 = j6cVar;
                        i2 = 51;
                        I.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                        vm0 k = v7e.k(k0cVar);
                        sm0 sm0Var2 = m6cVar3.G;
                        I.T(sm0Var2, k, z);
                        I.b0();
                        ViewGroup viewGroup3 = I.H;
                        m6cVar3.R = viewGroup3;
                        viewGroup3.setPivotX(0.0f);
                        m6cVar3.R.setPivotY(0.0f);
                        j6cVar4.addView(m6cVar3.R, o6f.e(-2, -2, i2));
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        zv1Var.H6(fc7Var, arrayList3, arrayList4, arrayList5);
                        lm1 lm1Var2 = new lm1(zv1Var, (byte) 10);
                        fc7Var2 = m6cVar3.H;
                        ArrayList arrayList6 = zv1Var.getMediaDataController().n;
                        if (zv1Var.z()) {
                        }
                        if (fc7Var2.u3()) {
                        }
                        if (!z2) {
                        }
                        if (zv1Var.e == null) {
                        }
                        z5 = z2;
                        viewGroup = j6cVar4;
                        if (!z5) {
                        }
                        z6 = false;
                        TLRPC.User user3 = zv1Var.f;
                        if (user3 == null) {
                        }
                        k0c resourceProvider = zv1Var.getResourceProvider();
                        if (z5) {
                        }
                        z7 = z6;
                        z8 = true;
                        g16 J = g16.J(j6cVar2, resourceProvider, null, z8);
                        if (z4) {
                        }
                        size = arrayList3.size();
                        while (i3 < size) {
                        }
                        g16Var.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                        g16Var.T(sm0Var, v7e.k(k0cVar), false);
                        g16Var.b0();
                        ViewGroup viewGroup4 = g16Var.H;
                        m6cVar.T = viewGroup4;
                        viewGroup4.setPivotX(0.0f);
                        m6cVar.T.setPivotY(0.0f);
                        viewGroup.addView(m6cVar.T, o6f.e(-2, -2, 51));
                        viewGroup2 = m6cVar.T;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z9) {
                        }
                        m6cVar2.e();
                        m6cVar2.d0 = new su1(this, (byte) 5);
                        m6cVar2.show();
                        return z10;
                    }
                    I.p(i4, i5, str3);
                    I.k();
                    str = null;
                    z = 0;
                    I.b(R.drawable.msg_cancel, wi6.M0(2131743527, null), new Runnable() { // from class: f6c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            int i13 = i8;
                            zv1 zv1Var4 = zv1Var3;
                            m6c m6cVar4 = m6cVar3;
                            switch (b2) {
                                case 0:
                                    js8 js8Var = new js8(zv1Var4);
                                    js8Var.t0(fc7.q1(m6cVar4.H), false, i13);
                                    js8Var.f0 = new n2a(m6cVar4, zv1Var4, (byte) 16);
                                    zv1Var4.presentFragment(js8Var);
                                    m6cVar4.b(false);
                                    break;
                                case 1:
                                    if (zv1Var4.U7()) {
                                        Toast.makeText(m6cVar4.getContext(), wi6.M0(2131748162, null), 1).show();
                                    } else {
                                        k6c k6cVar3 = m6cVar4.J;
                                        k6cVar3.e4(k6cVar3.i2(i13), false);
                                    }
                                    m6cVar4.b(true);
                                    break;
                                default:
                                    if (zv1Var4.U7()) {
                                        Toast.makeText(m6cVar4.getContext(), wi6.M0(2131748162, null), 1).show();
                                    } else {
                                        k6c k6cVar4 = m6cVar4.J;
                                        k6cVar4.e4(k6cVar4.i2(i13), false);
                                    }
                                    m6cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                } else {
                    fc7Var = primaryMessageObject;
                    z = 0;
                    str = null;
                    final byte b2 = 2;
                    I.b(R.drawable.msg_select, wi6.M0(2131743564, null), new Runnable() { // from class: f6c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            int i13 = i8;
                            zv1 zv1Var4 = zv1Var3;
                            m6c m6cVar4 = m6cVar3;
                            switch (b22) {
                                case 0:
                                    js8 js8Var = new js8(zv1Var4);
                                    js8Var.t0(fc7.q1(m6cVar4.H), false, i13);
                                    js8Var.f0 = new n2a(m6cVar4, zv1Var4, (byte) 16);
                                    zv1Var4.presentFragment(js8Var);
                                    m6cVar4.b(false);
                                    break;
                                case 1:
                                    if (zv1Var4.U7()) {
                                        Toast.makeText(m6cVar4.getContext(), wi6.M0(2131748162, null), 1).show();
                                    } else {
                                        k6c k6cVar3 = m6cVar4.J;
                                        k6cVar3.e4(k6cVar3.i2(i13), false);
                                    }
                                    m6cVar4.b(true);
                                    break;
                                default:
                                    if (zv1Var4.U7()) {
                                        Toast.makeText(m6cVar4.getContext(), wi6.M0(2131748162, null), 1).show();
                                    } else {
                                        k6c k6cVar4 = m6cVar4.J;
                                        k6cVar4.e4(k6cVar4.i2(i13), false);
                                    }
                                    m6cVar4.b(true);
                                    break;
                            }
                        }
                    }, false);
                }
                if (todoItem2 != null) {
                    I.b(R.drawable.menu_reply, wi6.M0(2131743548, str), new djb(m6cVar3, zv1Var3, todoItem2, (byte) 14), z);
                    if (fc7.E0(m6cVar3.H.k) < 0) {
                        pk7 u1 = pk7.u1(m6cVar3.H.K1);
                        String q = qi3.q(u1.d2(fc7.E0(m6cVar3.H.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(u1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-fc7.E0(m6cVar3.H.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(m6cVar3.H.i1());
                        sb.append("?task=");
                        sb.append(todoItem2.id);
                        String sb2 = sb.toString();
                        str2 = null;
                        z = 0;
                        I.b(R.drawable.msg_link, wi6.M0(2131751718, null), new ijb((Object) m6cVar3, (Object) sb2, (byte) 21), false);
                    } else {
                        str2 = null;
                        z = 0;
                    }
                    I.b(R.drawable.msg_copy, wi6.M0(2131751723, str2), new ijb((Object) m6cVar3, (Object) todoItem2, (byte) 22), z);
                }
                if (m6cVar3.H.u(zv1Var3.e)) {
                    I.b(R.drawable.msg_edit, wi6.M0(2131743551, null), new Runnable() { // from class: f6c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = z;
                            int i13 = i;
                            zv1 zv1Var4 = zv1Var3;
                            m6c m6cVar4 = m6cVar3;
                            switch (b22) {
                                case 0:
                                    js8 js8Var = new js8(zv1Var4);
                                    js8Var.t0(fc7.q1(m6cVar4.H), false, i13);
                                    js8Var.f0 = new n2a(m6cVar4, zv1Var4, (byte) 16);
                                    zv1Var4.presentFragment(js8Var);
                                    m6cVar4.b(false);
                                    break;
                                case 1:
                                    if (zv1Var4.U7()) {
                                        Toast.makeText(m6cVar4.getContext(), wi6.M0(2131748162, null), 1).show();
                                    } else {
                                        k6c k6cVar3 = m6cVar4.J;
                                        k6cVar3.e4(k6cVar3.i2(i13), false);
                                    }
                                    m6cVar4.b(true);
                                    break;
                                default:
                                    if (zv1Var4.U7()) {
                                        Toast.makeText(m6cVar4.getContext(), wi6.M0(2131748162, null), 1).show();
                                    } else {
                                        k6c k6cVar4 = m6cVar4.J;
                                        k6cVar4.e4(k6cVar4.i2(i13), false);
                                    }
                                    m6cVar4.b(true);
                                    break;
                            }
                        }
                    }, z);
                    if (tL_messageMediaToDo.todo.list.size() > 1) {
                        zv1Var = zv1Var3;
                        j6cVar2 = j6cVar;
                        i2 = 51;
                        I.b(R.drawable.msg_delete, wi6.M0(2131743552, null), new aqa((Object) m6cVar3, (Object) tL_messageMediaToDo, i8, (Object) zv1Var, (byte) 15), z);
                        I.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                        vm0 k2 = v7e.k(k0cVar);
                        sm0 sm0Var22 = m6cVar3.G;
                        I.T(sm0Var22, k2, z);
                        I.b0();
                        ViewGroup viewGroup32 = I.H;
                        m6cVar3.R = viewGroup32;
                        viewGroup32.setPivotX(0.0f);
                        m6cVar3.R.setPivotY(0.0f);
                        j6cVar4.addView(m6cVar3.R, o6f.e(-2, -2, i2));
                        ArrayList arrayList32 = new ArrayList();
                        ArrayList arrayList42 = new ArrayList();
                        ArrayList arrayList52 = new ArrayList();
                        zv1Var.H6(fc7Var, arrayList32, arrayList42, arrayList52);
                        lm1 lm1Var22 = new lm1(zv1Var, (byte) 10);
                        fc7Var2 = m6cVar3.H;
                        ArrayList arrayList62 = zv1Var.getMediaDataController().n;
                        z2 = zv1Var.z() && !zv1Var.U7() && zv1Var.f == null && fc7Var2.B2() && !((bf2.T(zv1Var.e) && !zv1Var.e.megagroup) || bf2.p0(zv1Var.e) || arrayList62.isEmpty() || !fc7Var2.k.reactions.can_see_list || fc7Var2.u4());
                        if (fc7Var2.u3()) {
                            TLRPC.ChatFull N0 = zv1Var.getMessagesController().N0(-fc7Var2.d1());
                            if (N0 != null) {
                                if (zv1Var.z()) {
                                    if (zv1Var.h4 == 5) {
                                        if (zv1Var.U7()) {
                                            if (!fc7Var2.m4()) {
                                                if (N0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z3 = false;
                            }
                            z3 = true;
                        } else {
                            if (!fc7Var2.u4() && zv1Var.h4 != 5 && !zv1Var.z() && !zv1Var.U7() && fc7Var2.m4()) {
                                if ((r10 = zv1Var.u8) != null) {
                                }
                            }
                            z3 = false;
                        }
                        z4 = (!z2 || zv1Var.U7() || zv1Var.e == null || !fc7Var2.Y3() || !fc7Var2.z4() || fc7Var2.i3() || fc7Var2.x4() || fc7Var2.w4() || fc7Var2.k.media_unread || fc7Var2.P4() || ConnectionsManager.getInstance(zv1Var.getCurrentAccount()).getCurrentTime() - fc7Var2.k.date >= zv1Var.getMessagesController().n4.d1.f() || (!bf2.n0(zv1Var.e) && bf2.T(zv1Var.e)) || (chatFull = zv1Var.u8) == null || chatFull.participants_count > zv1Var.getMessagesController().n4.c1.f() || (fc7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || zv1Var.h4 == 3 || !fc7Var2.z() || bf2.p0(zv1Var.e)) ? false : true;
                        if (zv1Var.e == null && !fc7Var2.X3() && bf2.p0(zv1Var.e)) {
                            z5 = z2;
                            if (bf2.A(zv1Var.getCurrentAccount(), zv1Var.e, 24)) {
                                viewGroup = j6cVar4;
                                long j2 = zv1Var.e.linked_monoforum_id;
                                fc7Var2.d1();
                                if (!z5 && zv1Var.e == null && zv1Var.h == null && (user = zv1Var.f) != null && !moc.D(user) && !moc.B(zv1Var.f) && !moc.u(zv1Var.f)) {
                                    user2 = zv1Var.f;
                                    if (!user2.bot && !moc.C(user2.id) && (((userFull = zv1Var.v8) == null || !userFull.read_dates_private) && !zv1Var.U7() && fc7Var2.Y3() && fc7Var2.z4() && !fc7Var2.i3() && !fc7Var2.x4() && !fc7Var2.w4() && !fc7Var2.k.media_unread && !fc7Var2.P4() && zv1Var.getConnectionsManager().getCurrentTime() - fc7Var2.k.date < zv1Var.getMessagesController().n4.e1.f() && !(fc7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                        z6 = true;
                                        TLRPC.User user32 = zv1Var.f;
                                        boolean z11 = ((user32 == null && (moc.B(user32) || moc.u(zv1Var.f))) || zv1Var.U7() || !fc7Var2.h3() || (fc7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                        k0c resourceProvider2 = zv1Var.getResourceProvider();
                                        if (!z5 || z4) {
                                            z7 = z6;
                                            z8 = true;
                                        } else {
                                            z7 = z6;
                                            z8 = false;
                                        }
                                        g16 J2 = g16.J(j6cVar2, resourceProvider2, null, z8);
                                        if (z4) {
                                            fc7Var3 = fc7Var2;
                                            arrayList = arrayList42;
                                            zv1Var2 = zv1Var;
                                            arrayList2 = arrayList52;
                                            g16Var = J2;
                                            lm1Var = lm1Var22;
                                            z9 = z3;
                                            sm0Var = sm0Var22;
                                            m6cVar = m6cVar3;
                                            if (z7) {
                                                g16Var.r(new jd7(m6cVar.getContext(), 0, fc7Var3, new e6c(m6cVar, (byte) 0), m6cVar.a), o6f.o(-1, 36));
                                                g16Var.k();
                                            } else if (z11) {
                                                g16Var.r(new jd7(m6cVar.getContext(), 1, fc7Var3, new e6c(m6cVar, (byte) 2), m6cVar.a), o6f.o(-1, 36));
                                                g16Var.k();
                                            }
                                        } else {
                                            pd7 pd7Var = new pd7(m6cVar3.getContext(), zv1Var.getCurrentAccount(), fc7Var2, zv1Var.e);
                                            FrameLayout frameLayout = new FrameLayout(m6cVar3.getContext());
                                            frameLayout.addView(pd7Var, o6f.c(36.0f, -1));
                                            g16 M = J2.M();
                                            c8 c8Var = new c8(0, m6cVar3.a, m6cVar3.getContext(), true, false);
                                            c8Var.setItemHeight(44);
                                            fc7Var3 = fc7Var2;
                                            c8Var.k(wi6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                                            c8Var.getTextView().setPadding(wi6.a0 ? 0 : bm.M(40.0f), 0, wi6.a0 ? bm.M(40.0f) : 0, 0);
                                            FrameLayout frameLayout2 = new FrameLayout(m6cVar3.getContext());
                                            LinearLayout linearLayout = new LinearLayout(m6cVar3.getContext());
                                            r1c.h(p0c.A8, k0cVar, linearLayout);
                                            linearLayout.setOrientation(1);
                                            arrayList = arrayList42;
                                            zv1Var2 = zv1Var;
                                            bi9 a = pd7Var.a();
                                            frameLayout2.addView(c8Var);
                                            linearLayout.addView(frameLayout2);
                                            z9 = z3;
                                            linearLayout.addView(new l8(m6cVar3.getContext(), k0cVar), o6f.o(-1, 8));
                                            frameLayout2.setOnClickListener(new rs8(J2, (byte) 1));
                                            arrayList2 = arrayList52;
                                            sm0Var = sm0Var22;
                                            i6c i6cVar = new i6c(m6cVar3, pd7Var, zv1Var2, a, linearLayout, J2, M);
                                            g16Var = J2;
                                            m6cVar = m6cVar3;
                                            pd7Var.setOnClickListener(i6cVar);
                                            linearLayout.addView(a, o6f.o(-1, -2));
                                            M.q(linearLayout);
                                            g16Var.q(frameLayout);
                                            g16Var.k();
                                            lm1Var = lm1Var22;
                                        }
                                        size = arrayList32.size();
                                        for (i3 = 0; i3 < size; i3++) {
                                            g16Var.b(((Integer) arrayList32.get(i3)).intValue(), (CharSequence) arrayList.get(i3), new h6c((Object) m6cVar, (Object) lm1Var, ((Integer) arrayList2.get(i3)).intValue(), (byte) 0), false);
                                        }
                                        g16Var.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                                        g16Var.T(sm0Var, v7e.k(k0cVar), false);
                                        g16Var.b0();
                                        ViewGroup viewGroup42 = g16Var.H;
                                        m6cVar.T = viewGroup42;
                                        viewGroup42.setPivotX(0.0f);
                                        m6cVar.T.setPivotY(0.0f);
                                        viewGroup.addView(m6cVar.T, o6f.e(-2, -2, 51));
                                        viewGroup2 = m6cVar.T;
                                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup2).setOnSizeChangedListener(new ztb(m6cVar, (byte) 6));
                                            m6cVar.T.setOnTouchListener(new c7(m6cVar, (byte) 17));
                                        }
                                        if (z9) {
                                            m6cVar2 = m6cVar;
                                            z10 = true;
                                        } else {
                                            zv1 zv1Var4 = zv1Var2;
                                            hf9 hf9Var = new hf9((zv1Var2.getUserConfig().e() > zv1Var2.a() ? 1 : (zv1Var2.getUserConfig().e() == zv1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, zv1Var2.getCurrentAccount(), m6cVar.a, m6cVar.getContext(), zv1Var4);
                                            hf9Var.a = true;
                                            hf9Var.setPadding(bm.M(4.0f) + (wi6.a0 ? 0 : 24), bm.M(4.0f), bm.M(4.0f) + (wi6.a0 ? 24 : 0), bm.M(22.0f));
                                            m6cVar2 = m6cVar;
                                            fc7 fc7Var6 = fc7Var3;
                                            hf9Var.setDelegate(new yja(m6cVar2, zv1Var4, fc7Var6, hf9Var, (byte) 17));
                                            m6cVar2.Q = hf9Var;
                                            viewGroup.addView(hf9Var, o6f.e(-2, (int) ((hf9Var.getTopOffset() / bm.p) + 52.0f + 22.0f), 51));
                                            z10 = true;
                                            hf9Var.m(fc7Var6, zv1Var4.u8, true);
                                            m6cVar2.Q.setTransitionProgress(1.0f);
                                        }
                                        m6cVar2.e();
                                        m6cVar2.d0 = new su1(this, (byte) 5);
                                        m6cVar2.show();
                                        return z10;
                                    }
                                }
                                z6 = false;
                                TLRPC.User user322 = zv1Var.f;
                                if (user322 == null) {
                                }
                                k0c resourceProvider22 = zv1Var.getResourceProvider();
                                if (z5) {
                                }
                                z7 = z6;
                                z8 = true;
                                g16 J22 = g16.J(j6cVar2, resourceProvider22, null, z8);
                                if (z4) {
                                }
                                size = arrayList32.size();
                                while (i3 < size) {
                                }
                                g16Var.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                                g16Var.T(sm0Var, v7e.k(k0cVar), false);
                                g16Var.b0();
                                ViewGroup viewGroup422 = g16Var.H;
                                m6cVar.T = viewGroup422;
                                viewGroup422.setPivotX(0.0f);
                                m6cVar.T.setPivotY(0.0f);
                                viewGroup.addView(m6cVar.T, o6f.e(-2, -2, 51));
                                viewGroup2 = m6cVar.T;
                                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z9) {
                                }
                                m6cVar2.e();
                                m6cVar2.d0 = new su1(this, (byte) 5);
                                m6cVar2.show();
                                return z10;
                            }
                        } else {
                            z5 = z2;
                        }
                        viewGroup = j6cVar4;
                        if (!z5) {
                            user2 = zv1Var.f;
                            if (!user2.bot) {
                                z6 = true;
                                TLRPC.User user3222 = zv1Var.f;
                                if (user3222 == null) {
                                }
                                k0c resourceProvider222 = zv1Var.getResourceProvider();
                                if (z5) {
                                }
                                z7 = z6;
                                z8 = true;
                                g16 J222 = g16.J(j6cVar2, resourceProvider222, null, z8);
                                if (z4) {
                                }
                                size = arrayList32.size();
                                while (i3 < size) {
                                }
                                g16Var.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                                g16Var.T(sm0Var, v7e.k(k0cVar), false);
                                g16Var.b0();
                                ViewGroup viewGroup4222 = g16Var.H;
                                m6cVar.T = viewGroup4222;
                                viewGroup4222.setPivotX(0.0f);
                                m6cVar.T.setPivotY(0.0f);
                                viewGroup.addView(m6cVar.T, o6f.e(-2, -2, 51));
                                viewGroup2 = m6cVar.T;
                                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                }
                                if (z9) {
                                }
                                m6cVar2.e();
                                m6cVar2.d0 = new su1(this, (byte) 5);
                                m6cVar2.show();
                                return z10;
                            }
                        }
                        z6 = false;
                        TLRPC.User user32222 = zv1Var.f;
                        if (user32222 == null) {
                        }
                        k0c resourceProvider2222 = zv1Var.getResourceProvider();
                        if (z5) {
                        }
                        z7 = z6;
                        z8 = true;
                        g16 J2222 = g16.J(j6cVar2, resourceProvider2222, null, z8);
                        if (z4) {
                        }
                        size = arrayList32.size();
                        while (i3 < size) {
                        }
                        g16Var.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                        g16Var.T(sm0Var, v7e.k(k0cVar), false);
                        g16Var.b0();
                        ViewGroup viewGroup42222 = g16Var.H;
                        m6cVar.T = viewGroup42222;
                        viewGroup42222.setPivotX(0.0f);
                        m6cVar.T.setPivotY(0.0f);
                        viewGroup.addView(m6cVar.T, o6f.e(-2, -2, 51));
                        viewGroup2 = m6cVar.T;
                        if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z9) {
                        }
                        m6cVar2.e();
                        m6cVar2.d0 = new su1(this, (byte) 5);
                        m6cVar2.show();
                        return z10;
                    }
                }
                zv1Var = zv1Var3;
                j6cVar2 = j6cVar;
                i2 = 51;
                I.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                vm0 k22 = v7e.k(k0cVar);
                sm0 sm0Var222 = m6cVar3.G;
                I.T(sm0Var222, k22, z);
                I.b0();
                ViewGroup viewGroup322 = I.H;
                m6cVar3.R = viewGroup322;
                viewGroup322.setPivotX(0.0f);
                m6cVar3.R.setPivotY(0.0f);
                j6cVar4.addView(m6cVar3.R, o6f.e(-2, -2, i2));
                ArrayList arrayList322 = new ArrayList();
                ArrayList arrayList422 = new ArrayList();
                ArrayList arrayList522 = new ArrayList();
                zv1Var.H6(fc7Var, arrayList322, arrayList422, arrayList522);
                lm1 lm1Var222 = new lm1(zv1Var, (byte) 10);
                fc7Var2 = m6cVar3.H;
                ArrayList arrayList622 = zv1Var.getMediaDataController().n;
                if (zv1Var.z()) {
                }
                if (fc7Var2.u3()) {
                }
                if (!z2) {
                }
                if (zv1Var.e == null) {
                }
                z5 = z2;
                viewGroup = j6cVar4;
                if (!z5) {
                }
                z6 = false;
                TLRPC.User user322222 = zv1Var.f;
                if (user322222 == null) {
                }
                k0c resourceProvider22222 = zv1Var.getResourceProvider();
                if (z5) {
                }
                z7 = z6;
                z8 = true;
                g16 J22222 = g16.J(j6cVar2, resourceProvider22222, null, z8);
                if (z4) {
                }
                size = arrayList322.size();
                while (i3 < size) {
                }
                g16Var.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                g16Var.T(sm0Var, v7e.k(k0cVar), false);
                g16Var.b0();
                ViewGroup viewGroup422222 = g16Var.H;
                m6cVar.T = viewGroup422222;
                viewGroup422222.setPivotX(0.0f);
                m6cVar.T.setPivotY(0.0f);
                viewGroup.addView(m6cVar.T, o6f.e(-2, -2, 51));
                viewGroup2 = m6cVar.T;
                if (viewGroup2 instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z9) {
                }
                m6cVar2.e();
                m6cVar2.d0 = new su1(this, (byte) 5);
                m6cVar2.show();
                return z10;
            }
        }
        return false;
    }

    @Override // rd2
    public final void E1(yd2 yd2Var) {
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject.k.send_state != 0) {
            this.a.getSendMessagesHelper().f(messageObject);
        }
    }

    @Override // rd2
    public final boolean F1() {
        zv1 zv1Var = this.a;
        return zv1Var.n1.getKeyboardHeight() + zv1Var.Sa >= bm.M(20.0f);
    }

    @Override // rd2
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
        if (yd2Var == null || document == null) {
            return;
        }
        zv1 zv1Var = this.a;
        if (zv1Var.getParentLayout() == null || !j2(yd2Var)) {
            return;
        }
        boolean T3 = fc7.T3(document);
        yd2Var.setScrimBlockBounds(rectF);
        g16 K = g16.K(zv1Var, yd2Var);
        K.b(R.drawable.msg_download, wi6.M0(T3 ? 2131745501 : 2131745521, null), new op1(this, yd2Var, document, (byte) 3), false);
        K.p = new uu1(yd2Var, rectF, (byte) 0);
        K.c0();
    }

    @Override // rd2
    public final boolean G0(long j) {
        TLRPC.ChatFull N0;
        zv1 zv1Var = this.a;
        TLRPC.Chat chat = zv1Var.e;
        if (chat == null || bf2.V(chat)) {
            return false;
        }
        pk7 messagesController = zv1Var.getMessagesController();
        long j2 = zv1Var.e.id;
        if (j2 == j) {
            messagesController.getClass();
            return true;
        }
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j2));
        if (messagesController.getUserConfig().e() == j && M0 != null && M0.creator) {
            return true;
        }
        kp6 kp6Var = (kp6) messagesController.s1.f(j2);
        if (kp6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j) {
                    return chatParticipant instanceof TLRPC.TL_chatParticipantCreator;
                }
            }
        }
        return ((TLRPC.ChannelParticipant) kp6Var.f(j)) instanceof TLRPC.TL_channelParticipantCreator;
    }

    @Override // rd2
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
        TLRPC.Message message;
        int i;
        int i2;
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject == null || (message = messageObject.k) == null) {
            return;
        }
        byte b = pr0Var.a;
        byte b2 = 4;
        zv1 zv1Var = this.a;
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    zv1Var.X5(yd2Var, true, false, yd2Var.getLastTouchX(), yd2Var.getLastTouchY(), true, false, true);
                    return;
                } else {
                    if (b == 4) {
                        zv1Var.h2.k(messageObject.c2(), true);
                        return;
                    }
                    return;
                }
            }
            if (message.suggested_post != null) {
                i = ((e) zv1Var).currentAccount;
                boolean A = bf2.A(i, zv1Var.e, 24);
                if (A) {
                    i2 = ((e) zv1Var).currentAccount;
                    bf2.A(i2, zv1Var.e, 5);
                }
                fh fhVar = new fh((Object) this, (Object) message, A, (Object) messageObject, (byte) 6);
                TLRPC.SuggestedPost suggestedPost = message.suggested_post;
                zv1Var.r5(fhVar, ik.m(suggestedPost != null ? suggestedPost.price : null), !A);
                return;
            }
            return;
        }
        long n = qi3.n(message.from_id);
        y0 y0Var = new y0(this, message, (byte) 29);
        Pattern pattern = dk.a;
        Activity parentActivity = zv1Var.getParentActivity();
        byte b3 = 0;
        ie ieVar = new ie(0, null, parentActivity);
        String M0 = wi6.M0(2131743864, null);
        de deVar = ieVar.a;
        deVar.S = M0;
        deVar.U = bm.W2(wi6.a0(null, null, 2131743863, pk7.u1(znc.t0).C1(n, false)));
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        frameLayout.setClipChildren(false);
        EditText editText = new EditText(parentActivity);
        r1c.X(editText, p0c.A6, null);
        editText.setHint(wi6.M0(2131743862, null));
        r1c.D(editText, p0c.B6, null);
        editText.setTextSize(1, 16.0f);
        editText.setBackground(p0c.R(parentActivity));
        editText.setMaxLines(4);
        editText.setRawInputType(147457);
        editText.setImeOptions(6);
        editText.setFilters(new InputFilter[]{new uj(parentActivity)});
        editText.setPadding(wi6.a0 ? bm.M(24.0f) : 0, bm.M(8.0f), wi6.a0 ? 0 : bm.M(24.0f), bm.M(8.0f));
        editText.setSelection(editText.getText().toString().length());
        ieVar.n(frameLayout);
        ieVar.j(wi6.M0(2131751560, null), new o(y0Var, editText, b2));
        ieVar.g(wi6.M0(2131752564, null), null);
        deVar.O = new rf(editText, b3);
        frameLayout.addView(editText, o6f.d(-1, -2.0f, 0, 23.0f, 0.0f, 23.0f, 21.0f));
        editText.requestFocus();
        bm.h3(new c1(editText, (byte) 13), 100L);
        zv1Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, null);
        }
    }

    @Override // rd2
    public final void H(yd2 yd2Var) {
        fc7 messageObject = yd2Var.getMessageObject();
        messageObject.k.summarizedOpen = !r1.summarizedOpen;
        messageObject.s6(true);
        zv1 zv1Var = this.a;
        zv1Var.getMessagesStorage().c2(fc7.E0(messageObject.k), messageObject.k);
        zv1Var.getMessagesController().l4.h(messageObject, true, false);
        e(yd2Var, true, false, true);
    }

    @Override // rd2
    public final void J0(yd2 yd2Var, boolean z) {
        e(yd2Var, z, true, false);
    }

    @Override // rd2
    public final void J1() {
        k0c k0cVar;
        zv1 zv1Var = this.a;
        if (zv1Var.n1 == null || zv1Var.getParentActivity() == null) {
            return;
        }
        Context context = zv1Var.n1.getContext();
        k0cVar = ((e) zv1Var).resourceProvider;
        uk5.V0(context, zv1Var, k0cVar, null);
    }

    @Override // rd2
    public final boolean K1(bn bnVar) {
        TLRPC.InputStickerSet m1;
        int i;
        zv1 zv1Var = this.a;
        if (!zv1Var.getMessagesController().P3() && bnVar != null && !bnVar.standard) {
            long documentId = bnVar.getDocumentId();
            TLRPC.Document document = bnVar.document;
            if (document == null) {
                i = ((e) zv1Var).currentAccount;
                document = qm.e(i, documentId);
            }
            if (document != null && (m1 = fc7.m1(document)) != null) {
                uz6.e0(znc.t0).o0(m1, true);
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(m1);
                l14 l14Var = new l14(zv1Var, zv1Var.getParentActivity(), zv1Var.Ia, arrayList);
                d14 d14Var = l14Var.l1;
                d14Var.getClass();
                ImageReceiver imageReceiver = new ImageReceiver(d14Var);
                d14Var.r = imageReceiver;
                if (d14Var.d) {
                    imageReceiver.H();
                }
                d14Var.s = true;
                d14Var.w.f(true, 1.0f);
                d14Var.r.X(gu5.b(document), "140_140", gu5.c(uf4.y(document.thumbs, 90, false, null, false), document), "140_140", os3.d(document.thumbs, p0c.g6, 0.2f, true), 0L, null, null, 0);
                d14Var.r.k0(7);
                ImageReceiver imageReceiver2 = d14Var.r;
                imageReceiver2.v0 = true;
                imageReceiver2.u0 = true;
                imageReceiver2.L(1);
                ImageReceiver imageReceiver3 = d14Var.r;
                imageReceiver3.x0 = true;
                imageReceiver3.n0(d14Var);
                boolean V7 = zv1Var.V7();
                l14Var.g0 = V7;
                l14Var.h = V7;
                zv1Var.showDialog(l14Var);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x00ff, code lost:
    
        if (qi3.n(r5) != r8.m6) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013f  */
    @Override // rd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(yd2 yd2Var, int i, float f, float f2, boolean z) {
        Integer num;
        String str;
        TLRPC.MessageReplyHeader messageReplyHeader;
        String str2;
        byte[] bArr;
        TLRPC.MessageReplyHeader messageReplyHeader2;
        byte[] bArr2;
        TLRPC.Message message;
        String str3;
        long j;
        boolean z2;
        TLRPC.Chat M0;
        TLRPC.Message message2;
        TLRPC.MessageReplyHeader messageReplyHeader3;
        TLRPC.MessageReplyHeader messageReplyHeader4;
        TLRPC.Chat M02;
        TLRPC.MessageReplyHeader messageReplyHeader5;
        fc7 fc7Var;
        TLRPC.MessageReplyHeader messageReplyHeader6;
        TLRPC.MessageReplyHeader messageReplyHeader7;
        TLRPC.Message message3;
        TL_stories.StoryItem storyItem;
        org.telegram.ui.ActionBar.a aVar;
        boolean b = b();
        zv1 zv1Var = this.a;
        if (!b && !z) {
            aVar = ((e) zv1Var).actionBar;
            if ((aVar.C() || zv1Var.a8()) && !zv1Var.y9.y(yd2Var.getMessageObject())) {
                zv1Var.Qa(yd2Var, f, f2, !yd2Var.N2(f));
                return;
            }
            return;
        }
        if (moc.B(zv1Var.f)) {
            g1(yd2Var);
            return;
        }
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null) {
            if (messageObject.o4() && (storyItem = (message3 = messageObject.k).replyStory) != null) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    xu2.u(null, 2131744084, j41.b0(zv1Var), R.raw.story_bomb1, 36);
                    return;
                }
                storyItem.dialogId = qi3.n(message3.reply_to.peer);
                storyItem.messageId = messageObject.i1();
                storyItem.messageType = 3;
                oib.b(storyItem, zv1Var.f);
                zv1Var.getOrCreateStoryViewer().J(zv1Var.getParentActivity(), storyItem, gib.a(zv1Var.B0));
                return;
            }
            TLRPC.Message message4 = messageObject.k;
            if (message4 == null || (messageReplyHeader7 = message4.reply_to) == null || (messageReplyHeader7.flags & 2048) == 0) {
                if (message4 != null && (messageReplyHeader2 = message4.reply_to) != null && (bArr2 = messageReplyHeader2.poll_option) != null) {
                    num = null;
                    str2 = null;
                    bArr = bArr2;
                } else if (message4 == null || (messageReplyHeader = message4.reply_to) == null || !messageReplyHeader.quote) {
                    num = null;
                    str = null;
                } else {
                    String str4 = messageReplyHeader.quote_text;
                    r9 = (messageReplyHeader.flags & 1024) != 0 ? messageReplyHeader.quote_offset : -1;
                    num = null;
                    str2 = str4;
                    bArr = 0;
                }
                long j2 = zv1Var.m6;
                message = messageObject.k;
                if (message == null && (messageReplyHeader6 = message.reply_to) != null) {
                    TLRPC.Peer peer = messageReplyHeader6.reply_to_peer_id;
                    if (peer == null) {
                        str3 = str2;
                        TLRPC.MessageFwdHeader messageFwdHeader = messageReplyHeader6.reply_from;
                        if (messageFwdHeader != null) {
                            TLRPC.Peer peer2 = messageFwdHeader.from_id;
                            if (peer2 != null) {
                                if (!(peer2 instanceof TLRPC.TL_peerUser)) {
                                    j2 = qi3.n(peer2);
                                }
                                j = Long.MAX_VALUE;
                            } else {
                                TLRPC.Peer peer3 = messageFwdHeader.saved_from_peer;
                                if (peer3 != null) {
                                    j2 = qi3.n(peer3);
                                }
                                j = Long.MAX_VALUE;
                            }
                        }
                    } else {
                        if (!(peer instanceof TLRPC.TL_peerUser)) {
                            long n = qi3.n(peer);
                            z2 = true;
                            j = n;
                            str3 = str2;
                            M0 = j >= 0 ? zv1Var.getMessagesController().M0(Long.valueOf(-j)) : null;
                            if (j != Long.MAX_VALUE) {
                                boolean z3 = z2;
                                if (j == zv1Var.m6 || M0 == null || bf2.t0(M0) || (!M0.left && !M0.kicked)) {
                                    if (((j == zv1Var.m6 && (!bf2.c0(zv1Var.e) || !z3)) || j == Long.MAX_VALUE) && (zv1Var.h4 != 3 || ((fc7Var = messageObject.C) != null && fc7Var.T1() == zv1Var.c()))) {
                                        int i2 = zv1Var.h4;
                                        if (i2 == 2 || i2 == 1) {
                                            zv1Var.r9.D(i);
                                            zv1Var.finishFragment();
                                            return;
                                        }
                                        if (bArr != 0) {
                                            zv1Var.m8 = bArr;
                                        } else if (num != null) {
                                            zv1Var.l8 = num;
                                        } else {
                                            TLRPC.Message message5 = messageObject.k;
                                            if (message5 != null && (messageReplyHeader5 = message5.reply_to) != null && messageReplyHeader5.quote) {
                                                zv1Var.i8 = true;
                                                zv1Var.k8 = messageReplyHeader5.quote_text;
                                                zv1Var.n8 = r9;
                                                zv1Var.h8 = true;
                                            }
                                        }
                                        ef7 ef7Var = new ef7((Object) this, i, (Object) messageObject, (Object) num, (Object) bArr, (byte) 10);
                                        if (!zv1Var.E0.O) {
                                            ef7Var.run();
                                            return;
                                        }
                                        zv1Var.H3 = false;
                                        zv1Var.Lb(false, true, false);
                                        zv1Var.sd(zv1Var.getMediaDataController().f0(), zv1Var.getMediaDataController().f1, zv1Var.getMediaDataController().l0());
                                        bm.h3(ef7Var, 80L);
                                        return;
                                    }
                                    Integer num2 = num;
                                    byte[] bArr3 = bArr;
                                    if (LaunchActivity.L1 != null) {
                                        r11 r11Var = zv1Var.Ec;
                                        if (r11Var != null) {
                                            r11Var.a(false);
                                            zv1Var.Ec = null;
                                        }
                                        LaunchActivity launchActivity = LaunchActivity.L1;
                                        final su suVar = new su(this, messageObject, yd2Var);
                                        zv1Var.Ec = suVar;
                                        int i1 = messageObject.i1();
                                        ArrayList arrayList = launchActivity.e0;
                                        if (j < 0 && (M02 = pk7.u1(launchActivity.P).M0(Long.valueOf(-j))) != null && bf2.c0(M02)) {
                                            suVar.d();
                                            final byte b2 = 0;
                                            launchActivity.m0(j, Integer.valueOf(i), str3, num2, bArr3, new Runnable() { // from class: o76
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    byte b3 = b2;
                                                    su suVar2 = suVar;
                                                    switch (b3) {
                                                        case 0:
                                                            String str5 = LaunchActivity.G1;
                                                            suVar2.c(false);
                                                            break;
                                                        default:
                                                            String str6 = LaunchActivity.G1;
                                                            suVar2.c(false);
                                                            break;
                                                    }
                                                }
                                            }, i1, r9);
                                            return;
                                        }
                                        String str5 = str3;
                                        int i3 = r9;
                                        suVar.d();
                                        Bundle bundle = new Bundle();
                                        if (j >= 0) {
                                            bundle.putLong("user_id", j);
                                        } else {
                                            long j3 = -j;
                                            TLRPC.Chat M03 = pk7.u1(launchActivity.P).M0(Long.valueOf(j3));
                                            if (M03 != null && M03.forum) {
                                                final byte b3 = 1;
                                                launchActivity.m0(j, Integer.valueOf(i), str5, num2, bArr3, new Runnable() { // from class: o76
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        byte b32 = b3;
                                                        su suVar2 = suVar;
                                                        switch (b32) {
                                                            case 0:
                                                                String str52 = LaunchActivity.G1;
                                                                suVar2.c(false);
                                                                break;
                                                            default:
                                                                String str6 = LaunchActivity.G1;
                                                                suVar2.c(false);
                                                                break;
                                                        }
                                                    }
                                                }, i1, i3);
                                                return;
                                            }
                                            bundle.putLong("chat_id", j3);
                                        }
                                        bundle.putInt("message_id", i);
                                        e eVar = !arrayList.isEmpty() ? (e) o40.h(1, arrayList) : null;
                                        if (eVar == null || pk7.u1(launchActivity.P).C(bundle, eVar, null, null)) {
                                            bm.g3(new k76(launchActivity, bundle, bArr3, i, num2, str5, i3, j, suVar, eVar));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                            message2 = messageObject.k;
                            if (message2 != null || (messageReplyHeader4 = message2.reply_to) == null || TextUtils.isEmpty(messageReplyHeader4.quote_text) || !messageObject.c1 || messageObject.d1 || messageObject.b6()) {
                                TLRPC.Message message6 = messageObject.k;
                                j41.b0(zv1Var).Q(R.raw.error, 36, wi6.M0((message6 == null && (messageReplyHeader3 = message6.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? bf2.T(M0) ? 2131746024 : 2131746025 : 2131746023 : (M0 == null && M0.megagroup) ? 2131745846 : !bf2.T(M0) ? 2131745847 : 2131745848, null)).k(true);
                            } else {
                                messageObject.d1 = true;
                                zv1Var.dd(messageObject, true);
                                return;
                            }
                        }
                        str3 = str2;
                    }
                    z2 = false;
                    if (j >= 0) {
                    }
                    if (j != Long.MAX_VALUE) {
                    }
                    message2 = messageObject.k;
                    if (message2 != null) {
                    }
                    TLRPC.Message message62 = messageObject.k;
                    j41.b0(zv1Var).Q(R.raw.error, 36, wi6.M0((message62 == null && (messageReplyHeader3 = message62.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? bf2.T(M0) ? 2131746024 : 2131746025 : 2131746023 : (M0 == null && M0.megagroup) ? 2131745846 : !bf2.T(M0) ? 2131745847 : 2131745848, null)).k(true);
                }
                str3 = str2;
                j = j2;
                z2 = false;
                if (j >= 0) {
                }
                if (j != Long.MAX_VALUE) {
                }
                message2 = messageObject.k;
                if (message2 != null) {
                }
                TLRPC.Message message622 = messageObject.k;
                j41.b0(zv1Var).Q(R.raw.error, 36, wi6.M0((message622 == null && (messageReplyHeader3 = message622.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? bf2.T(M0) ? 2131746024 : 2131746025 : 2131746023 : (M0 == null && M0.megagroup) ? 2131745846 : !bf2.T(M0) ? 2131745847 : 2131745848, null)).k(true);
            }
            num = Integer.valueOf(messageReplyHeader7.todo_item_id);
            str = null;
            str2 = str;
            bArr = str;
            long j22 = zv1Var.m6;
            message = messageObject.k;
            if (message == null) {
            }
            str3 = str2;
            j = j22;
            z2 = false;
            if (j >= 0) {
            }
            if (j != Long.MAX_VALUE) {
            }
            message2 = messageObject.k;
            if (message2 != null) {
            }
            TLRPC.Message message6222 = messageObject.k;
            j41.b0(zv1Var).Q(R.raw.error, 36, wi6.M0((message6222 == null && (messageReplyHeader3 = message6222.reply_to) != null && messageReplyHeader3.quote) ? (M0 == null || !M0.megagroup) ? bf2.T(M0) ? 2131746024 : 2131746025 : 2131746023 : (M0 == null && M0.megagroup) ? 2131745846 : !bf2.T(M0) ? 2131745847 : 2131745848, null)).k(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // rd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0(yd2 yd2Var) {
        fc7 messageObject;
        TLRPC.MessageReplies messageReplies;
        int i;
        long j;
        ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (fc7) arrayList.get(0);
                fc7 fc7Var = messageObject;
                messageReplies = fc7Var.k.replies;
                if (messageReplies == null) {
                    i = messageReplies.read_max_id;
                    j = messageReplies.channel_id;
                } else {
                    i = -1;
                    j = 0;
                }
                int i2 = i;
                long j2 = j;
                zv1 zv1Var = this.a;
                zv1Var.oa(zv1Var.e.id, fc7Var, fc7Var.i1(), j2, i2, 0, null);
            }
        }
        messageObject = yd2Var.getMessageObject();
        fc7 fc7Var2 = messageObject;
        messageReplies = fc7Var2.k.replies;
        if (messageReplies == null) {
        }
        int i22 = i;
        long j22 = j;
        zv1 zv1Var2 = this.a;
        zv1Var2.oa(zv1Var2.e.id, fc7Var2, fc7Var2.i1(), j22, i22, 0, null);
    }

    @Override // rd2
    public final boolean N() {
        SparseArray[] sparseArrayArr = this.a.p6;
        return sparseArrayArr[1].size() + sparseArrayArr[0].size() > 0;
    }

    @Override // rd2
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
        s02 s02Var;
        zv1 zv1Var = this.a;
        if (!z && (s02Var = zv1Var.d4) != null) {
            s02Var.b(yd2Var.getMessageObject(), characterStyle instanceof flc ? "@" : (!(characterStyle instanceof URLSpan) || (characterStyle instanceof ls4)) ? null : ((URLSpan) characterStyle).getURL());
        }
        zv1Var.l6(characterStyle, z, yd2Var.getMessageObject(), yd2Var);
    }

    @Override // rd2
    public final boolean P() {
        zv1 zv1Var = this.a;
        return moc.B(zv1Var.f) || moc.D(zv1Var.f);
    }

    @Override // rd2
    public final boolean Q0(yd2 yd2Var, final TLRPC.TodoItem todoItem, final boolean z) {
        int i;
        int i2;
        boolean v3 = fc7.v3(yd2Var.getMessageObject().k);
        zv1 zv1Var = this.a;
        if (v3) {
            TLRPC.Message message = yd2Var.getMessageObject().k;
            long n = qi3.n(message != null ? message.from_id : null);
            j41 b0 = j41.b0(zv1Var);
            i2 = ((e) zv1Var).currentAccount;
            b0.Q(R.raw.passcode_lock_close, 36, bm.W2(wi6.a0(null, null, 2131743562, qi3.k(i2, n)))).k(true);
            return false;
        }
        if (!yd2Var.getMessageObject().q()) {
            TLRPC.Message message2 = yd2Var.getMessageObject().k;
            long n2 = qi3.n(message2 != null ? message2.from_id : null);
            j41 b02 = j41.b0(zv1Var);
            i = ((e) zv1Var).currentAccount;
            b02.Q(R.raw.passcode_lock_close, 36, bm.W2(wi6.a0(null, null, 2131743563, qi3.k(i, n2)))).k(true);
            return false;
        }
        if (!zv1Var.getUserConfig().p()) {
            j41.b0(zv1Var).Q(R.raw.star_premium_2, 36, bm.R2(wi6.M0(2131743539, null), -1, 2, new su1(this, (byte) 9), null)).k(true);
            return false;
        }
        final long M = bf2.M(zv1Var.e, zv1Var.u8, true);
        final pia sendMessagesHelper = zv1Var.getSendMessagesHelper();
        final fc7 messageObject = yd2Var.getMessageObject();
        sendMessagesHelper.getClass();
        if (messageObject == null) {
            return true;
        }
        final int hash = Objects.hash(Long.valueOf(fc7.E0(messageObject.k)), Integer.valueOf(messageObject.i1()), Integer.valueOf(todoItem.id));
        sendMessagesHelper.I.put(Integer.valueOf(hash), Boolean.valueOf(z));
        TLMethod_messages_toggleTodoCompleted tLMethod_messages_toggleTodoCompleted = new TLMethod_messages_toggleTodoCompleted();
        tLMethod_messages_toggleTodoCompleted.msg_id = messageObject.i1();
        tLMethod_messages_toggleTodoCompleted.peer = sendMessagesHelper.getMessagesController().l1(fc7.E0(messageObject.k));
        if (z) {
            tLMethod_messages_toggleTodoCompleted.completed.add(Integer.valueOf(todoItem.id));
        } else {
            tLMethod_messages_toggleTodoCompleted.incompleted.add(Integer.valueOf(todoItem.id));
        }
        sendMessagesHelper.getConnectionsManager().sendRequest(tLMethod_messages_toggleTodoCompleted, new RequestDelegate() { // from class: aia
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                pia piaVar = pia.this;
                final boolean z2 = z;
                if (tL_error == null) {
                    final en7 messagesStorage = piaVar.getMessagesStorage();
                    fc7 fc7Var = messageObject;
                    final long E0 = fc7.E0(fc7Var.k);
                    final int i1 = fc7Var.i1();
                    final int i3 = todoItem.id;
                    final long e = messagesStorage.getUserConfig().e();
                    final int currentTime = messagesStorage.getConnectionsManager().getCurrentTime();
                    wr3 wr3Var = messagesStorage.a;
                    final long j = M;
                    wr3Var.b(new Runnable() { // from class: km7
                        /* JADX WARN: Removed duplicated region for block: B:104:0x01a7  */
                        /* JADX WARN: Removed duplicated region for block: B:106:0x01ac  */
                        /* JADX WARN: Removed duplicated region for block: B:31:0x01a0 A[ORIG_RETURN, RETURN] */
                        /* JADX WARN: Removed duplicated region for block: B:33:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:55:0x0168  */
                        /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:66:0x018b  */
                        /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:72:0x0197  */
                        /* JADX WARN: Removed duplicated region for block: B:74:0x019c  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void run() {
                            SQLitePreparedStatement sQLitePreparedStatement;
                            SQLiteCursor sQLiteCursor;
                            SQLitePreparedStatement sQLitePreparedStatement2;
                            SQLitePreparedStatement sQLitePreparedStatement3;
                            SQLiteCursor sQLiteCursor2;
                            SQLiteCursor queryFinalized;
                            NativeByteBuffer byteBufferValue;
                            NativeByteBuffer byteBufferValue2;
                            en7 en7Var = en7.this;
                            long j2 = E0;
                            int i4 = i1;
                            long j3 = e;
                            long j4 = j;
                            int i5 = i3;
                            boolean z3 = z2;
                            int i6 = currentTime;
                            SQLiteCursor sQLiteCursor3 = null;
                            try {
                                sQLiteCursor = en7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                try {
                                    if (sQLiteCursor.next() && (byteBufferValue2 = sQLiteCursor.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                        TLdeserialize.readAttachPath(byteBufferValue2, j3);
                                        byteBufferValue2.reuse();
                                        sQLiteCursor.dispose();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaToDo) {
                                            fc7.l6(en7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia, i5, z3, i6);
                                            sQLitePreparedStatement = en7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                                            try {
                                                sQLitePreparedStatement.requery();
                                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                                fc7.C5(TLdeserialize);
                                                TLdeserialize.serializeToStream(nativeByteBuffer);
                                                sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                                                sQLitePreparedStatement.bindInteger(2, i4);
                                                sQLitePreparedStatement.bindLong(3, j2);
                                                sQLitePreparedStatement.step();
                                                sQLitePreparedStatement.dispose();
                                                nativeByteBuffer.reuse();
                                            } catch (Exception e2) {
                                                e = e2;
                                                sQLitePreparedStatement2 = sQLitePreparedStatement;
                                                sQLiteCursor = null;
                                                try {
                                                    zf4.g(e, true);
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                        sQLiteCursor = null;
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                        sQLitePreparedStatement2.dispose();
                                                        sQLitePreparedStatement3 = null;
                                                        if (en7Var.u0(5, j2)) {
                                                        }
                                                    } else {
                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        if (en7Var.u0(5, j2)) {
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    sQLiteCursor3 = sQLiteCursor;
                                                    sQLitePreparedStatement = sQLitePreparedStatement2;
                                                    if (sQLiteCursor3 != null) {
                                                        sQLiteCursor3.dispose();
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                        sQLitePreparedStatement.dispose();
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                if (sQLiteCursor3 != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        sQLiteCursor = null;
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        sQLiteCursor = null;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLitePreparedStatement2 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLiteCursor3 = sQLiteCursor;
                                    sQLitePreparedStatement = null;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                sQLiteCursor = null;
                                sQLitePreparedStatement2 = null;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLitePreparedStatement = null;
                            }
                            sQLitePreparedStatement3 = null;
                            try {
                                if (en7Var.u0(5, j2)) {
                                    try {
                                        sQLiteCursor2 = sQLiteCursor;
                                        try {
                                            queryFinalized = en7Var.b.queryFinalized("SELECT data FROM messages_topics WHERE uid = " + j2 + " AND mid = " + i4, new Object[0]);
                                            try {
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor3 = queryFinalized;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor3 = queryFinalized;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            zf4.g(e, true);
                                            if (sQLiteCursor3 != null) {
                                            }
                                            if (sQLitePreparedStatement3 == null) {
                                            }
                                            sQLitePreparedStatement3.dispose();
                                        } catch (Throwable th6) {
                                            th = th6;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            if (sQLiteCursor3 != null) {
                                            }
                                            if (sQLitePreparedStatement3 != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor2 = sQLiteCursor;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        sQLiteCursor2 = sQLiteCursor;
                                    }
                                    if (queryFinalized.next() && (byteBufferValue = queryFinalized.byteBufferValue(0)) != null) {
                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                        TLdeserialize2.readAttachPath(byteBufferValue, j3);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaToDo) {
                                            fc7.l6(en7Var.currentAccount, j4, (TLRPC.TL_messageMediaToDo) messageMedia2, i5, z3, i6);
                                            queryFinalized.dispose();
                                            try {
                                                SQLitePreparedStatement executeFast = en7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                                                try {
                                                    executeFast.requery();
                                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(TLdeserialize2.getObjectSize());
                                                    TLdeserialize2.serializeToStream(nativeByteBuffer2);
                                                    executeFast.bindByteBuffer(1, nativeByteBuffer2);
                                                    executeFast.bindInteger(2, i4);
                                                    executeFast.bindLong(3, j2);
                                                    executeFast.step();
                                                    executeFast.dispose();
                                                    try {
                                                        nativeByteBuffer2.reuse();
                                                        sQLitePreparedStatement3 = null;
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 == null) {
                                                            return;
                                                        }
                                                    } catch (Exception e8) {
                                                        e = e8;
                                                        sQLitePreparedStatement3 = null;
                                                        zf4.g(e, true);
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 == null) {
                                                            return;
                                                        }
                                                        sQLitePreparedStatement3.dispose();
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        sQLitePreparedStatement3 = null;
                                                        if (sQLiteCursor3 != null) {
                                                            sQLiteCursor3.dispose();
                                                        }
                                                        if (sQLitePreparedStatement3 != null) {
                                                            sQLitePreparedStatement3.dispose();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Exception e9) {
                                                    e = e9;
                                                    sQLitePreparedStatement3 = executeFast;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    sQLitePreparedStatement3 = executeFast;
                                                }
                                            } catch (Exception e10) {
                                                e = e10;
                                            }
                                            sQLitePreparedStatement3.dispose();
                                        }
                                    }
                                    sQLiteCursor3 = queryFinalized;
                                    if (sQLiteCursor3 != null) {
                                    }
                                    if (sQLitePreparedStatement3 == null) {
                                    }
                                    sQLitePreparedStatement3.dispose();
                                }
                            } catch (Throwable th10) {
                                th = th10;
                            }
                        }
                    });
                    piaVar.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                }
                bm.g3(new p94((Object) piaVar, hash, z2, (byte) 3));
            }
        });
        return true;
    }

    @Override // rd2
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
        tr5 tr5Var;
        int i;
        int i2;
        tr5 tr5Var2;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() == null || tLObject == null) {
            return;
        }
        tr5Var = ((e) zv1Var).parentLayout;
        if (tr5Var != null) {
            tr5Var2 = ((e) zv1Var).parentLayout;
            if (((ActionBarLayout) tr5Var2).v()) {
                return;
            }
        }
        Bundle bundle = new Bundle();
        boolean z2 = tLObject instanceof TLRPC.Chat;
        if (z2) {
            bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
        } else if (!(tLObject instanceof TLRPC.User)) {
            return;
        } else {
            bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
        }
        if (!z || !z2) {
            if (bf2.V(z2 ? (TLRPC.Chat) tLObject : null)) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                i = ((e) zv1Var).currentAccount;
                long j = -chat.id;
                long j2 = chat.min ? 0L : chat.access_hash;
                i2 = ((e) zv1Var).currentAccount;
                ee4 ee4Var = new ee4(j, j2, 0, "open_channel", null, "channel_rec", null, be4.g(i2), Utilities.b.nextLong());
                String i3 = be4.i(i);
                if (i3 != null) {
                    be4.e.postRunnable(new ud4(i3, ee4Var, (byte) 0));
                }
            }
            zv1Var.presentFragment(new zv1(bundle));
            return;
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, 2, zv1Var.getResourceProvider(), zv1Var.getParentActivity());
        r1c.h(p0c.A8, zv1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        c8 c8Var = new c8(zv1Var.getParentActivity(), false, false);
        c8Var.k(wi6.M0(2131747404, null), R.drawable.msg_channel, null);
        c8Var.setMinimumWidth(xw7.p2);
        c8Var.setOnClickListener(new u81(this, (byte) 10));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
        c8 c8Var2 = new c8(zv1Var.getParentActivity(), false, false);
        c8Var2.k(wi6.M0(2131746254, null), R.drawable.msg_addbot, null);
        c8Var2.setMinimumWidth(xw7.p2);
        c8Var2.setOnClickListener(new c0(this, (TLRPC.Chat) tLObject, yd2Var, (byte) 19));
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
        zv1 zv1Var2 = new zv1(bundle);
        zv1Var2.na = true;
        zv1Var.presentFragmentAsPreviewWithMenu(zv1Var2, actionBarPopupWindow$ActionBarPopupWindowLayout);
        zv1Var.o5();
    }

    @Override // rd2
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        zv1 zv1Var = this.a;
        if (zv1Var.Z7()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        if (zv1Var.getParentActivity() != null) {
            if (zv1Var.e1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_buttonTypeRequestPeer.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                ps1 ps1Var = zv1Var.b0;
                fc7 messageObject = yd2Var.getMessageObject();
                fc7 messageObject2 = yd2Var.getMessageObject();
                er1 er1Var = null;
                String str = tL_inlineButtonTypeUrl != null ? tL_inlineButtonTypeUrl.url : null;
                r11 r11Var = zv1Var.Ec;
                if (r11Var != null) {
                    r11Var.a(true);
                    zv1Var.Ec = null;
                }
                if (str == null || yd2Var.getMessageObject() == null) {
                    zv1Var.Ec = null;
                } else {
                    er1Var = new er1(zv1Var, yd2Var.getMessageObject().i1(), str, yd2Var, (byte) 1);
                    zv1Var.Ec = er1Var;
                }
                ps1Var.v0(keyboardButtonProto, messageObject, messageObject2, er1Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v2, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.TLRPC$ChatParticipant] */
    /* JADX WARN: Type inference failed for: r8v0, types: [jv1] */
    @Override // rd2
    public final void S1(yd2 yd2Var) {
        TLRPC.Chat chat;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.ChatFull N0;
        TLRPC.User currentUser = yd2Var.getCurrentUser();
        zv1 zv1Var = this.a;
        if (!bm.G1(zv1Var.getParentActivity()) || (chat = zv1Var.e) == null || currentUser == null || bf2.V(chat)) {
            return;
        }
        pk7 messagesController = zv1Var.getMessagesController();
        long j = zv1Var.e.id;
        long j2 = currentUser.id;
        kp6 kp6Var = (kp6) messagesController.s1.f(j);
        if (kp6Var == null && (N0 = messagesController.N0(j)) != null && N0.participants != null) {
            for (int i = 0; i < N0.participants.participants.size(); i++) {
                chatParticipant = N0.participants.participants.get(i);
                if (chatParticipant.user_id == j2) {
                    break;
                }
            }
        }
        chatParticipant = (TLObject) kp6Var.f(j2);
        d(yd2Var, chatParticipant);
    }

    @Override // rd2
    public final int U() {
        return this.a.h4;
    }

    @Override // rd2
    public final void U0(yd2 yd2Var) {
        int i;
        int i2;
        bs1 bs1Var;
        fc7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
        if (primaryMessageObject != null) {
            primaryMessageObject.j3 = !primaryMessageObject.j3;
            primaryMessageObject.M1 = true;
            zv1 zv1Var = this.a;
            yr1 yr1Var = zv1Var.B0;
            if (yr1Var != null && (bs1Var = zv1Var.D0) != null && bs1Var.y < 0) {
                for (int childCount = yr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = zv1Var.B0.getChildAt(childCount);
                    zv1Var.B0.getClass();
                    i = RecyclerView.U(childAt);
                    if (i >= 0 && hae.d(childAt)) {
                        i2 = zv1Var.g7(childAt);
                        break;
                    }
                }
            }
            i = -1;
            i2 = 0;
            zv1Var.ed(primaryMessageObject, false);
            in5 in5Var = zv1Var.Q1;
            if (in5Var != null) {
                in5Var.f(true);
            }
            if (i < 0 || yd2Var.getCurrentMessagesGroup() != null) {
                return;
            }
            zv1Var.D0.g1(i, i2);
        }
    }

    @Override // rd2
    public final void U1(yd2 yd2Var) {
        fc7 messageObject = yd2Var.getMessageObject();
        zv1 zv1Var = this.a;
        zv1Var.w5 = messageObject;
        zv1Var.A7();
    }

    @Override // rd2
    public final void V(yd2 yd2Var) {
        fc7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
        if (primaryMessageObject == null) {
            return;
        }
        this.a.ed(primaryMessageObject, false);
    }

    @Override // rd2
    public final void V0(yd2 yd2Var, float f, float f2) {
        this.a.X5(yd2Var, true, false, f, f2, false, false, false);
    }

    @Override // rd2
    public final qo8 V1() {
        return this.a.ab;
    }

    @Override // rd2
    public final int W(yd2 yd2Var) {
        kr8 kr8Var;
        zv1 zv1Var = this.a;
        if (!zv1Var.Hd.f || (kr8Var = zv1Var.Qd) == null || kr8Var.n != yd2Var || kr8Var.a.getWidth() <= 0) {
            return 0;
        }
        return zv1Var.Qd.a.getHeight();
    }

    @Override // rd2
    public final void W1(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new tm2(str2, str, false), 0, spannableString.length(), 33);
        bm.g(spannableString);
        j41.b0(this.a).i(wi6.M0(2131751978, null)).j();
    }

    @Override // rd2
    public final void X(yd2 yd2Var) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() != null) {
            if (zv1Var.Ba == null) {
                jc9 jc9Var = new jc9(zv1Var.getParentActivity());
                zv1Var.Ba = jc9Var;
                zv1Var.n1.addView(jc9Var, o6f.e(-1, -1, 48));
            }
            jc9 jc9Var2 = zv1Var.Ba;
            HashMap hashMap = jc9Var2.a;
            ArrayList arrayList = jc9Var2.c;
            arrayList.clear();
            int i = jc9Var2.d;
            znc h = znc.h(i);
            long j = h.n;
            arrayList.add(Long.valueOf(j));
            if (h.W) {
                ArrayList arrayList2 = uz6.e0(i).j1;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TLRPC.TL_topPeer tL_topPeer = (TLRPC.TL_topPeer) obj;
                    long j2 = tL_topPeer.peer.user_id;
                    if (j2 != 0 && pk7.u1(i).Z1(Long.valueOf(tL_topPeer.peer.user_id)) != null) {
                        arrayList.add(Long.valueOf(j2));
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = pk7.u1(i).y;
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList4.get(i3);
                if (dialog instanceof TLRPC.TL_dialog) {
                    long j3 = dialog.id;
                    if (j3 != j && !qi3.B(j3)) {
                        if (qi3.D(dialog.id)) {
                            TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(dialog.id));
                            if (Z1 != null && !moc.v(Z1) && !moc.z(Z1) && !moc.C(Z1.id)) {
                                int i4 = dialog.folder_id;
                                long j4 = dialog.id;
                                if (i4 == 1) {
                                    arrayList3.add(Long.valueOf(j4));
                                } else {
                                    arrayList.add(Long.valueOf(j4));
                                }
                            }
                        } else {
                            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-dialog.id));
                            if (M0 != null && !M0.forum && !bf2.r0(M0) && ((!M0.gigagroup || bf2.N(M0)) && (!bf2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                                int i5 = dialog.folder_id;
                                long j5 = dialog.id;
                                if (i5 == 1) {
                                    arrayList3.add(Long.valueOf(j5));
                                } else {
                                    arrayList.add(Long.valueOf(j5));
                                }
                            }
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
            String b = jc9.b(yd2Var);
            if (b != null) {
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    Long l = (Long) obj2;
                    if (hashSet.add(l) && qi3.D(l.longValue())) {
                        arrayList5.add(l);
                    }
                }
                ic9 ic9Var = new ic9(jc9Var2, yd2Var, arrayList5, new d09(jc9Var2, b, (byte) 29));
                ic9Var.setBounds(0, 0, jc9Var2.getMeasuredWidth(), jc9Var2.getMeasuredHeight());
                ic9Var.setCallback(jc9Var2);
                if (hashMap.containsKey(b)) {
                    return;
                }
                hashMap.put(b, ic9Var);
            }
        }
    }

    @Override // rd2
    public final String X0(yd2 yd2Var) {
        zv1 zv1Var;
        int i;
        if (yd2Var.getMessageObject() == null || (i = (zv1Var = this.a).Ac) == 0 || i != yd2Var.getMessageObject().i1() || zv1Var.Bc != 3) {
            return null;
        }
        return zv1Var.Dc;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067 A[RETURN] */
    @Override // rd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X1(long j) {
        TLRPC.ChatFull N0;
        zv1 zv1Var = this.a;
        TLRPC.Chat chat = zv1Var.e;
        if (chat != null && !bf2.V(chat)) {
            pk7 messagesController = zv1Var.getMessagesController();
            long j2 = zv1Var.e.id;
            if (j2 == j) {
                messagesController.getClass();
                return true;
            }
            kp6 kp6Var = (kp6) messagesController.s1.f(j2);
            if (kp6Var == null && (N0 = messagesController.N0(j2)) != null && N0.participants != null) {
                for (int i = 0; i < N0.participants.participants.size(); i++) {
                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(i);
                    if (chatParticipant.user_id == j) {
                        if ((chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) || (chatParticipant instanceof TLRPC.TL_chatParticipantCreator)) {
                            return true;
                        }
                    }
                }
            }
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) kp6Var.f(j);
            if ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) {
            }
        }
        return false;
    }

    @Override // rd2
    public final jw1 Y() {
        return this.a.Uc;
    }

    @Override // rd2
    public final void Y0(yd2 yd2Var) {
        float M;
        if (yd2Var.getMessageObject().I3()) {
            a1();
            return;
        }
        zv1 zv1Var = this.a;
        if (zv1Var.B3 || zv1Var.B0 == null || zv1Var.getParentActivity() == null || zv1Var.fragmentView == null) {
            return;
        }
        if (zv1Var.K2 == null) {
            int indexOfChild = zv1Var.n1.indexOfChild(zv1Var.V);
            if (indexOfChild == -1) {
                return;
            }
            in5 w4 = zv1Var.w4(250.0f, 3, indexOfChild + 1, false);
            zv1Var.K2 = w4;
            w4.u(wi6.M0(2131749001, null));
        }
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null) {
            TLRPC.User currentUser = yd2Var.getCurrentUser();
            if (currentUser == null || currentUser.id != 0) {
                float M2 = bm.M(22.0f);
                M = (messageObject.Y3() || !yd2Var.B9 || yd2Var.m9 == null) ? M2 : bm.M(20.0f) + M2;
            } else {
                M = (yd2Var.getMeasuredHeight() - Math.max(0, yd2Var.getBottom() - ((View) yd2Var.getParent()).getMeasuredHeight())) - bm.M(50.0f);
            }
            if (zv1Var.u7(yd2Var, M) > bm.M(80.0f)) {
                zv1Var.K2.y(zv1Var.t7(yd2Var, yd2Var.getForwardNameCenterX()), zv1Var.u7(yd2Var, M) - bm.M(4.0f), true);
            }
        }
    }

    @Override // rd2
    public final void Z(fc7 fc7Var) {
        this.a.s.put(fc7Var, Boolean.TRUE);
    }

    @Override // rd2
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        fc7 messageObject;
        TLRPC.Message message;
        TL_iv.RichMessage richMessage;
        if (yd2Var != null && pageBlock != null) {
            zv1 zv1Var = this.a;
            if (zv1Var.getParentActivity() != null && (messageObject = yd2Var.getMessageObject()) != null && (message = messageObject.k) != null && messageObject.z2 != null && (richMessage = message.rich_message) != null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = messageObject.z2.g;
                for (int i = 0; i < arrayList2.size(); i++) {
                    wu9 wu9Var = (wu9) arrayList2.get(i);
                    if (wu9Var instanceof jv9) {
                        arrayList.add(((jv9) wu9Var).t0);
                    } else if (wu9Var instanceof vv9) {
                        arrayList.add(((vv9) wu9Var).t0);
                    } else if (wu9Var instanceof bv9) {
                        ArrayList arrayList3 = ((bv9) wu9Var).a0;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            arrayList.add(((qu9) obj).b);
                        }
                    } else if (wu9Var instanceof nv9) {
                        ArrayList arrayList4 = ((nv9) wu9Var).a0;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            Object obj2 = arrayList4.get(i3);
                            i3++;
                            arrayList.add(((qu9) obj2).b);
                        }
                    }
                }
                int indexOf = arrayList.indexOf(pageBlock);
                if (indexOf >= 0) {
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.U1(null, zv1Var, null);
                    return s0.n1(null, null, null, null, null, null, null, indexOf, new qu1(zv1Var, arrayList), null, 0L, 0L, 0L, true, new pu1(richMessage, arrayList, messageObject), null);
                }
            }
        }
        return false;
    }

    public final void a(TLRPC.Chat chat) {
        SpannableStringBuilder spannableStringBuilder;
        zv1 zv1Var = this.a;
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null) {
            CharSequence fieldText = ps1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String K = bf2.K(chat, false);
            if (K != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) K).append((CharSequence) " ");
                zv1Var.b0.setFieldText(spannableStringBuilder);
                bm.h3(new su1(this, (byte) 6), 200L);
            }
        }
    }

    @Override // rd2
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
        fr1 fr1Var;
        int i;
        cm7 cm7Var;
        fc7 messageObject = yd2Var.getMessageObject();
        byte b = 1;
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview)) {
            TLRPC.Message message = messageObject.k;
            TLRPC.MessageMedia messageMedia = message.media;
            if (messageMedia instanceof TLRPC.TL_messageMediaPaidMedia) {
                TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) messageMedia;
                ArrayList arrayList = new ArrayList();
                int i2 = -1;
                for (int i3 = 0; i3 < tL_messageMediaPaidMedia.extended_media.size(); i3++) {
                    TLRPC.MessageExtendedMedia messageExtendedMedia2 = tL_messageMediaPaidMedia.extended_media.get(i3);
                    if (messageExtendedMedia2 instanceof TLRPC.TL_messageExtendedMedia) {
                        TLRPC.TL_messageExtendedMedia tL_messageExtendedMedia = (TLRPC.TL_messageExtendedMedia) messageExtendedMedia2;
                        if (tL_messageExtendedMedia == messageExtendedMedia) {
                            i2 = arrayList.size();
                        }
                        TLRPC.TL_message N5 = zv1.N5(message);
                        if (!TextUtils.isEmpty(tL_messageExtendedMedia.attachPath)) {
                            N5.attachPath = tL_messageExtendedMedia.attachPath;
                        } else if (tL_messageMediaPaidMedia.extended_media.size() == 1) {
                            N5.attachPath = message.attachPath;
                        }
                        N5.media = tL_messageExtendedMedia.media;
                        N5.noforwards = true;
                        arrayList.add(new fc7(messageObject.K1, N5, false, true));
                    }
                }
                if (i2 <= -1 || arrayList.isEmpty()) {
                    return;
                }
                PhotoViewer s0 = PhotoViewer.s0();
                zv1 zv1Var = this.a;
                s0.U1(null, zv1Var, zv1Var.Ia);
                PhotoViewer.s0().o1(arrayList, i2, this.a.a(), 0L, 0L, this.a.lb);
                return;
            }
            return;
        }
        zv1 zv1Var2 = this.a;
        r11 r11Var = zv1Var2.Ec;
        if (r11Var != null) {
            r11Var.a(true);
            zv1Var2.Ec = null;
        }
        if (yd2Var.getMessageObject() == null) {
            zv1Var2.Ec = null;
            fr1Var = null;
        } else {
            fr1Var = new fr1(zv1Var2, yd2Var.getMessageObject().i1(), yd2Var, b);
            zv1Var2.Ec = fr1Var;
        }
        i = ((e) this.a).currentAccount;
        a9b v = a9b.v(i, false);
        Objects.requireNonNull(fr1Var);
        ep1 ep1Var = new ep1(fr1Var, (byte) 10);
        Context context = LaunchActivity.L1;
        if (context == null) {
            context = a.b;
        }
        k0c F = a9b.F();
        if (messageObject == null || context == null) {
            cm7Var = null;
        } else {
            long E0 = fc7.E0(messageObject.k);
            int i1 = messageObject.i1();
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = pk7.u1(v.a).l1(E0);
            tL_inputInvoiceMessage.msg_id = i1;
            TLMethod_payments_getPaymentForm tLMethod_payments_getPaymentForm = new TLMethod_payments_getPaymentForm();
            JSONObject u = by0.u(F, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tLMethod_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
            }
            tLMethod_payments_getPaymentForm.invoice = tL_inputInvoiceMessage;
            cm7Var = new cm7(v, ConnectionsManager.getInstance(v.a).sendRequest(tLMethod_payments_getPaymentForm, new fv0((Object) v, (Object) messageObject, (Object) tL_inputInvoiceMessage, (Object) ep1Var, (byte) 24)), (byte) 24);
        }
        if (cm7Var != null) {
            fr1Var.b = cm7Var;
            fr1Var.d();
        }
    }

    @Override // rd2
    public final void a1() {
        zv1 zv1Var = this.a;
        zv1Var.h6();
        UndoView undoView = zv1Var.O3;
        if (undoView == null) {
            return;
        }
        undoView.j(47, zv1Var.m6, null);
    }

    @Override // rd2
    public final void a2(yd2 yd2Var) {
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject == null || messageObject.D != 27) {
            return;
        }
        messageObject.k6();
        messageObject.M1 = true;
        yd2Var.K1();
        yd2Var.requestLayout();
        this.a.E0.M(messageObject, false, false);
    }

    @Override // rd2
    public final boolean b() {
        org.telegram.ui.ActionBar.a aVar;
        org.telegram.ui.ActionBar.a aVar2;
        boolean z;
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) zv1Var).actionBar;
        if (aVar2.C() || zv1Var.a8()) {
            return false;
        }
        z = ((e) zv1Var).inPreviewMode;
        return !z;
    }

    @Override // rd2
    public final void b0(yd2 yd2Var, n68 n68Var) {
        TLRPC.Message message;
        if (yd2Var == null) {
            n68Var.run();
            return;
        }
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject == null || ((messageObject.x4() && !messageObject.i3()) || (message = messageObject.k) == null || message.rich_message == null)) {
            n68Var.run();
        } else {
            e eVar = this.a;
            eVar.getSendMessagesHelper().u(messageObject, messageObject.k.rich_message, null, eVar, true);
        }
    }

    @Override // rd2
    public final void b1(yd2 yd2Var) {
        zv1 zv1Var = this.a;
        if (!zv1Var.getMessagesController().j5()) {
            de deVar = new de(3, null, zv1Var.getParentActivity());
            deVar.r(200L);
            zv1Var.getMessagesController().R0(new rd(this, deVar, yd2Var, (byte) 11));
        } else {
            if (yd2Var.getMessageObject() != null) {
                yd2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            yd2Var.Z3();
        }
    }

    public final void c(TLRPC.User user) {
        SpannableStringBuilder spannableStringBuilder;
        zv1 zv1Var = this.a;
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null) {
            CharSequence fieldText = ps1Var.getFieldText();
            if (fieldText != null) {
                spannableStringBuilder = new SpannableStringBuilder(fieldText);
                if (fieldText.charAt(fieldText.length() - 1) != ' ') {
                    spannableStringBuilder.append((CharSequence) " ");
                }
            } else {
                spannableStringBuilder = new SpannableStringBuilder();
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != ' ') {
                spannableStringBuilder.append(' ');
            }
            String p = moc.p(user);
            if (p != null) {
                spannableStringBuilder.append((CharSequence) "@").append((CharSequence) p).append((CharSequence) " ");
            } else {
                SpannableString spannableString = new SpannableString(ho4.o(moc.k(user, false), " "));
                spannableString.setSpan(new flc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            zv1Var.b0.setFieldText(spannableStringBuilder);
            bm.h3(new su1(this, (byte) 7), 200L);
        }
    }

    @Override // rd2
    public final void c0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
        org.telegram.ui.ActionBar.a aVar;
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        boolean z = true;
        if (aVar.C() || zv1Var.a8()) {
            zv1Var.Qa(yd2Var, f, f2, true);
            return;
        }
        if (yd2Var != null && yd2Var.getMessageObject() != null && yd2Var.getMessageObject().A4()) {
            A1(yd2Var, 10);
            return;
        }
        if (!bf2.c0(zv1Var.e) && !zv1Var.i8()) {
            z = false;
        }
        l(user, z);
    }

    @Override // rd2
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        this.a.n6(yd2Var, reactionCount, z, f, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(yd2 yd2Var, TLObject tLObject) {
        TLRPC.Chat chat;
        boolean z;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        int i;
        k0c k0cVar;
        TLRPC.User currentUser = yd2Var.getCurrentUser();
        zv1 zv1Var = this.a;
        zv1Var.getUserConfig().f();
        if (!bm.G1(zv1Var.getParentActivity()) || (chat = zv1Var.e) == null || currentUser == null || bf2.V(chat)) {
            return;
        }
        boolean z4 = true;
        byte b = 0;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                z = false;
                b = 1;
            } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                z = channelParticipant.promoted_by == zv1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = channelParticipant.rank;
        } else {
            if (tLObject instanceof TLRPC.TL_chatChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = ((TLRPC.TL_chatChannelParticipant) tLObject).channelParticipant;
                if (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) {
                    z2 = false;
                    b = 1;
                } else if (channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) {
                    z2 = channelParticipant2.promoted_by == zv1Var.getUserConfig().e();
                } else {
                    z2 = false;
                    z4 = false;
                }
                str2 = channelParticipant2.rank;
                z3 = z2;
                boolean z5 = z4;
                boolean z6 = b;
                Activity parentActivity = zv1Var.getParentActivity();
                i = ((e) zv1Var).currentAccount;
                long j = -zv1Var.e.id;
                k0cVar = ((e) zv1Var).resourceProvider;
                gwb.b(parentActivity, i, j, currentUser, str2, z5, z6, z3, k0cVar);
            }
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                if (bf2.T(zv1Var.e)) {
                    TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                    zv1Var.getMessagesController();
                    tLMethod_channels_getParticipant.channel = pk7.i1(zv1Var.e);
                    tLMethod_channels_getParticipant.participant = zv1Var.getMessagesController().l1(currentUser.id);
                    zv1Var.getConnectionsManager().sendRequestTyped(tLMethod_channels_getParticipant, new tc(b), new xg2((Object) this, (Object) yd2Var, (byte) 6));
                    return;
                }
                return;
            }
            if (tLObject instanceof TLRPC.TL_chatParticipantCreator) {
                z = false;
                b = 1;
            } else if (tLObject instanceof TLRPC.TL_chatParticipantAdmin) {
                z = ((TLRPC.TL_chatParticipantAdmin) tLObject).inviter_id == zv1Var.getUserConfig().e();
            } else {
                z = false;
                z4 = false;
            }
            str = ((TLRPC.ChatParticipant) tLObject).rank;
        }
        z3 = z;
        str2 = str;
        boolean z52 = z4;
        boolean z62 = b;
        Activity parentActivity2 = zv1Var.getParentActivity();
        i = ((e) zv1Var).currentAccount;
        long j2 = -zv1Var.e.id;
        k0cVar = ((e) zv1Var).resourceProvider;
        gwb.b(parentActivity2, i, j2, currentUser, str2, z52, z62, z3, k0cVar);
    }

    @Override // rd2
    public final void d0(int i) {
        int i2;
        SpannableStringBuilder W2;
        int i3;
        byte b = 3;
        byte b2 = 2;
        byte b3 = 1;
        zv1 zv1Var = this.a;
        try {
            if (i == 0) {
                zv1Var.s5();
                lt1 lt1Var = zv1Var.P3;
                if (lt1Var != null) {
                    lt1Var.l(0L, 84, null, new su1(this, b3));
                    zv1Var.P3.performHapticFeedback(3, 2);
                    return;
                }
                return;
            }
            if (i == 1) {
                String x = wi6.x(zv1Var.getMessagesController().K3, true);
                if (zv1Var.getMessagesController().K3 > 0) {
                    i3 = ((e) zv1Var).currentAccount;
                    W2 = bm.W2(wi6.G(tfc.i(i3), "TranscriptionTrialLeftUntil", x));
                } else {
                    i2 = ((e) zv1Var).currentAccount;
                    W2 = bm.W2(wi6.G(tfc.i(i2), "TranscriptionTrialLeft", new Object[0]));
                }
                j41.b0(zv1Var).G(R.raw.transcribe, 6, W2).k(true);
                zv1Var.fragmentView.performHapticFeedback(3, 2);
                return;
            }
            if (i == 2 || i == 3) {
                String x2 = wi6.x(zv1Var.getMessagesController().K3, true);
                j41 b0 = j41.b0(zv1Var);
                SpannableStringBuilder append = new SpannableStringBuilder().append((CharSequence) bm.W2(wi6.G(zv1Var.getMessagesController().J3, "TranscriptionTrialEnd", new Object[0]))).append((CharSequence) " ").append(i == 2 ? bm.R2(wi6.M0(2131743445, null), -1, 0, new su1(this, b2), null) : zv1Var.getMessagesController().K3 <= 0 ? "" : bm.R2(wi6.a0(null, null, 2131743444, x2), -1, 0, new su1(this, b), null));
                b0.getClass();
                i31 i31Var = new i31(b0.X(), b0.c);
                i31Var.g(R.raw.transcribe, 36, 36, new String[0]);
                if (append != null) {
                    String charSequence = append.toString();
                    int i4 = 0;
                    for (int indexOf = charSequence.indexOf(10); indexOf >= 0 && indexOf < append.length(); indexOf = charSequence.indexOf(10, indexOf + 1)) {
                        if (i4 >= 6) {
                            append.replace(indexOf, indexOf + 1, (CharSequence) " ");
                        }
                        i4++;
                    }
                }
                i31Var.b.setText(append);
                i31Var.b.setSingleLine(false);
                i31Var.b.setMaxLines(6);
                b0.b(i31Var, 7000).k(true);
                cy0.E.a();
            }
        } catch (Exception unused) {
        }
    }

    public final void e(yd2 yd2Var, boolean z, boolean z2, boolean z3) {
        fc7 primaryMessageObject;
        int i;
        int i2;
        bs1 bs1Var;
        if (yd2Var == null || (primaryMessageObject = yd2Var.getPrimaryMessageObject()) == null) {
            return;
        }
        primaryMessageObject.M1 = true;
        zv1 zv1Var = this.a;
        yr1 yr1Var = zv1Var.B0;
        if (yr1Var != null && (bs1Var = zv1Var.D0) != null && bs1Var.y < 0) {
            for (int childCount = yr1Var.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = zv1Var.B0.getChildAt(childCount);
                zv1Var.B0.getClass();
                i = RecyclerView.U(childAt);
                if (i >= 0 && hae.d(childAt)) {
                    i2 = zv1Var.g7(childAt);
                    break;
                }
            }
        }
        i = -1;
        i2 = 0;
        if (z && i >= 0 && yd2Var.getCurrentMessagesGroup() == null) {
            bs1 bs1Var2 = zv1Var.D0;
            if (z3) {
                zv1Var.B0.getClass();
                bs1Var2.h1(RecyclerView.U(yd2Var), yd2Var.getTop() - ((int) zv1Var.T9), false);
            } else {
                bs1Var2.g1(i, i2);
            }
        }
        zv1Var.d1 = z2;
        zv1Var.ed(primaryMessageObject, false);
        zv1Var.d1 = false;
    }

    @Override // rd2
    public final boolean e0() {
        return this.a.h4 == 0;
    }

    @Override // rd2
    public final void e1(yd2 yd2Var) {
        int i;
        bh2 bh2Var;
        ac7 ac7Var;
        int i2;
        zv1 zv1Var = this.a;
        jc9 jc9Var = zv1Var.Ba;
        if (jc9Var != null) {
            HashMap hashMap = jc9Var.a;
            ic9 ic9Var = (ic9) hashMap.get(jc9.b(yd2Var));
            b41 b41Var = null;
            fc7 fc7Var = ic9Var != null ? ic9Var.F : null;
            ic9 ic9Var2 = (ic9) zv1Var.Ba.a.get(jc9.b(yd2Var));
            long j = (ic9Var2 == null || (i2 = ic9Var2.S) == -1) ? 0L : ic9Var2.x[i2].d;
            if (fc7Var != null && j != 0) {
                Activity parentActivity = zv1Var.getParentActivity();
                i = ((e) zv1Var).currentAccount;
                if (!dk.h(parentActivity, i, j, false)) {
                    ArrayList arrayList = (fc7Var.g1() == 0 || (ac7Var = (ac7) zv1Var.Q6.f(fc7Var.g1())) == null) ? null : ac7Var.d;
                    if (arrayList == null) {
                        arrayList = ho4.t(fc7Var);
                    }
                    boolean z = j == znc.h(znc.t0).n;
                    long j2 = j;
                    bh2 bh2Var2 = new bh2(this, arrayList, j2, (byte) 15);
                    if (z) {
                        bh2Var2.run();
                        bh2Var = null;
                    } else {
                        bh2Var = bh2Var2;
                    }
                    b41Var = j41.v(zv1Var.getParentActivity(), zv1Var, null, 1, j2, 1, zv1Var.getThemedColor(p0c.oj), zv1Var.getThemedColor(p0c.qj), 5000, false, bh2Var);
                    b41Var.k = true;
                    b41Var.k(b41Var.e instanceof m31);
                }
            }
            ic9 ic9Var3 = (ic9) hashMap.get(jc9.b(yd2Var));
            if (ic9Var3 != null) {
                if (b41Var == null) {
                    ic9Var3.S = -1;
                    ic9Var3.d();
                    return;
                }
                f31 f31Var = b41Var.e;
                if (!(f31Var instanceof i31)) {
                    ic9Var3.d();
                    return;
                }
                i31 i31Var = (i31) f31Var;
                ic9Var3.X = i31Var;
                i31Var.a.setVisibility(4);
                ViewTreeObserver viewTreeObserver = ic9Var3.X.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new z(ic9Var3, viewTreeObserver, (byte) 4));
            }
        }
    }

    @Override // rd2
    public final boolean e2(fc7 fc7Var) {
        return !this.a.s.containsKey(fc7Var);
    }

    public final boolean f() {
        zv1 zv1Var = this.a;
        if (moc.D(zv1Var.f)) {
            return true;
        }
        TLRPC.Chat chat = zv1Var.e;
        if (chat != null) {
            return !bf2.T(chat) || zv1Var.e.megagroup;
        }
        return false;
    }

    @Override // rd2
    public final CharacterStyle f0(yd2 yd2Var) {
        zv1 zv1Var;
        int i;
        if (yd2Var.getMessageObject() == null || (i = (zv1Var = this.a).Ac) == 0 || i != yd2Var.getMessageObject().i1() || zv1Var.Bc != 1) {
            return null;
        }
        return zv1Var.Cc;
    }

    @Override // rd2
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
        org.telegram.ui.ActionBar.a aVar;
        fc7 messageObject;
        if (chat == null) {
            return;
        }
        zv1 zv1Var = this.a;
        aVar = ((e) zv1Var).actionBar;
        if (aVar.C() || zv1Var.a8()) {
            zv1Var.Qa(yd2Var, f, f2, true);
            return;
        }
        if (z || !chat.signature_profiles || (messageObject = yd2Var.getMessageObject()) == null || fc7.E0(messageObject.k) == 1271266957) {
            g(yd2Var, chat, i, z);
        } else {
            zv1Var.Da(qi3.n(messageObject.k.from_id));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(yd2 yd2Var, TLRPC.Chat chat, int i, boolean z) {
        int i2;
        fr1 fr1Var;
        fr1 fr1Var2;
        ee4 ee4Var;
        zv1 zv1Var = this.a;
        TLRPC.Chat chat2 = zv1Var.e;
        if (chat2 != null) {
            long j = chat.id;
            long j2 = chat2.id;
            if (j == j2) {
                sr1 sr1Var = zv1Var.q1;
                if (sr1Var != null && i == 0) {
                    sr1Var.e(false, false);
                    return;
                } else {
                    if (yd2Var.getMessageObject() != null) {
                        zv1Var.k(i, yd2Var.getMessageObject().i1(), true, 0, false, 0);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            if (j == j2 && !zv1Var.i8()) {
                return;
            }
        } else {
            i2 = i;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        if (i2 != 0) {
            bundle.putInt("message_id", i2);
        }
        s02 s02Var = zv1Var.d4;
        if (s02Var != null) {
            fc7 messageObject = yd2Var.getMessageObject();
            TLRPC.MessageFwdHeader messageFwdHeader = (messageObject == null || messageObject.i1() <= 0) ? null : messageObject.k.fwd_from;
            if (messageFwdHeader != null) {
                TLRPC.Peer peer = messageFwdHeader.from_id;
                if ((peer instanceof TLRPC.TL_peerChannel) && peer.channel_id == chat.id) {
                    int currentAccount = s02Var.r.getCurrentAccount();
                    String str = s02Var.y;
                    long E0 = fc7.E0(messageObject.k);
                    int i1 = messageObject.i1();
                    long j3 = chat.id;
                    int i3 = messageFwdHeader.channel_post;
                    int g = be4.g(currentAccount);
                    long nextLong = Utilities.b.nextLong();
                    if (str.equals("saved")) {
                        ee4Var = null;
                    } else {
                        ee4Var = new ee4(-j3, 0L, i3, "open_channel", null, str, null, g, nextLong);
                        ee4Var.k = E0;
                        ee4Var.l = i1;
                    }
                    if (ee4Var != null) {
                        vj2 vj2Var = be4.h;
                        be beVar = new be(currentAccount, (Object) ee4Var, (byte) 25);
                        vj2Var.b = bundle;
                        vj2Var.c = beVar;
                    }
                }
            }
        }
        if (z) {
            r11 r11Var = zv1Var.Ec;
            if (r11Var != null) {
                r11Var.a(true);
                zv1Var.Ec = null;
            }
            if (yd2Var != null && yd2Var.getMessageObject() != null) {
                fr1Var2 = new fr1(zv1Var, yd2Var.getMessageObject().i1(), yd2Var, (byte) 0);
                zv1Var.Ec = fr1Var2;
                if (zv1Var.getMessagesController().C(bundle, zv1Var, yd2Var.getMessageObject(), fr1Var2)) {
                    return;
                }
                zv1 zv1Var2 = new zv1(bundle);
                if (fr1Var2 == null || i2 == 0) {
                    zv1Var.presentFragment(zv1Var2);
                    return;
                }
                fr1 fr1Var3 = fr1Var2;
                bm.h3(new ef7((Object) this, (Object) fr1Var3, (Object) chat, i2, (Object) zv1Var2, (byte) 9), 5000L);
                fr1Var3.d();
                return;
            }
            fr1Var = null;
            zv1Var.Ec = null;
        } else {
            fr1Var = null;
        }
        fr1Var2 = fr1Var;
        if (zv1Var.getMessagesController().C(bundle, zv1Var, yd2Var.getMessageObject(), fr1Var2)) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x010b, code lost:
    
        if (r1.noforwards == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0117, code lost:
    
        if (bf2.t0(r1) != false) goto L82;
     */
    @Override // rd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(yd2 yd2Var) {
        TLRPC.Message message;
        TLRPC.MessageReplyHeader messageReplyHeader;
        int i;
        TLRPC.MessageFwdHeader messageFwdHeader;
        int i2;
        TLRPC.Message message2;
        int i3;
        TLRPC.Peer peer;
        ac7 ac7Var;
        int i4;
        zv1 zv1Var = this.a;
        if (zv1Var.getParentActivity() == null) {
            return;
        }
        kec kecVar = zv1Var.h2;
        boolean z = true;
        if (kecVar != null && zv1Var.t4 == 0 && (yd2Var.o6 || yd2Var.p6)) {
            kecVar.k(yd2Var.getMessageObject().c2(), true);
            return;
        }
        if (zv1Var.getMessagesController().y2()) {
            i4 = ((e) zv1Var).currentAccount;
            i5.b(i4);
            return;
        }
        ps1 ps1Var = zv1Var.b0;
        if (ps1Var != null) {
            ps1Var.V();
        }
        fc7 messageObject = yd2Var.getMessageObject();
        int i5 = zv1Var.h4;
        if (i5 == 2) {
            zv1Var.r9.D(messageObject.i1());
            zv1Var.finishFragment();
            return;
        }
        if (i5 == 3 || ((i5 == 7 && zv1Var.e4 == 2) || !((!moc.B(zv1Var.f) && !moc.D(zv1Var.f)) || (messageFwdHeader = messageObject.k.fwd_from) == null || messageFwdHeader.saved_from_peer == null))) {
            if (moc.B(zv1Var.f) && (messageReplyHeader = (message = messageObject.k).reply_to) != null && (i = messageReplyHeader.reply_to_top_id) != 0) {
                zv1Var.oa(messageReplyHeader.reply_to_peer_id.channel_id, null, i, 0L, -1, message.fwd_from.saved_from_msg_id, messageObject);
                return;
            } else if (zv1Var.h4 == 7 && zv1Var.e4 == 2) {
                zv1Var.ta(messageObject);
                return;
            } else {
                zv1Var.ua(messageObject);
                return;
            }
        }
        ArrayList arrayList = (messageObject.g1() == 0 || (ac7Var = (ac7) zv1Var.Q6.f(messageObject.g1())) == null) ? null : ac7Var.d;
        if (arrayList == null) {
            arrayList = ho4.t(messageObject);
        }
        if (zv1Var.getMessagesController().n5()) {
            int i6 = messageObject.K1;
            if (!messageObject.A4() && (((message2 = messageObject.k) == null || !message2.noforwards) && (i3 = messageObject.D) != 17 && i3 != 12)) {
                long E0 = fc7.E0(message2);
                TLRPC.Chat M0 = pk7.u1(i6).M0(Long.valueOf(-E0));
                if (M0 == null || !M0.noforwards) {
                    if (E0 >= 0 || !bf2.V(M0)) {
                        TLRPC.MessageFwdHeader messageFwdHeader2 = messageObject.k.fwd_from;
                        if (messageFwdHeader2 != null && (peer = messageFwdHeader2.from_id) != null && (messageFwdHeader2.flags & 4) != 0) {
                            long n = qi3.n(peer);
                            TLRPC.Chat M02 = pk7.u1(i6).M0(Long.valueOf(-n));
                            if (n < 0) {
                                if (M02 != null) {
                                }
                                if (bf2.V(M02)) {
                                }
                            }
                        }
                    }
                    boolean z2 = z;
                    zv1Var.showDialog(new dv1(this, zv1Var.getParentActivity(), zv1Var, arrayList, bf2.T(zv1Var.e), z2, zv1Var.Ia, z2, messageObject));
                    Activity parentActivity = zv1Var.getParentActivity();
                    i2 = ((e) zv1Var).classGuid;
                    bm.k3(parentActivity, i2);
                    zv1Var.fragmentView.requestLayout();
                }
            }
        }
        z = false;
        boolean z22 = z;
        zv1Var.showDialog(new dv1(this, zv1Var.getParentActivity(), zv1Var, arrayList, bf2.T(zv1Var.e), z22, zv1Var.Ia, z22, messageObject));
        Activity parentActivity2 = zv1Var.getParentActivity();
        i2 = ((e) zv1Var).classGuid;
        bm.k3(parentActivity2, i2);
        zv1Var.fragmentView.requestLayout();
    }

    @Override // rd2
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        zv1 zv1Var = this.a;
        zv1Var.getSendMessagesHelper().m0(true, yd2Var.getMessageObject(), keyboardInlineButton, null, null, zv1Var);
    }

    public final void h(yd2 yd2Var, TLRPC.User user) {
        if (user != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", user.id);
            e eVar = this.a;
            if (eVar.getMessagesController().C(bundle, eVar, yd2Var.getMessageObject(), null)) {
                eVar.presentFragment(new zv1(bundle));
            }
        }
    }

    @Override // rd2
    public final boolean h0() {
        boolean z;
        zv1 zv1Var = this.a;
        if (zv1Var.a8()) {
            return false;
        }
        z = ((e) zv1Var).inPreviewMode;
        return !z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // rd2
    public final boolean h2(yd2 yd2Var, final TLRPC.User user) {
        char c;
        int i;
        hd0 b;
        int i2;
        ts1 ts1Var;
        ss1 ss1Var;
        final byte b2 = 0;
        if (!f()) {
            return false;
        }
        zv1 zv1Var = this.a;
        final byte b3 = 1;
        ?? r2 = (zv1Var.e == null || ((ts1Var = zv1Var.e1) != null && ts1Var.getVisibility() == 0) || ((ss1Var = zv1Var.U) != null && ss1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat = zv1Var.e;
        ?? r4 = (chat == null || !(zv1Var.t4 == 0 || zv1Var.y4) || (bf2.T(chat) && !zv1Var.e.megagroup)) ? 0 : 1;
        nd0[] nd0VarArr = new nd0[r2 + 2 + r4];
        nd0VarArr[0] = nd0.d;
        nd0VarArr[1] = nd0.h;
        final byte b4 = 2;
        if (r2 != 0) {
            nd0VarArr[2] = nd0.n;
            c = 3;
        } else {
            c = 2;
        }
        if (r4 != 0) {
            nd0VarArr[c] = nd0.r;
        }
        TLRPC.UserFull a2 = zv1Var.getMessagesController().a2(user.id);
        if (a2 != null) {
            b = hd0.c(user, a2, nd0VarArr);
            if (!sl4.i(b)) {
                i2 = ((e) zv1Var).classGuid;
                b = hd0.b(user, i2, nd0VarArr);
            }
        } else {
            i = ((e) zv1Var).classGuid;
            b = hd0.b(user, i, nd0VarArr);
        }
        if (sl4.i(b)) {
            sl4.t().I((ViewGroup) zv1Var.fragmentView, zv1Var.Ia, b, new cf((Object) this, (Object) yd2Var, (Object) user, (byte) 15));
            return true;
        }
        g16 K = g16.K(zv1Var, yd2Var);
        K.b(R.drawable.msg_openprofile, wi6.M0(2131747379, null), new Runnable(this) { // from class: xu1
            public final /* synthetic */ jv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b2;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b5) {
                    case 0:
                        jv1Var.l(user2, false);
                        break;
                    case 1:
                        jv1Var.c(user2);
                        break;
                    default:
                        jv1Var.a.Ba(user2);
                        break;
                }
            }
        }, false);
        K.b(R.drawable.msg_discussion, wi6.M0(2131745185, null), new op1(this, yd2Var, user, (byte) 4), false);
        K.l(R.drawable.msg_mention, wi6.M0(2131748278, null), new Runnable(this) { // from class: xu1
            public final /* synthetic */ jv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b3;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b5) {
                    case 0:
                        jv1Var.l(user2, false);
                        break;
                    case 1:
                        jv1Var.c(user2);
                        break;
                    default:
                        jv1Var.a.Ba(user2);
                        break;
                }
            }
        }, r2);
        K.l(R.drawable.msg_search, wi6.M0(2131753744, null), new Runnable(this) { // from class: xu1
            public final /* synthetic */ jv1 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                TLRPC.User user2 = user;
                jv1 jv1Var = this.b;
                switch (b5) {
                    case 0:
                        jv1Var.l(user2, false);
                        break;
                    case 1:
                        jv1Var.c(user2);
                        break;
                    default:
                        jv1Var.a.Ba(user2);
                        break;
                }
            }
        }, r4);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -bm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // rd2
    public final boolean i() {
        return false;
    }

    @Override // rd2
    public final void i0(fc7 fc7Var) {
        if (fc7.V4(fc7Var.k)) {
            this.a.Db(fc7Var, true);
        }
    }

    public final void j(TLRPC.Chat chat) {
        if (chat != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", chat.id);
            bundle.putBoolean("expandPhoto", false);
            this.a.presentFragment(new ProfileActivity(bundle, null));
        }
    }

    @Override // rd2
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
        fc7 messageObject = yd2Var.getMessageObject();
        if (messageObject != null) {
            int a = at8.a(messageObject);
            boolean a2 = q7e.a(a, 7);
            zv1 zv1Var = this.a;
            if (a2) {
                j41.b0(zv1Var).Q(R.raw.e_hand_2, 36, at8.b(a, messageObject)).j();
                return;
            }
            if (i < 0 && !arrayList.isEmpty()) {
                zv1Var.getSendMessagesHelper().v0(messageObject, arrayList, null);
                yd2Var.Z(true);
                return;
            }
            if (zv1Var.getParentActivity() != null) {
                if (zv1Var.D2 == null) {
                    int indexOfChild = zv1Var.n1.indexOfChild(zv1Var.V);
                    if (indexOfChild == -1) {
                        return;
                    }
                    in5 w4 = zv1Var.w4(250.0f, 3, indexOfChild + 1, false);
                    zv1Var.D2 = w4;
                    w4.v0 = 0.0f;
                }
                if (arrayList.isEmpty() && i < 0) {
                    ArrayList<wd2> pollButtons = yd2Var.getPollButtons();
                    int size = pollButtons.size();
                    int i4 = 0;
                    float f = 0.0f;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        wd2 wd2Var = pollButtons.get(i4);
                        float y = ((yd2Var.getY() + wd2Var.b) - bm.M(4.0f)) - zv1Var.T9;
                        zv1Var.G2 = bm.M(13.3f) + wd2Var.a;
                        int k = xr1.k(6.0f, wd2Var.b, i3);
                        zv1Var.H2 = k;
                        if (y > 0.0f) {
                            i2 = zv1Var.G2;
                            i3 = k;
                            f = 0.0f;
                            break;
                        }
                        i4++;
                        f = y;
                    }
                    if (f != 0.0f) {
                        zv1Var.B0.C0(0, (int) f, null);
                        zv1Var.F2 = yd2Var;
                        return;
                    }
                }
                zv1Var.sc(yd2Var, i, i2, i3);
            }
        }
    }

    @Override // rd2
    public final boolean j2(yd2 yd2Var) {
        fc7 messageObject = yd2Var == null ? null : yd2Var.getMessageObject();
        if (messageObject == null || messageObject.k == null) {
            return false;
        }
        zv1 zv1Var = this.a;
        return (zv1Var.h4 == 1 || zv1Var.X7() || messageObject.k.noforwards || messageObject.D == 29) ? false : true;
    }

    @Override // rd2
    public final void k() {
        a.t();
        boolean z = l21.a;
        a.q();
        s11.u(this.a.getParentActivity(), l21.g);
    }

    @Override // rd2
    public final void k0(String str) {
        zv1 zv1Var = this.a;
        ts1 ts1Var = zv1Var.e1;
        if (ts1Var == null || ts1Var.getVisibility() != 0) {
            ss1 ss1Var = zv1Var.U;
            if ((ss1Var == null || ss1Var.getVisibility() != 0) && zv1Var.b0 != null && str != null && str.length() > 0) {
                zv1Var.b0.setFieldText("@" + str + " ");
                zv1Var.b0.o1();
            }
        }
    }

    public final void l(TLRPC.User user, boolean z) {
        int i;
        int i2;
        int i3;
        if (user != null) {
            long j = user.id;
            if (j != 489000) {
                TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                int i4 = 0;
                if (userProfilePhoto == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
                    z = false;
                }
                zv1 zv1Var = this.a;
                TLRPC.User user2 = zv1Var.f;
                if (user2 != null && user2.id == j && zv1Var.h4 == 0 && zv1Var.q1 != null) {
                    i3 = ((e) zv1Var).currentAccount;
                    if (vs0.f0(i3, user.id) != null) {
                        zv1Var.q1.e(false, false);
                        return;
                    }
                } else if (user.bot) {
                    i = ((e) zv1Var).currentAccount;
                    vs0 f0 = vs0.f0(i, user.id);
                    if (f0 != null) {
                        zv1Var.presentFragment(f0);
                        return;
                    }
                }
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", user.id);
                bundle.putBoolean("expandPhoto", z);
                ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                TLRPC.User user3 = zv1Var.f;
                if (user3 != null && user3.id == user.id) {
                    i4 = 1;
                }
                profileActivity.L3(i4);
                Activity parentActivity = zv1Var.getParentActivity();
                i2 = ((e) zv1Var).classGuid;
                bm.k3(parentActivity, i2);
                zv1Var.presentFragment(profileActivity);
            }
        }
    }

    @Override // rd2
    public final void l0(yd2 yd2Var, int i) {
        boolean z = yd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveaway;
        zv1 zv1Var = this.a;
        if (z) {
            long j = -((TLRPC.TL_messageMediaGiveaway) yd2Var.getMessageObject().k.media).channels.get(i).longValue();
            if (zv1Var.m6 != j) {
                zv1Var.presentFragment(zv1.fa(j));
            } else {
                zv1Var.q1.e(false, false);
            }
        }
        if (yd2Var.getMessageObject().k.media instanceof TLRPC.TL_messageMediaGiveawayResults) {
            zv1Var.presentFragment(ProfileActivity.d3(((TLRPC.TL_messageMediaGiveawayResults) yd2Var.getMessageObject().k.media).winners.get(i).longValue()));
        }
    }

    @Override // rd2
    public final void n0(yd2 yd2Var) {
        fc7 messageObject = yd2Var.getMessageObject();
        TLRPC.MessageFwdHeader messageFwdHeader = messageObject.k.fwd_from;
        if (messageFwdHeader == null || TextUtils.isEmpty(messageFwdHeader.psa_type)) {
            return;
        }
        String N0 = wi6.N0("PsaMessageInfo_" + messageObject.k.fwd_from.psa_type);
        if (TextUtils.isEmpty(N0)) {
            N0 = wi6.M0(2131746186, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
        fc7.d(spannableStringBuilder, false);
        ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
        zv1 zv1Var = this.a;
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.e;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                if ((((xb7) arrayList.get(i)).l & 1) != 0) {
                    fc7 fc7Var = (fc7) currentMessagesGroup.d.get(i);
                    if (fc7Var != messageObject) {
                        int childCount = zv1Var.B0.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View childAt = zv1Var.B0.getChildAt(i2);
                            if (childAt instanceof yd2) {
                                yd2 yd2Var2 = (yd2) childAt;
                                if (fc7Var.U(yd2Var2.getMessageObject())) {
                                    yd2Var = yd2Var2;
                                }
                            }
                        }
                        messageObject = fc7Var;
                    }
                } else {
                    i++;
                }
            }
        }
        zv1Var.nc(messageObject, spannableStringBuilder, 1);
        yd2Var.Y3(1, false, true);
    }

    @Override // rd2
    public final void o(yd2 yd2Var) {
        zv1 zv1Var = this.a;
        zv1Var.getNotificationCenter().k(xw7.t3, Long.valueOf(zv1Var.m6), yd2Var);
    }

    @Override // rd2
    public final void o1(yd2 yd2Var, float f, float f2) {
        ic9 ic9Var;
        jc9 jc9Var = this.a.Ba;
        if (jc9Var == null || (ic9Var = (ic9) jc9Var.a.get(jc9.b(yd2Var))) == null) {
            return;
        }
        fc9[] fc9VarArr = ic9Var.x;
        RectF rectF = ic9Var.r;
        if (ic9Var.N) {
            float f3 = (f - rectF.left) + ic9Var.V;
            float f4 = (f2 - rectF.top) + ic9Var.W;
            int b = (((float) (-bm.M(37.0f))) >= f4 || f4 >= rectF.height()) ? -1 : u7f.b((int) Math.floor((f3 - (bm.M(9.0f) - (bm.M(11.0f) / 2.0f))) / bm.M(53.0f)), 0, fc9VarArr.length - 1);
            if (ic9Var.S != b) {
                ic9Var.a.performHapticFeedback(3, 1);
                ic9Var.S = b;
                int i = 0;
                while (i < fc9VarArr.length) {
                    fc9 fc9Var = fc9VarArr[i];
                    boolean z = b == i;
                    if (fc9Var.p != z) {
                        ValueAnimator valueAnimator = fc9Var.n;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        fc9Var.p = z;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(fc9Var.o, z ? 1.0f : 0.0f);
                        fc9Var.n = ofFloat;
                        ofFloat.setDuration(180L);
                        fc9Var.n.addUpdateListener(fc9Var);
                        fc9Var.n.setInterpolator(hc9.a);
                        fc9Var.n.start();
                    }
                    fc9 fc9Var2 = fc9VarArr[i];
                    boolean z2 = b == i || b == -1;
                    if (fc9Var2.m != z2) {
                        ValueAnimator valueAnimator2 = fc9Var2.k;
                        if (valueAnimator2 != null) {
                            valueAnimator2.cancel();
                        }
                        fc9Var2.m = z2;
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(fc9Var2.l, z2 ? 1.0f : 0.0f);
                        fc9Var2.k = ofFloat2;
                        ofFloat2.setDuration(180L);
                        fc9Var2.k.addUpdateListener(fc9Var2);
                        fc9Var2.k.setInterpolator(hc9.a);
                        fc9Var2.k.start();
                    }
                    i++;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    @Override // rd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p0(yd2 yd2Var, boolean z) {
        fc7 messageObject;
        ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
        if (currentMessagesGroup != null) {
            ArrayList arrayList = currentMessagesGroup.d;
            if (!arrayList.isEmpty()) {
                messageObject = (fc7) arrayList.get(0);
                if (messageObject != null) {
                    zv1 zv1Var = this.a;
                    boolean z2 = !zv1Var.td && messageObject.i1() == zv1Var.sd;
                    if (!z) {
                        return z2;
                    }
                    if (z2 && System.currentTimeMillis() - zv1Var.ud > 1000) {
                        return true;
                    }
                }
                return false;
            }
        }
        messageObject = yd2Var.getMessageObject();
        if (messageObject != null) {
        }
        return false;
    }

    @Override // rd2
    public final void p1(yd2 yd2Var) {
        kr8 kr8Var = this.a.Qd;
        if (kr8Var == null || kr8Var.n != yd2Var) {
            return;
        }
        kr8Var.x.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rd2
    public final void p2(yd2 yd2Var, float f, float f2) {
        fc7 messageObject = yd2Var.getMessageObject();
        int i = messageObject.D;
        zv1 zv1Var = this.a;
        if (i != 16) {
            zv1Var.X5(yd2Var, true, false, f, f2, messageObject.S3(), false, false);
            return;
        }
        TLRPC.MessageAction messageAction = messageObject.k.action;
        int i2 = 0;
        if (!(messageAction instanceof TLRPC.TL_messageActionConferenceCall)) {
            TLRPC.User user = zv1Var.f;
            if (user != null) {
                boolean T4 = messageObject.T4();
                TLRPC.UserFull userFull = zv1Var.v8;
                if (userFull != null && userFull.video_calls_available) {
                    i2 = 1;
                }
                syc.m(user, T4, i2, zv1Var.getParentActivity(), zv1Var.getMessagesController().a2(zv1Var.f.id), zv1Var.getAccountInstance());
                return;
            }
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(zv1Var.a()));
        ArrayList<TLRPC.Peer> arrayList = ((TLRPC.TL_messageActionConferenceCall) messageAction).other_participants;
        int size = arrayList.size();
        while (i2 < size) {
            TLRPC.Peer peer = arrayList.get(i2);
            i2++;
            hashSet.add(Long.valueOf(qi3.n(peer)));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = messageObject.i1();
        de deVar = new de(3, null, zv1Var.getParentActivity());
        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
        tLMethod_phone_getGroupCall.call = tL_inputGroupCallInviteMessage;
        tLMethod_phone_getGroupCall.limit = zv1Var.getMessagesController().n4.L3.f();
        deVar.setOnCancelListener(new lu0(this, zv1Var.getConnectionsManager().sendRequest(tLMethod_phone_getGroupCall, new po0((Object) this, (Object) deVar, (Object) hashSet, (Object) tL_inputGroupCallInviteMessage, (Object) messageObject, (byte) 5)), (byte) 2));
        deVar.r(600L);
    }

    @Override // rd2
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        zv1 zv1Var = this.a;
        if (zv1Var.Z7()) {
            return;
        }
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrl.class);
        TL_keyboard.TL_inlineButtonTypeCopy tL_inlineButtonTypeCopy = (TL_keyboard.TL_inlineButtonTypeCopy) rtb.a(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCopy.class);
        if (zv1Var.getParentActivity() != null) {
            if (zv1Var.e1.getVisibility() != 0 || tL_inlineButtonTypeUrl != null || tL_inlineButtonTypeCopy != null || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeCallback.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeGame.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeBuy.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || rtb.c(keyboardButtonProto, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                if (tL_inlineButtonTypeCopy == null) {
                    if (tL_inlineButtonTypeUrl != null) {
                        zv1Var.na(null, tL_inlineButtonTypeUrl.url, true, yd2Var, yd2Var.getMessageObject());
                        try {
                            yd2Var.performHapticFeedback(0, 1);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                String str = tL_inlineButtonTypeCopy.copy_text;
                ry0 ry0Var = new ry0(1, (k0c) zv1Var.Ia, (Context) zv1Var.getParentActivity(), false);
                ry0Var.F();
                ry0Var.O = str;
                ry0Var.P = false;
                ry0Var.Q = true;
                CharSequence[] charSequenceArr = {wi6.M0(2131751723, null)};
                ii iiVar = new ii((Object) zv1Var, (Object) str, (byte) 3);
                ry0Var.L = charSequenceArr;
                ry0Var.K = iiVar;
                zv1Var.showDialog(ry0Var);
            }
        }
    }

    @Override // rd2
    public final boolean q1() {
        zv1 zv1Var = this.a;
        return zv1Var.n1.getMeasuredWidth() > zv1Var.n1.getMeasuredHeight();
    }

    @Override // rd2
    public final void q2() {
        this.a.N7();
    }

    @Override // rd2
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
        int i2;
        TLRPC.Document document;
        int i3;
        TLRPC.PollResults pollResults;
        TLRPC.MessageMedia messageMedia2;
        TLRPC.Document document2;
        int i4;
        TLRPC.Document document3;
        int i5;
        int i6;
        int i7;
        long j;
        long j2;
        long j3;
        int i8;
        k0c k0cVar;
        k0c k0cVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        fc7 messageObject = yd2Var.getMessageObject();
        TLRPC.MessageMedia q1 = fc7.q1(messageObject);
        if (messageMedia == null || messageObject == null || !(q1 instanceof TLRPC.TL_messageMediaPoll)) {
            return;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) q1;
        TLRPC.WebPage webPage = messageMedia.webpage;
        if (webPage != null) {
            D1(yd2Var, webPage, webPage.url, messageMedia.safe);
            return;
        }
        TLRPC.GeoPoint geoPoint = messageMedia.geo;
        zv1 zv1Var = this.a;
        if (geoPoint != null) {
            if (bm.L1(zv1Var)) {
                gv1 gv1Var = new gv1(3);
                k0cVar2 = ((e) zv1Var).resourceProvider;
                gv1Var.setResourceProvider(k0cVar2);
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.local_id = -1;
                tL_message.peer_id = zv1Var.getMessagesController().A1(zv1Var.a());
                TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
                tL_messageMediaGeo.geo = messageMedia.geo;
                String str = messageMedia.address;
                if (str == null) {
                    str = (pollAnswer == null || (tL_textWithEntities = pollAnswer.text) == null) ? "" : tL_textWithEntities.text;
                }
                tL_messageMediaGeo.address = str;
                tL_message.media = tL_messageMediaGeo;
                gv1Var.V0 = false;
                gv1Var.H0(new fc7(znc.t0, tL_message, false, false));
                zv1Var.presentFragment(gv1Var);
                return;
            }
            return;
        }
        if (fc7.T2(messageMedia.document)) {
            fz2.e().m(zv1Var.getParentActivity());
            fz2.e().l(new hv1(this, tL_messageMediaPoll, pollAnswer, yd2Var));
            fz2 e = fz2.e();
            TLRPC.Document document4 = messageMedia.document;
            int i9 = fc7.N2(document4) ? 2 : 0;
            fc7 messageObject2 = yd2Var.getMessageObject();
            k0cVar = ((e) zv1Var).resourceProvider;
            e.j(document4, null, "", null, null, i9, false, messageObject2, k0cVar, xw7.d3);
            return;
        }
        if (fc7.T3(messageMedia.document)) {
            fc7 fc7Var = MediaController.y().v0;
            if (MediaController.y().H(messageObject) && fc7Var != null) {
                if (fc7Var.m0 == (i == -3)) {
                    if (MediaController.y().G()) {
                        MediaController.y().Q(fc7Var);
                        return;
                    } else {
                        MediaController.y().P(fc7Var, true);
                        return;
                    }
                }
            }
            TLRPC.Message message = messageObject.k;
            TLRPC.TL_message N5 = zv1.N5(message);
            N5.media = messageMedia;
            N5.attachPath = vr8.c(i, message);
            ArrayList arrayList = new ArrayList();
            i8 = ((e) zv1Var).currentAccount;
            fc7 fc7Var2 = new fc7(i8, N5, false, true);
            fc7Var2.m0 = i == -3;
            arrayList.add(fc7Var2);
            if (MediaController.y().H(messageObject)) {
                MediaController.y().l(false, true, false, false);
            }
            MediaController.y().m0(arrayList, fc7Var2, 0L, true, null, 0L);
            return;
        }
        TLRPC.Document document5 = messageMedia.document;
        if (document5 != null && !fc7.U4(document5)) {
            i6 = ((e) zv1Var).currentAccount;
            TLRPC.Document document6 = messageMedia.document;
            wg4 wg4Var = new wg4(i6, messageObject, document6, vr8.c(i, messageObject.k));
            if (wg4Var.g) {
                uf4.I(i6).g(document6);
                wg4Var.a();
                yd2Var.Y();
                return;
            }
            if (!wg4Var.f) {
                uf4.I(i6).a0(document6, messageObject, 2, 0);
                wg4Var.a();
                yd2Var.Y();
                return;
            }
            TLRPC.Message message2 = messageObject.k;
            TLRPC.TL_message N52 = zv1.N5(message2);
            N52.media = messageMedia;
            N52.attachPath = vr8.c(i, message2);
            i7 = ((e) zv1Var).currentAccount;
            iv1 iv1Var = new iv1(i7, N52, false, true);
            if (!fc7.y(messageMedia.document)) {
                try {
                    bm.v2(iv1Var, zv1Var.getParentActivity(), zv1Var.Ia, false);
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    zv1Var.E4(iv1Var);
                    return;
                }
            }
            PhotoViewer.s0().U1(null, zv1Var, zv1Var.Ia);
            PhotoViewer s0 = PhotoViewer.s0();
            if (iv1Var.D != 0) {
                j = zv1Var.m6;
                j2 = zv1Var.e7;
                j3 = zv1Var.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            s0.m1(iv1Var, zv1Var, j, j2, j3, zv1Var.kb);
            return;
        }
        TLRPC.Message message3 = messageObject.k;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        TLRPC.MessageMedia messageMedia3 = tL_messageMediaPoll.attached_media;
        if (messageMedia3 != null && messageMedia3.geo == null && ((document3 = messageMedia3.document) == null || fc7.U4(document3))) {
            i2 = messageMedia3 == messageMedia ? arrayList3.size() : -1;
            TLRPC.TL_message N53 = zv1.N5(message3);
            N53.media = messageMedia3;
            N53.attachPath = vr8.c(-2, message3);
            i5 = ((e) zv1Var).currentAccount;
            arrayList3.add(new zu1(i5, N53, false, true));
            arrayList2.add(-2);
        } else {
            i2 = -1;
        }
        if (messageObject.L0 && (pollResults = tL_messageMediaPoll.results) != null && (messageMedia2 = pollResults.solution_media) != null && messageMedia2.geo == null && ((document2 = messageMedia2.document) == null || fc7.U4(document2))) {
            if (messageMedia2 == messageMedia) {
                i2 = arrayList3.size();
            }
            TLRPC.TL_message N54 = zv1.N5(message3);
            N54.media = messageMedia2;
            N54.attachPath = vr8.c(-3, message3);
            TLRPC.PollResults pollResults2 = tL_messageMediaPoll.results;
            N54.message = pollResults2.solution;
            N54.entities = pollResults2.solution_entities;
            i4 = ((e) zv1Var).currentAccount;
            arrayList3.add(new av1(i4, N54, false, true));
            arrayList2.add(-3);
        }
        c6c.b(tL_messageMediaPoll.poll, zv1Var.getUserConfig().e());
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        ArrayList<TLRPC.PollAnswer> arrayList4 = poll.shuffled_answers;
        if (arrayList4 == null) {
            arrayList4 = poll.answers;
        }
        int i10 = i2;
        for (int i11 = 0; i11 < arrayList4.size(); i11++) {
            TLRPC.PollAnswer pollAnswer2 = arrayList4.get(i11);
            TLRPC.MessageMedia messageMedia4 = pollAnswer2.media;
            if (messageMedia4 != null && messageMedia4.geo == null && ((document = messageMedia4.document) == null || fc7.U4(document))) {
                if (pollAnswer2.unshuffled_index == i) {
                    i10 = arrayList3.size();
                }
                TLRPC.TL_message N55 = zv1.N5(message3);
                N55.media = messageMedia4;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = pollAnswer2.text;
                N55.message = tL_textWithEntities2.text;
                N55.entities = tL_textWithEntities2.entities;
                N55.attachPath = vr8.c(pollAnswer2.unshuffled_index, message3);
                i3 = ((e) zv1Var).currentAccount;
                arrayList3.add(new bv1(i3, N55, false, true));
                arrayList2.add(Integer.valueOf(pollAnswer2.unshuffled_index));
            }
        }
        if (i10 <= -1 || arrayList3.isEmpty()) {
            return;
        }
        messageObject.s0 = arrayList2;
        PhotoViewer.s0().U1(null, zv1Var, zv1Var.Ia);
        PhotoViewer.s0().o1(arrayList3, i10, zv1Var.a(), 0L, 0L, zv1Var.lb);
    }

    @Override // rd2
    public final boolean r1(fc7 fc7Var) {
        iu1 iu1Var;
        zv1 zv1Var = this.a;
        if (zv1Var.Kb != 0 && fc7Var.i1() == zv1Var.Kb && fc7.E0(fc7Var.k) == zv1Var.m6 && zv1Var.h4 == 0) {
            return true;
        }
        return (fc7.E0(fc7Var.k) == 1271266957 || ((iu1Var = zv1Var.E0) != null && iu1Var.O)) && zv1Var.h4 != 7;
    }

    @Override // rd2
    public final void r2(yd2 yd2Var) {
        zv1 zv1Var = this.a;
        zv1Var.bb.k(yd2Var, zv1Var, true);
        zv1Var.B0.P0(false);
    }

    @Override // rd2
    public final void s0(yd2 yd2Var, int i, int i2) {
        fc7 messageObject;
        TLRPC.TL_factCheck V0;
        String str;
        zv1 zv1Var = this.a;
        in5 in5Var = zv1Var.Q1;
        if (in5Var != null) {
            in5Var.f(true);
        }
        if (zv1Var.getParentActivity() == null || (messageObject = yd2Var.getMessageObject()) == null || (V0 = messageObject.V0()) == null || V0.country == null) {
            return;
        }
        try {
            str = new Locale("", V0.country).getDisplayCountry(wi6.D0().y);
        } catch (Exception e) {
            zf4.g(e, true);
            str = V0.country;
        }
        in5 in5Var2 = new in5(zv1Var.getParentActivity(), 3);
        in5Var2.q(true);
        in5Var2.L = Layout.Alignment.ALIGN_NORMAL;
        in5Var2.d = -1L;
        in5Var2.U = true;
        in5Var2.e = true;
        in5Var2.r(12.0f);
        zv1Var.Q1 = in5Var2;
        in5Var2.r0 = new ek1(this, in5Var2, (byte) 21);
        in5Var2.u(bm.W2(wi6.a0(null, null, 2131750804, str)));
        zv1Var.Q1.l(zv1Var.M);
        zv1Var.n1.addView(zv1Var.Q1, o6f.d(-1, 520.0f, 55, 16.0f, 0.0f, 16.0f, 0.0f));
        zv1Var.n1.post(new cr1((Object) this, (Object) yd2Var, i2, i, (byte) 2));
    }

    @Override // rd2
    public final boolean s1(yd2 yd2Var, int i) {
        zv1 zv1Var = this.a;
        return zv1Var.Ac != 0 && yd2Var.getMessageObject() != null && zv1Var.Ac == yd2Var.getMessageObject().i1() && zv1Var.Bc == i;
    }

    @Override // rd2
    public final void t() {
        this.a.Gc();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rd2
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        hd0 hd0Var;
        int i6;
        int i7;
        ts1 ts1Var;
        ss1 ss1Var;
        if (!f()) {
            return false;
        }
        boolean isEmpty = TextUtils.isEmpty(bf2.K(chat, false));
        zv1 zv1Var = this.a;
        byte b = 1;
        int i8 = (isEmpty || zv1Var.e == null || ((ts1Var = zv1Var.e1) != null && ts1Var.getVisibility() == 0) || ((ss1Var = zv1Var.U) != null && ss1Var.getVisibility() == 0)) ? 0 : 1;
        TLRPC.Chat chat2 = zv1Var.e;
        int i9 = (chat2 == null || !(zv1Var.t4 == 0 || zv1Var.y4) || (bf2.T(chat2) && !zv1Var.e.megagroup)) ? 0 : 1;
        TLRPC.Chat chat3 = zv1Var.e;
        int i10 = (chat3 == null || chat3.id != chat.id || zv1Var.i8()) ? 1 : 0;
        nd0[] nd0VarArr = new nd0[i10 + 1 + i8 + i9];
        nd0VarArr[0] = nd0.d;
        if (i10 != 0) {
            nd0VarArr[1] = chat.broadcast ? nd0.e : nd0.f;
            i = 2;
        } else {
            i = 1;
        }
        if (i8 != 0) {
            nd0VarArr[i] = nd0.n;
            i++;
        }
        if (i9 != 0) {
            nd0VarArr[i] = nd0.r;
        }
        TLRPC.ChatFull N0 = zv1Var.getMessagesController().N0(chat.id);
        if (N0 != null) {
            hd0Var = hd0.a(chat, N0, nd0VarArr);
            i4 = i8;
            i5 = i9;
            i3 = i10;
            str = null;
        } else {
            i2 = ((e) zv1Var).classGuid;
            gu5 m = gu5.m(znc.t0, 0, chat);
            gu5 m2 = gu5.m(znc.t0, 1, chat);
            String str2 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
            TLRPC.ChatPhoto chatPhoto = chat.photo;
            i3 = i10;
            i4 = i8;
            i5 = i9;
            str = null;
            hd0Var = new hd0(m, m2, null, str2, null, null, chatPhoto != null ? chatPhoto.strippedBitmap : null, chat, nd0VarArr, new gd0(i2, xw7.V, chat));
        }
        if (sl4.i(hd0Var)) {
            sl4.t().I((ViewGroup) zv1Var.fragmentView, zv1Var.Ia, hd0Var, new cf((Object) this, (Object) chat, (Object) yd2Var, (byte) 16));
            return true;
        }
        g16 K = g16.K(zv1Var, yd2Var);
        K.b(R.drawable.msg_openprofile, wi6.M0(2131747379, str), new vu1(this, chat, b), false);
        if (chat.broadcast) {
            i6 = R.drawable.msg_channel;
            i7 = 2131747404;
        } else {
            i6 = R.drawable.msg_discussion;
            i7 = 2131747392;
        }
        K.l(i6, wi6.M0(i7, str), new op1(this, yd2Var, chat, (byte) 5), i3);
        K.l(R.drawable.msg_mention, wi6.M0(2131748278, str), new vu1(this, chat, (byte) 2), i4);
        K.l(R.drawable.msg_search, wi6.M0(2131753744, str), new vu1(this, chat, (byte) 3), i5);
        K.t = false;
        K.i = (byte) 3;
        K.o0 = true;
        K.d0(0.0f, -bm.M(48.0f));
        K.c0();
        return true;
    }

    @Override // rd2
    public final void t1(yd2 yd2Var, boolean z) {
        e(yd2Var, z, false, false);
    }

    @Override // rd2
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
        e(yd2Var, z, true, z2);
    }

    @Override // rd2
    public final boolean u2(int i) {
        boolean z;
        tr5 tr5Var;
        tr5 tr5Var2;
        if (i != 16 && i != R.id.acc_action_small_button && i != R.id.acc_action_msg_options) {
            return false;
        }
        zv1 zv1Var = this.a;
        z = ((e) zv1Var).inPreviewMode;
        if (!z || !zv1Var.na) {
            return !b();
        }
        tr5Var = ((e) zv1Var).parentLayout;
        if (tr5Var != null) {
            tr5Var2 = ((e) zv1Var).parentLayout;
            ((ActionBarLayout) tr5Var2).o();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x066a, code lost:
    
        if (r0.exists() == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x072d, code lost:
    
        if (r2.startsWith("text/x-web-markdown") == false) goto L203;
     */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0773 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    @Override // rd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(yd2 yd2Var, float f, float f2, boolean z) {
        s02 s02Var;
        int i;
        fc7 fc7Var;
        boolean z2;
        fc7 fc7Var2;
        long j;
        long j2;
        long j3;
        File file;
        TLRPC.Chat chat;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        int i2;
        fc7 messageObject = yd2Var.getMessageObject();
        int i3 = messageObject.D;
        TLRPC.Message message2 = messageObject.k;
        int i4 = 2;
        if (i3 == 23) {
            TLRPC.MessageMedia messageMedia2 = message2.media;
            TL_stories.StoryItem storyItem = messageMedia2.storyItem;
            if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                return;
            }
            storyItem.dialogId = qi3.n(messageMedia2.peer);
            storyItem.messageId = messageObject.i1();
            storyItem.messageType = 2;
            oib.b(storyItem, this.a.f);
            this.a.getOrCreateStoryViewer().J(this.a.getParentActivity(), messageObject.k.media.storyItem, gib.a(this.a.B0));
            return;
        }
        byte b = 1;
        if (fc7.V4(message2)) {
            i2 = ((e) this.a).currentAccount;
            if (ot3.q(i2).b(messageObject.k) == 1) {
                messageObject.P = true;
            }
        } else {
            messageObject.P = true;
        }
        if (messageObject.w4()) {
            this.a.X5(yd2Var, false, false, f, f2, true, false, false);
            return;
        }
        if (messageObject.x4()) {
            return;
        }
        byte b2 = 0;
        if (z && (message = messageObject.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && !TextUtils.isEmpty(webPage.url)) {
            String str = messageObject.k.media.webpage.url;
            bm.L0(str, false);
            if (this.a.sa(str, yd2Var, null, messageObject.i1(), 2)) {
                return;
            }
            r11 r11Var = this.a.Ec;
            if (r11Var != null) {
                r11Var.a(true);
            }
            this.a.Ec = yd2Var.getMessageObject() != null ? new cv1(this, yd2Var, b2) : null;
            s11.t(this.a.getParentActivity(), Uri.parse(str), true, false, false, this.a.Ec, null, false, true, false, false);
            return;
        }
        if (messageObject.d3()) {
            tu1 tu1Var = new tu1(this, messageObject, b2);
            TLRPC.MessageMedia r1 = fc7.r1(messageObject.k);
            TLRPC.TL_messageMediaDice tL_messageMediaDice = (TLRPC.TL_messageMediaDice) (TLRPC.TL_messageMediaDice.class.isInstance(r1) ? (TLRPC.MessageMedia) TLRPC.TL_messageMediaDice.class.cast(r1) : null);
            if (tL_messageMediaDice == null || !TextUtils.equals("🎲", tL_messageMediaDice.emoticon)) {
                tu1Var.run();
                return;
            }
            pk7 messagesController = this.a.getMessagesController();
            rd rdVar = new rd(this, messageObject, tu1Var, (byte) 12);
            TLRPC.EmojiGameInfo emojiGameInfo = messagesController.q5;
            if (emojiGameInfo != null) {
                rdVar.a(Boolean.valueOf(emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo));
                return;
            }
            ArrayList arrayList = messagesController.p5;
            if (arrayList != null) {
                arrayList.add(rdVar);
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            messagesController.p5 = arrayList2;
            arrayList2.add(rdVar);
            messagesController.getConnectionsManager().sendRequestTyped(new TLMethod_messages_getEmojiGameInfo(), new tc(b2), new yf7(messagesController, (byte) 5));
            return;
        }
        if ((messageObject.M2() && (!messageObject.L2() || (this.a.bb.e.containsKey(wy3.p(fc7.V(messageObject.I0()))) && this.a.f != null))) || messageObject.f4()) {
            this.a.hb(yd2Var);
            zv1 zv1Var = this.a;
            zv1Var.bb.k(yd2Var, zv1Var, true);
            this.a.B0.P0(false);
            return;
        }
        byte b3 = 6;
        if (messageObject.y5()) {
            kn1 Db = this.a.Db(messageObject, false);
            bh2 Cb = this.a.Cb(messageObject);
            yd2Var.invalidate();
            final SecretMediaViewer d = SecretMediaViewer.d();
            final Activity parentActivity = this.a.getParentActivity();
            int i5 = znc.t0;
            d.a = i5;
            ImageReceiver imageReceiver = d.h;
            imageReceiver.d = i5;
            if (d.b != parentActivity) {
                d.b = parentActivity;
                d.f1 = new x5a(parentActivity, null);
                bm6 bm6Var = new bm6((byte) 18, parentActivity, d);
                d.d = bm6Var;
                bm6Var.setBackgroundDrawable(d.k0);
                d.d.setFocusable(true);
                d.d.setFocusableInTouchMode(true);
                d.d.setClipChildren(false);
                d.d.setClipToPadding(false);
                d.e = new k9a(d, parentActivity);
                View view = new View(parentActivity);
                d.f = view;
                view.setBackgroundColor(2130706432);
                d.e.addView(d.f, o6f.e(-1, -2, 80));
                d.e.setFocusable(false);
                d.d.addView(d.e);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d.e.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.gravity = 51;
                d.e.setLayoutParams(layoutParams);
                d.e.setFitsSystemWindows(true);
                d.e.setOnApplyWindowInsetsListener(new ix0(d, (byte) 2));
                d.e.setSystemUiVisibility(1792);
                GestureDetector gestureDetector = new GestureDetector(d.e.getContext(), d);
                d.K0 = gestureDetector;
                gestureDetector.setOnDoubleTapListener(d);
                e30 e30Var = new e30(b3, parentActivity, d);
                d.G = e30Var;
                e30Var.setTitleColor(-1);
                d.G.setSubtitleColor(-1);
                d.G.setBackgroundColor(2130706432);
                d.G.setOccupyStatusBar(true);
                d.G.J(1090519039, false);
                d.G.K(-1, false);
                d.G.setBackButtonImage(R.drawable.ic_ab_back);
                d.G.setTitleRightMargin(bm.M(70.0f));
                d.e.addView(d.G, o6f.c(-2.0f, -1));
                d.G.setActionBarMenuOnItemClick(new ey8(d, (byte) 13));
                in5 in5Var = new in5(parentActivity, 1);
                d.r = in5Var;
                in5Var.o(1.0f, -26.0f);
                d.r.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
                d.e.addView(d.r, o6f.d(-1, 80.0f, 53, 0.0f, 48.0f, 0.0f, 0.0f));
                x8a x8aVar = new x8a(d, parentActivity);
                d.n = x8aVar;
                d.e.addView(x8aVar, o6f.d(xw7.D1, 48.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
                k59 k59Var = new k59(d, (byte) 9);
                d.T = new y8a(d, parentActivity);
                View view2 = new View(parentActivity);
                d.S = view2;
                view2.setBackgroundColor(2130706432);
                d.T.addView(d.S, o6f.e(-1, -1, xw7.D1));
                xxa xxaVar = new xxa(d.e.getContext());
                d.R = xxaVar;
                xxaVar.setTextColor(-1);
                d.R.setGravity(53);
                d.R.setTextSize(14);
                d.R.setImportantForAccessibility(2);
                d.T.addView(d.R, o6f.d(-2, -2.0f, 53, 0.0f, 15.0f, 12.0f, 0.0f));
                g19 g19Var = new g19((byte) 4, parentActivity, d);
                d.Q = g19Var;
                mtc mtcVar = new mtc(g19Var);
                d.P = mtcVar;
                mtcVar.z = bm.M(2.0f);
                mtc mtcVar2 = d.P;
                mtcVar2.k = 872415231;
                mtcVar2.l = 872415231;
                mtcVar2.m = -1;
                mtcVar2.n = -1;
                mtcVar2.A = 1509949439;
                mtcVar2.j = k59Var;
                d.T.addView(d.Q);
                d.e.addView(d.T, o6f.e(-1, 48, 80));
                tl8 tl8Var = new tl8(null, new n83(), (byte) 1);
                d.X = tl8Var;
                tl8Var.j0 = true;
                tl8Var.h0 = false;
                in8 in8Var = new in8(d.e.getContext());
                d.Y = in8Var;
                in8Var.setFactory(new ViewSwitcher.ViewFactory() { // from class: t8a
                    @Override // android.widget.ViewSwitcher.ViewFactory
                    public final View makeView() {
                        SecretMediaViewer secretMediaViewer = SecretMediaViewer.this;
                        return new hn8(parentActivity, secretMediaViewer.Z, secretMediaViewer.X, new wq0(secretMediaViewer, (byte) 3), new s8a());
                    }
                });
                d.Y.setVisibility(4);
                if (!d.v1) {
                    d.v1 = true;
                    d.Y.setLayerType(2, null);
                    d.Y.getCurrentView().setLayerType(2, null);
                    d.Y.getNextView().setLayerType(2, null);
                }
                ImageView imageView = new ImageView(parentActivity);
                d.U = imageView;
                imageView.setBackground(p0c.I(bm.M(64.0f), 1711276032));
                zp8 zp8Var = new zp8(28);
                d.V = zp8Var;
                zp8Var.setCallback(d.U);
                d.U.setImageDrawable(d.V);
                d.U.setScaleType(ImageView.ScaleType.CENTER);
                d.U.setScaleX(0.6f);
                d.U.setScaleY(0.6f);
                d.U.setAlpha(0.0f);
                d.U.setPivotX(bm.M(32.0f));
                d.U.setPivotY(bm.M(32.0f));
                d.e.addView(d.U, o6f.e(64, 64, 17));
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                d.c = layoutParams2;
                layoutParams2.height = -1;
                layoutParams2.format = -3;
                layoutParams2.width = -1;
                layoutParams2.gravity = 48;
                layoutParams2.type = 99;
                layoutParams2.flags = -2147409656;
                bm.j2();
                imageReceiver.n0(d.e);
                imageReceiver.V0 = true;
                bzb m = d.X.m(d.d.getContext());
                bm.F2(m);
                d.e.addView(m);
                d.X.Q(d.e);
                d.X.i0 = true;
            }
            SecretMediaViewer.d().h(messageObject, this.a.kb, Db, Cb);
            return;
        }
        if (fc7.N2(messageObject.I0()) && fc7.m1(messageObject.I0()) != null) {
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(fc7.m1(messageObject.I0()));
            zv1 zv1Var2 = this.a;
            l14 l14Var = new l14(zv1Var2, zv1Var2.getParentActivity(), this.a.Ia, arrayList3);
            boolean V7 = this.a.V7();
            l14Var.g0 = V7;
            l14Var.h = V7;
            this.a.showDialog(l14Var);
            return;
        }
        if (fc7.n1(messageObject.k) != null) {
            ngb ngbVar = new ngb(this.a.getParentActivity(), this.a, fc7.n1(messageObject.k), null, (this.a.e1.getVisibility() == 0 || !((chat = this.a.e) == null || bf2.t(chat))) ? null : this.a.b0, this.a.Ia);
            boolean V72 = this.a.V7();
            ngbVar.g0 = V72;
            ngbVar.h = V72;
            this.a.showDialog(ngbVar);
            return;
        }
        if (fc7.V4(messageObject.k) || (i = messageObject.D) == 1 || ((i == 0 && !messageObject.k5()) || fc7.D3(messageObject.k))) {
            if (messageObject.A4()) {
                if (fc7.D3(messageObject.k) || fc7.b4(messageObject.k)) {
                    this.a.X9(messageObject, true, false);
                    if (messageObject.T0 != null) {
                        r11 r11Var2 = this.a.Ec;
                        if (r11Var2 != null) {
                            r11Var2.a(true);
                        }
                        this.a.Ec = yd2Var.getMessageObject() == null ? null : new cv1(this, yd2Var, b);
                        Activity parentActivity2 = this.a.getParentActivity();
                        Uri parse = Uri.parse(messageObject.T0);
                        zv1 zv1Var3 = this.a;
                        s11.t(parentActivity2, parse, true, false, false, zv1Var3.Ec, null, false, zv1Var3.getMessagesController().n4.P2.f, false, false);
                        return;
                    }
                    return;
                }
                if (fc7.V4(messageObject.k)) {
                    this.a.X9(messageObject, true, false);
                }
            }
            if (messageObject.P0() > 0.0d && messageObject.k2() > 0 && !messageObject.q3) {
                messageObject.c0 = (float) (messageObject.k2() / messageObject.P0());
            }
            if (!this.a.va(yd2Var, messageObject) || (s02Var = this.a.d4) == null) {
                return;
            }
            s02Var.a(messageObject, "open_media", be4.f(messageObject), null, false);
            return;
        }
        int i6 = messageObject.D;
        if (i6 == 3) {
            this.a.Db(messageObject, true);
            try {
                String str2 = messageObject.k.attachPath;
                File file2 = (str2 == null || str2.length() == 0) ? null : new File(messageObject.k.attachPath);
                if (file2 == null || !file2.exists()) {
                    uf4 fileLoader = this.a.getFileLoader();
                    TLRPC.Message message3 = messageObject.k;
                    fileLoader.getClass();
                    file2 = uf4.P(message3, false, true);
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.setFlags(1);
                    Activity parentActivity3 = this.a.getParentActivity();
                    a.d();
                    intent.setDataAndType(FileProvider.c(parentActivity3, "org.telegram.messenger.beta.provider", file2), "video/mp4");
                } else {
                    intent.setDataAndType(Uri.fromFile(file2), "video/mp4");
                }
                this.a.getParentActivity().startActivityForResult(intent, 500);
                return;
            } catch (Exception e) {
                zf4.g(e, true);
                this.a.E4(messageObject);
                return;
            }
        }
        if (i6 == 4) {
            if (bm.L1(this.a)) {
                boolean M3 = messageObject.M3();
                zv1 zv1Var4 = this.a;
                if (!M3) {
                    ck6 ck6Var = new ck6(zv1Var4.h != null ? 0 : 3);
                    ck6Var.M0 = this.a;
                    ck6Var.H0(messageObject);
                    this.a.presentFragment(ck6Var);
                    return;
                }
                TLRPC.Chat chat2 = zv1Var4.e;
                if (chat2 != null && !bf2.n(chat2) && !this.a.e.megagroup) {
                    i4 = 6;
                }
                ck6 ck6Var2 = new ck6(i4);
                ck6Var2.M0 = this.a;
                ck6Var2.H0(messageObject);
                this.a.presentFragment(ck6Var2);
                return;
            }
            return;
        }
        if (i6 != 9 && i6 != 0) {
            return;
        }
        if (messageObject.M0().toLowerCase().endsWith("attheme")) {
            String str3 = messageObject.k.attachPath;
            if (str3 != null && str3.length() != 0) {
                file = new File(messageObject.k.attachPath);
            }
            file = null;
            if (file == null) {
                uf4 fileLoader2 = this.a.getFileLoader();
                TLRPC.Message message4 = messageObject.k;
                fileLoader2.getClass();
                File P = uf4.P(message4, false, true);
                if (P.exists()) {
                    file = P;
                }
            }
            o0c r = p0c.r(file, messageObject.M0(), null, true);
            zv1 zv1Var5 = this.a;
            if (r != null) {
                zv1Var5.presentFragment(new k3c(r));
                return;
            }
            zv1Var5.O4 = -1;
        }
        if (messageObject.x()) {
            PhotoViewer s0 = PhotoViewer.s0();
            zv1 zv1Var6 = this.a;
            s0.U1(null, zv1Var6, zv1Var6.Ia);
            PhotoViewer s02 = PhotoViewer.s0();
            zv1 zv1Var7 = this.a;
            if (messageObject.D != 0) {
                j = zv1Var7.m6;
                j2 = zv1Var7.e7;
                j3 = zv1Var7.c();
            } else {
                j = 0;
                j2 = 0;
                j3 = 0;
            }
            fc7Var = messageObject;
            s02.m1(fc7Var, zv1Var7, j, j2, j3, this.a.kb);
            z2 = true;
        } else {
            fc7Var = messageObject;
            z2 = false;
        }
        Pattern pattern = zs6.a;
        String U0 = fc7Var.U0();
        if (!"md".equalsIgnoreCase(U0) && !"mkd".equalsIgnoreCase(U0) && !"mdwn".equalsIgnoreCase(U0) && !"mkdn".equalsIgnoreCase(U0) && !"mdown".equalsIgnoreCase(U0) && !"markdown".equalsIgnoreCase(U0)) {
            String x1 = fc7Var.x1();
            if (x1 != null) {
                String lowerCase = x1.toLowerCase();
                if (!lowerCase.startsWith("text/markdown")) {
                    if (!lowerCase.startsWith("text/x-markdown")) {
                    }
                }
            }
            if (!zs6.g(fc7Var)) {
                fc7Var2 = fc7Var;
                if (z2) {
                    try {
                        bm.v2(fc7Var2, this.a.getParentActivity(), this.a.Ia, false);
                        return;
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        this.a.E4(fc7Var2);
                        return;
                    }
                }
                return;
            }
        }
        fc7Var2 = fc7Var;
        zv1 zv1Var8 = this.a;
        if (zv1Var8.getParentActivity() != null) {
            de deVar = new de(3, zv1Var8.Ia, zv1Var8.getParentActivity());
            deVar.setCanceledOnTouchOutside(false);
            boolean[] zArr = {false};
            deVar.setOnCancelListener(new gp1(zArr, (byte) 0));
            deVar.r(150L);
            new Thread(new og7(zv1Var8, fc7Var2, deVar, zArr, (byte) 29)).start();
        }
        z2 = true;
        if (z2) {
        }
    }

    @Override // rd2
    public final void v1(cc7 cc7Var) {
        StaticLayout staticLayout = cc7Var.e;
        if (staticLayout == null || staticLayout.getText() == null) {
            return;
        }
        String charSequence = cc7Var.e.getText().toString();
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new tm2(cc7Var.L, charSequence, false), 0, spannableString.length(), 33);
        bm.g(spannableString);
        j41.b0(this.a).i(wi6.M0(2131751978, null)).j();
    }

    @Override // rd2
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        long j;
        ViewGroup viewGroup;
        int i;
        d9a d9aVar;
        in5 in5Var;
        s02 s02Var;
        boolean z;
        long j2;
        s02 s02Var2;
        if (fc7Var.c5() || fc7Var.p4()) {
            e9a e9aVar = this.a.Da;
            if (e9aVar == null || e9aVar.c0) {
                try {
                    AudioManager audioManager = (AudioManager) a.b.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    int streamVolume = audioManager.getStreamVolume(3);
                    if (streamVolume == 0) {
                        audioManager.adjustStreamVolume(3, streamVolume, 1);
                        if (!fc7Var.Y3()) {
                            j41.b0(this.a).w(R.drawable.tooltip_sound, wi6.M0(2131742987, null)).k(true);
                            return false;
                        }
                    }
                } catch (Exception unused) {
                }
                this.a.Da = new e9a(this.a.getParentActivity());
                e9a e9aVar2 = this.a.Da;
                kn1 Db = !fc7Var.Y3() ? this.a.Db(fc7Var, true) : null;
                bh2 Cb = !fc7Var.Y3() ? this.a.Cb(fc7Var) : null;
                Activity activity = e9aVar2.a;
                c9a c9aVar = e9aVar2.c;
                e9aVar2.Y = Db;
                e9aVar2.Z = Cb;
                d9a d9aVar2 = e9aVar2.O;
                if (d9aVar2 != null) {
                    c9aVar.removeView(d9aVar2);
                    e9aVar2.O = null;
                }
                e9aVar2.P = yd2Var;
                fc7 messageObject = yd2Var.getMessageObject();
                e9aVar2.N = messageObject;
                e9aVar2.T = messageObject != null && messageObject.q4();
                yd2 yd2Var2 = e9aVar2.P;
                e9aVar2.M = yd2Var2 != null ? yd2Var2.getResourcesProvider() : null;
                if (e9aVar2.P != null) {
                    e9aVar2.U = 0.0f;
                    e9aVar2.V = yd2Var.h;
                    if (yd2Var.getParent() instanceof View) {
                        View view = (View) yd2Var.getParent();
                        e9aVar2.U = view.getY() + e9aVar2.U;
                        e9aVar2.V = view.getY() + e9aVar2.V;
                    }
                    int width = e9aVar2.P.getWidth();
                    int height = e9aVar2.P.getHeight();
                    if (e9aVar2.T) {
                        height = Math.min(bm.M(360.0f), Math.min(width, bm.q.y));
                    }
                    e9aVar2.L = height - e9aVar2.P.getHeight();
                    int ceil = (int) Math.ceil((Math.min(width, height) * 0.92f) / bm.p);
                    j = 0;
                    int i2 = height;
                    viewGroup = c9aVar;
                    d9a d9aVar3 = new d9a(e9aVar2, e9aVar2.getContext(), znc.t0, e9aVar2.P.getResourcesProvider(), width, i2);
                    e9aVar2.O = d9aVar3;
                    e9aVar2.P.u0(d9aVar3);
                    e9aVar2.O.t0(e9aVar2.P);
                    e9aVar2.O.setDelegate(new gxf((byte) 25));
                    d9a d9aVar4 = e9aVar2.O;
                    fc7 fc7Var2 = e9aVar2.N;
                    ac7 currentMessagesGroup = e9aVar2.P.getCurrentMessagesGroup();
                    yd2 yd2Var3 = e9aVar2.P;
                    d9aVar4.L3(fc7Var2, currentMessagesGroup, yd2Var3.F, yd2Var3.E, false, false);
                    if (!e9aVar2.T) {
                        x50 x50Var = new x50();
                        e9aVar2.W = x50Var;
                        d9a d9aVar5 = e9aVar2.O;
                        x50Var.i = d9aVar5;
                        d9aVar5.Xc = x50Var;
                        if (d9aVar5.getSeekBarWaveform() != null) {
                            t9a seekBarWaveform = e9aVar2.O.getSeekBarWaveform();
                            seekBarWaveform.L = e9aVar2.s;
                            yd2 yd2Var4 = seekBarWaveform.n;
                            if (yd2Var4 != null) {
                                yd2Var4.invalidate();
                            }
                        }
                    }
                    e9aVar2.I = false;
                    viewGroup.addView(e9aVar2.O, new FrameLayout.LayoutParams(e9aVar2.P.getWidth(), i2, 17));
                    i = ceil;
                } else {
                    j = 0;
                    viewGroup = c9aVar;
                    i = 360;
                }
                TextureView textureView = e9aVar2.Q;
                if (textureView != null) {
                    viewGroup.removeView(textureView);
                    e9aVar2.Q = null;
                }
                if (e9aVar2.T) {
                    e9aVar2.R = false;
                    TextureView textureView2 = new TextureView(activity);
                    e9aVar2.Q = textureView2;
                    viewGroup.addView(textureView2, 0, o6f.c(i, i));
                }
                ctc ctcVar = MediaController.y().j0;
                if (ctcVar != null) {
                    ctcVar.f0();
                }
                ctc ctcVar2 = e9aVar2.x;
                if (ctcVar2 != null) {
                    ctcVar2.f0();
                    e9aVar2.x.l0();
                    e9aVar2.x = null;
                }
                yd2 yd2Var5 = e9aVar2.P;
                if (yd2Var5 != null && yd2Var5.getMessageObject() != null) {
                    uf4.I(e9aVar2.P.getMessageObject().K1);
                    File L = uf4.L(e9aVar2.P.getMessageObject().I0());
                    if (L != null && !L.exists()) {
                        L = new File(L.getPath() + ".enc");
                    }
                    if (L == null || !L.exists()) {
                        uf4.I(e9aVar2.P.getMessageObject().K1);
                        L = uf4.P(e9aVar2.P.getMessageObject().k, false, true);
                        if (L != null && !L.exists()) {
                            L = new File(L.getPath() + ".enc");
                        }
                    }
                    if ((L == null || !L.exists()) && e9aVar2.P.getMessageObject().k.attachPath != null) {
                        L = new File(e9aVar2.P.getMessageObject().k.attachPath);
                    }
                    if (L != null && L.exists()) {
                        ctc ctcVar3 = new ctc();
                        e9aVar2.x = ctcVar3;
                        byte b = 15;
                        ctcVar3.K = new hm8(e9aVar2, b);
                        if (e9aVar2.W != null) {
                            ctcVar3.L = new wh8(e9aVar2, b);
                        }
                        if (e9aVar2.T) {
                            ctcVar3.z0(e9aVar2.Q);
                        }
                        e9aVar2.x.i0(Uri.fromFile(L), "other");
                        e9aVar2.x.g0();
                        ew3 ew3Var = e9aVar2.F;
                        if (ew3Var != null) {
                            ew3Var.s = e9aVar2.x;
                            ew3Var.a();
                        }
                    }
                    zv1 zv1Var = this.a;
                    zv1Var.showDialog(zv1Var.Da);
                    return false;
                }
                in5 in5Var2 = e9aVar2.y;
                if (in5Var2 != null) {
                    viewGroup.removeView(in5Var2);
                    e9aVar2.y = null;
                }
                fc7 fc7Var3 = e9aVar2.N;
                boolean z2 = fc7Var3 != null && fc7Var3.Y3();
                fc7 fc7Var4 = e9aVar2.N;
                if (fc7Var4 != null && fc7.E0(fc7Var4.k) != znc.h(e9aVar2.N.K1).e()) {
                    in5 in5Var3 = new in5(activity, 3);
                    e9aVar2.y = in5Var3;
                    in5Var3.q(true);
                    if (z2) {
                        long E0 = fc7.E0(e9aVar2.N.k);
                        fc7 fc7Var5 = e9aVar2.N;
                        String str = "";
                        if (E0 > j) {
                            TLRPC.User Z1 = pk7.u1(fc7Var5.K1).Z1(Long.valueOf(E0));
                            if (Z1 != null) {
                                str = moc.k(Z1, true);
                            }
                        } else {
                            TLRPC.Chat M0 = pk7.u1(fc7Var5.K1).M0(Long.valueOf(-E0));
                            if (M0 != null) {
                                str = M0.title;
                            }
                        }
                        e9aVar2.y.u(bm.W2(wi6.a0(null, null, e9aVar2.T ? 2131743067 : 2131742988, str)));
                    } else {
                        e9aVar2.y.u(bm.W2(wi6.M0(e9aVar2.T ? 2131743068 : 2131742989, null)));
                    }
                    e9aVar2.y.r(12.0f);
                    e9aVar2.y.setPadding(bm.M((z2 || e9aVar2.P.F) ? 0.0f : 6.0f), 0, 0, 0);
                    boolean z3 = e9aVar2.T;
                    in5 in5Var4 = e9aVar2.y;
                    if (z3) {
                        in5Var4.p(0.5f, 0.0f);
                        in5Var = e9aVar2.y;
                        in5Var.L = Layout.Alignment.ALIGN_CENTER;
                    } else {
                        in5Var4.p(0.0f, bm.M(34.0f));
                        in5Var = e9aVar2.y;
                        in5Var.L = Layout.Alignment.ALIGN_NORMAL;
                    }
                    in5Var.w(14.0f);
                    in5 in5Var5 = e9aVar2.y;
                    in5Var5.h = in5.a(in5Var5.getText(), e9aVar2.y.getTextPaint());
                    boolean z4 = e9aVar2.T;
                    in5 in5Var6 = e9aVar2.y;
                    yd2 yd2Var6 = e9aVar2.P;
                    if (z4) {
                        viewGroup.addView(in5Var6, o6f.d((int) ((yd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, 0.0f, (-75.0f) - (((e9aVar2.P.getHeight() + e9aVar2.L) / bm.p) / 2.0f), 0.0f, 0.0f));
                    } else {
                        viewGroup.addView(in5Var6, o6f.d((int) ((yd2Var6.getWidth() / bm.p) * 0.6f), 150.0f, 17, ((((e9aVar2.P.getWidth() * (-0.39999998f)) / 2.0f) + e9aVar2.P.getBoundsLeft()) / bm.p) + 1.0f, ((-75.0f) - ((e9aVar2.P.getHeight() / bm.p) / 2.0f)) - 8.0f, 0.0f, 0.0f));
                    }
                    e9aVar2.y.x();
                }
                TextView textView = e9aVar2.E;
                if (textView != null) {
                    viewGroup.removeView(textView);
                    e9aVar2.E = null;
                }
                TextView textView2 = new TextView(activity);
                e9aVar2.E = textView2;
                textView2.setTextColor(-1);
                e9aVar2.E.setTypeface(bm.o());
                boolean o = p0c.I.o();
                TextView textView3 = e9aVar2.E;
                if (o) {
                    textView3.setBackground(p0c.h0(64, 64, 64, 64, 553648127, 872415231, 872415231));
                } else {
                    textView3.setBackground(p0c.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688));
                }
                e9aVar2.E.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(6.0f));
                cdf.a(e9aVar2.E);
                e9aVar2.E.setText(wi6.M0(z2 ? 2131742993 : 2131742990, null));
                e9aVar2.E.setOnClickListener(new a9a(e9aVar2, (byte) 1));
                viewGroup.addView(e9aVar2.E, o6f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 18.0f));
                if (!z2 && (d9aVar = e9aVar2.O) != null && d9aVar.getMessageObject() != null && e9aVar2.O.getMessageObject().k != null) {
                    e9aVar2.O.getMessageObject().k.media_unread = false;
                    e9aVar2.O.invalidate();
                }
                zv1 zv1Var2 = this.a;
                zv1Var2.showDialog(zv1Var2.Da);
                return false;
            }
        } else {
            if (fc7.b5(fc7Var.k) || fc7Var.q4()) {
                if (yd2Var.Q2()) {
                    float voiceHeaderTop = yd2Var.getVoiceHeaderTop() + yd2Var.getY();
                    zv1 zv1Var3 = this.a;
                    if (voiceHeaderTop >= zv1Var3.T9) {
                        zv1Var3.ba = fc7Var.i1();
                        this.a.ca = SystemClock.elapsedRealtime() + 1000;
                    }
                }
                boolean Q = MediaController.y().Q(fc7Var);
                if (!Q) {
                    this.a.ba = 0;
                }
                MediaController.y().q0(Q ? this.a.i6(fc7Var, false) : null, false);
                if (Q && (s02Var = this.a.d4) != null) {
                    s02Var.a(fc7Var, "open_media", be4.f(fc7Var), null, true);
                }
                return Q;
            }
            if (fc7Var.S3()) {
                MediaController y = MediaController.y();
                ArrayList G = this.a.E0.G();
                zv1 zv1Var4 = this.a;
                long j3 = zv1Var4.e7;
                boolean z5 = !zv1Var4.E0.O;
                if (zv1Var4.y4) {
                    long c = zv1Var4.c();
                    z = z5;
                    j2 = c;
                } else {
                    z = z5;
                    j2 = 0;
                }
                boolean m0 = y.m0(G, fc7Var, j3, z, null, j2);
                if (m0 && (s02Var2 = this.a.d4) != null) {
                    s02Var2.a(fc7Var, "open_media", be4.f(fc7Var), null, true);
                }
                return m0;
            }
        }
        return false;
    }

    @Override // rd2
    public final String w(long j) {
        TLRPC.Peer peer;
        String C0;
        zv1 zv1Var = this.a;
        if (!moc.w(zv1Var.f)) {
            TLRPC.Chat chat = zv1Var.e;
            if (chat != null && !bf2.V(chat) && (C0 = zv1Var.getMessagesController().C0(zv1Var.e.id, j)) != null) {
                return C0;
            }
            TLRPC.TL_forumTopic tL_forumTopic = zv1Var.s4;
            if (tL_forumTopic != null && (peer = tL_forumTopic.from_id) != null && (peer.user_id == j || peer.channel_id == j || peer.chat_id == j)) {
                return wi6.M0(2131743499, null);
            }
        }
        return null;
    }

    @Override // rd2
    public final void w0() {
        yd2 yd2Var;
        fc7 messageObject;
        fn l;
        zv1 zv1Var = this.a;
        if (zv1Var.B3 || hqa.u0 || zv1Var.B0 == null || zv1Var.getParentActivity() == null || zv1Var.fragmentView == null) {
            return;
        }
        in5 in5Var = zv1Var.J2;
        if (in5Var == null) {
            int indexOfChild = zv1Var.n1.indexOfChild(zv1Var.V);
            if (indexOfChild == -1) {
                return;
            }
            in5 w4 = zv1Var.w4(250.0f, 3, indexOfChild + 1, false);
            zv1Var.J2 = w4;
            w4.d = 10000L;
            w4.m(zv1Var.getParentActivity().getResources().getDrawable(R.drawable.tooltip_sound).mutate());
            zv1Var.J2.u(wi6.M0(2131753748, null));
        } else if (in5Var.W) {
            return;
        }
        int childCount = zv1Var.B0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zv1Var.B0.getChildAt(i);
            if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && fc7.V4(messageObject.k) && (l = yd2Var.getPhotoImage().l()) != null && l.o() >= 3000 && !zv1Var.J2.W) {
                ImageReceiver photoImage = yd2Var.getPhotoImage();
                float u7 = zv1Var.u7(yd2Var, photoImage.M0);
                float f = photoImage.O0;
                View view = (View) yd2Var.getParent();
                float u72 = zv1Var.u7(yd2Var, -yd2Var.getTop());
                if (u7 <= bm.M(80.0f)) {
                    continue;
                } else if ((u7 + f) - u72 <= (f / 4.0f) + view.getMeasuredHeight()) {
                    zv1Var.lc = yd2Var;
                    in5 in5Var2 = zv1Var.J2;
                    in5Var2.r0 = new ko1(zv1Var, (byte) 11);
                    in5Var2.y(zv1Var.t7(yd2Var, yd2Var.getNoSoundIconCenterX()), u7, true);
                    hqa.E(true);
                    return;
                }
            }
        }
    }

    @Override // rd2
    public final void w2() {
        zv1 zv1Var = this.a;
        if (!zv1Var.getUserConfig().p()) {
            j41.b0(zv1Var).Q(R.raw.star_premium_2, 36, bm.R2(wi6.H(',', "UnlockSimilarChannelsPremium", zv1Var.getMessagesController().n4.g2.f()), -1, 0, new su1(this, (byte) 4), null)).j();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", zv1Var.m6);
        bundle.putInt("start_from", 10);
        zv1Var.presentFragment(new bu6(bundle, zv1Var.q1.getSharedMediaPreloader()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x06a2, code lost:
    
        if (r8.paid_reactions_available == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x06a8, code lost:
    
        if (r6.isEmpty() != false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06e0, code lost:
    
        if (r5.f != null) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x06e8, code lost:
    
        if (bf2.p0(r5.e) == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x06ee, code lost:
    
        if (r6.isEmpty() != false) goto L185;
     */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0871 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x09c5 A[LOOP:3: B:262:0x09c3->B:263:0x09c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0a2d  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0a45  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0964  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x06ab  */
    @Override // rd2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        ws8 ws8Var;
        TLRPC.PollAnswer pollAnswer2;
        ws8 ws8Var2;
        zv1 zv1Var;
        ts8 ts8Var;
        sm0 sm0Var;
        fc7 fc7Var;
        int i;
        fc7 fc7Var2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        fc7 fc7Var3;
        zv1 zv1Var2;
        g16 g16Var;
        boolean z5;
        ArrayList arrayList;
        lm1 lm1Var;
        ws8 ws8Var3;
        int size;
        int i2;
        ViewGroup viewGroup;
        ws8 ws8Var4;
        boolean z6;
        TLRPC.User user;
        TLRPC.User user2;
        TLRPC.UserFull userFull;
        TLRPC.ChatFull chatFull;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll;
        boolean z7;
        byte[] bArr;
        ts8 ts8Var2;
        TLRPC.PollAnswerVoters pollAnswerVoters;
        boolean z8;
        ws8 ws8Var5;
        ArrayList arrayList2;
        byte[] bArr2;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll2;
        TLRPC.PollAnswer pollAnswer3;
        String str;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll3;
        String str2;
        boolean z9;
        ArrayList<TLRPC.PollAnswerVoters> arrayList3;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll4;
        zv1 zv1Var3 = this.a;
        if (zv1Var3.getParentActivity() != null && zv1Var3.getParentActivity() != null) {
            in5 in5Var = zv1Var3.N1;
            if (in5Var != null && in5Var.W) {
                in5Var.f(true);
            }
            yt1 yt1Var = zv1Var3.R1;
            if (yt1Var != null && yt1Var.W) {
                yt1Var.f(true);
            }
            fc7 primaryMessageObject = yd2Var.getPrimaryMessageObject();
            TLRPC.MessageMedia q1 = fc7.q1(primaryMessageObject);
            if (primaryMessageObject != null && (q1 instanceof TLRPC.TL_messageMediaPoll)) {
                zv1Var3.w5 = primaryMessageObject;
                zv1Var3.x5 = null;
                ws8 ws8Var6 = new ws8(zv1Var3.getParentActivity(), zv1Var3.getResourceProvider());
                byte[] bArr3 = pollAnswer.option;
                ws8Var6.M = yd2Var;
                ws8Var6.Q = bArr3;
                fc7 messageObject = yd2Var.getMessageObject();
                ws8Var6.I = messageObject;
                ws8Var6.J = messageObject != null && messageObject.Y3();
                yd2 yd2Var2 = ws8Var6.M;
                ts8 ts8Var3 = ws8Var6.d;
                if (yd2Var2 != null) {
                    ws8Var6.N = zv1Var3.T9 - bm.M(4.0f);
                    ws8Var6.O = yd2Var.h;
                    if (yd2Var.getParent() instanceof View) {
                        View view = (View) yd2Var.getParent();
                        ws8Var6.N = view.getY() + ws8Var6.N;
                        ws8Var6.O = view.getY() + ws8Var6.O;
                    }
                    int width = ws8Var6.M.getWidth();
                    int height = ws8Var6.M.getHeight();
                    ws8Var6.M.getHeight();
                    us8 us8Var = new us8(ws8Var6, ws8Var6.getContext(), znc.t0, ws8Var6.M.getResourcesProvider(), bArr3, width, height);
                    ws8Var = ws8Var6;
                    ws8Var.K = us8Var;
                    ws8Var.M.s0(us8Var);
                    ws8Var.K.t0(ws8Var.M);
                    ws8Var.K.setDelegate(new llf((byte) 23));
                    us8 us8Var2 = ws8Var.K;
                    fc7 fc7Var4 = ws8Var.I;
                    ac7 currentMessagesGroup = ws8Var.M.getCurrentMessagesGroup();
                    yd2 yd2Var3 = ws8Var.M;
                    us8Var2.L3(fc7Var4, currentMessagesGroup, yd2Var3.F, yd2Var3.E, yd2Var3.G, false);
                    us8 us8Var3 = ws8Var.K;
                    us8Var3.h6 = bArr3;
                    ts8Var3.addView(us8Var3, new FrameLayout.LayoutParams(ws8Var.M.getWidth(), height, 51));
                    vs8 vs8Var = new vs8(ws8Var.getContext(), znc.t0, ws8Var.M.getResourcesProvider(), width, height, (byte) 0);
                    ws8Var.L = vs8Var;
                    ws8Var.M.u0(vs8Var);
                    ws8Var.M.s0(ws8Var.L);
                    ws8Var.L.t0(ws8Var.M);
                    ws8Var.L.setDelegate(new lif((byte) 23));
                    vs8 vs8Var2 = ws8Var.L;
                    fc7 fc7Var5 = ws8Var.I;
                    ac7 currentMessagesGroup2 = ws8Var.M.getCurrentMessagesGroup();
                    yd2 yd2Var4 = ws8Var.M;
                    vs8Var2.L3(fc7Var5, currentMessagesGroup2, yd2Var4.F, yd2Var4.E, yd2Var4.G, false);
                    ts8Var3.addView(ws8Var.L, new FrameLayout.LayoutParams(ws8Var.M.getWidth(), height, 51));
                } else {
                    ws8Var = ws8Var6;
                }
                ks1 ks1Var = ws8Var.f;
                ks1Var.bringToFront();
                ts8 ts8Var4 = ws8Var.e;
                ts8Var4.bringToFront();
                ws8Var.n.bringToFront();
                ks1Var.w(false);
                Activity activity = ws8Var.a;
                View view2 = new View(activity);
                k0c k0cVar = ws8Var.b;
                g16 J = g16.J(ts8Var3, k0cVar, view2, true);
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll5 = (TLRPC.TL_messageMediaPoll) fc7.q1(ws8Var.I);
                ws8Var.W = fc7.g5(tL_messageMediaPoll5);
                int i3 = 0;
                while (true) {
                    if (i3 >= tL_messageMediaPoll5.poll.answers.size()) {
                        pollAnswer2 = null;
                        break;
                    }
                    if (Arrays.equals(tL_messageMediaPoll5.poll.answers.get(i3).option, bArr3)) {
                        pollAnswer2 = tL_messageMediaPoll5.poll.answers.get(i3);
                        break;
                    }
                    i3++;
                }
                sm0 sm0Var2 = ws8Var.H;
                if (pollAnswer2 != null) {
                    TLRPC.Poll poll = tL_messageMediaPoll5.poll;
                    boolean z10 = (poll.closed || poll.revoting_disabled) ? false : true;
                    boolean z11 = poll.multiple_choice;
                    ArrayList arrayList4 = new ArrayList();
                    TLRPC.PollResults pollResults = tL_messageMediaPoll5.results;
                    if (pollResults == null || (arrayList3 = pollResults.results) == null) {
                        tL_messageMediaPoll = tL_messageMediaPoll5;
                        z7 = z11;
                        bArr = bArr3;
                        ts8Var2 = ts8Var3;
                        pollAnswerVoters = null;
                        z8 = false;
                    } else {
                        int size2 = arrayList3.size();
                        z7 = z11;
                        int i4 = 0;
                        z8 = false;
                        TLRPC.PollAnswerVoters pollAnswerVoters2 = null;
                        while (i4 < size2) {
                            TLRPC.PollAnswerVoters pollAnswerVoters3 = arrayList3.get(i4);
                            int i5 = i4 + 1;
                            TLRPC.PollAnswerVoters pollAnswerVoters4 = pollAnswerVoters3;
                            ts8 ts8Var5 = ts8Var3;
                            boolean equals = Arrays.equals(pollAnswerVoters4.option, bArr3);
                            if (equals) {
                                pollAnswerVoters2 = pollAnswerVoters4;
                            }
                            byte[] bArr4 = bArr3;
                            if (pollAnswerVoters4.chosen) {
                                if (equals) {
                                    z8 = true;
                                }
                                ArrayList<TLRPC.PollAnswer> arrayList5 = tL_messageMediaPoll5.poll.answers;
                                int size3 = arrayList5.size();
                                tL_messageMediaPoll4 = tL_messageMediaPoll5;
                                int i6 = 0;
                                while (i6 < size3) {
                                    TLRPC.PollAnswer pollAnswer4 = arrayList5.get(i6);
                                    int i7 = i6 + 1;
                                    TLRPC.PollAnswer pollAnswer5 = pollAnswer4;
                                    ArrayList<TLRPC.PollAnswer> arrayList6 = arrayList5;
                                    int i8 = size3;
                                    if (Arrays.equals(pollAnswer5.option, pollAnswerVoters4.option)) {
                                        arrayList4.add(pollAnswer5);
                                    }
                                    arrayList5 = arrayList6;
                                    i6 = i7;
                                    size3 = i8;
                                }
                            } else {
                                tL_messageMediaPoll4 = tL_messageMediaPoll5;
                            }
                            ts8Var3 = ts8Var5;
                            i4 = i5;
                            bArr3 = bArr4;
                            tL_messageMediaPoll5 = tL_messageMediaPoll4;
                        }
                        tL_messageMediaPoll = tL_messageMediaPoll5;
                        bArr = bArr3;
                        ts8Var2 = ts8Var3;
                        pollAnswerVoters = pollAnswerVoters2;
                    }
                    if (pollAnswerVoters == null || pollAnswerVoters.voters <= 0 || !fc7.A(tL_messageMediaPoll)) {
                        ws8Var5 = ws8Var;
                        arrayList2 = arrayList4;
                        ts8Var = ts8Var2;
                        bArr2 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                        fc7Var = primaryMessageObject;
                    } else {
                        qg9 qg9Var = new qg9(zv1Var3.getCurrentAccount(), k0cVar, activity);
                        g16 M = J.M();
                        M.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                        im0 k = v7e.k(k0cVar);
                        View view3 = M.I;
                        byte b = 0;
                        if (view3 != null) {
                            qm0 c = sm0Var2.c(view3, null, false);
                            c.q(k);
                            view3.setBackground(c);
                        }
                        M.b(R.drawable.ic_ab_back, wi6.M0(2131753742, null), new mo1(J, b), false);
                        M.k();
                        ws8Var5 = ws8Var;
                        arrayList2 = arrayList4;
                        ts8Var = ts8Var2;
                        byte[] bArr5 = bArr;
                        tL_messageMediaPoll2 = tL_messageMediaPoll;
                        fc7Var = primaryMessageObject;
                        View a = qg9Var.a(zv1Var3, fc7.E0(ws8Var.I.k), ws8Var.I.i1(), bArr5, pollAnswerVoters.voters, new w85((Object) ws8Var, (Object) zv1Var3, (byte) 24));
                        zv1Var3 = zv1Var3;
                        bArr2 = bArr5;
                        M.q(a);
                        qg9Var.setMinimumHeight(bm.M(48.0f));
                        qg9Var.setText(wi6.G(pollAnswerVoters.voters, "PollVotesCount", new Object[0]));
                        qg9Var.a.d(pollAnswerVoters.recent_voters, false);
                        qg9Var.setLayoutParams(o6f.o(-1, 48));
                        int i9 = p0c.C5;
                        tx9 W = p0c.W(p0c.v0(null, i9, false), 12, 0);
                        n1c M2 = r1c.M(i9);
                        qg9Var.setBackground(W);
                        r1c.j(qg9Var, W, null, M2, null);
                        qg9Var.setOnClickListener(new sy5(J, M, (byte) 27));
                        J.q(qg9Var);
                        J.k();
                    }
                    if (!z10) {
                        zv1Var = zv1Var3;
                        pollAnswer3 = pollAnswer2;
                        ws8Var2 = ws8Var5;
                        str = null;
                    } else if (z8) {
                        str = null;
                        CharSequence M0 = wi6.M0(2131743301, null);
                        TLRPC.PollAnswer pollAnswer6 = pollAnswer2;
                        ws8Var2 = ws8Var5;
                        Runnable qs8Var = new qs8(ws8Var2, z7, zv1Var3, arrayList2, pollAnswer6);
                        zv1Var = zv1Var3;
                        pollAnswer3 = pollAnswer6;
                        J.b(R.drawable.msg_unvote, M0, qs8Var, false);
                    } else {
                        zv1Var = zv1Var3;
                        pollAnswer3 = pollAnswer2;
                        ws8Var2 = ws8Var5;
                        ArrayList arrayList7 = arrayList2;
                        str = null;
                        if (at8.a(ws8Var2.I) == 0) {
                            J.b(R.drawable.msg_select, wi6.M0(2131746748, null), new qs8(ws8Var2, z7, pollAnswer3, zv1Var, arrayList7), false);
                        }
                    }
                    if (zv1Var.M4()) {
                        J.b(R.drawable.menu_reply, wi6.M0(2131746762, str), new w38((Object) ws8Var2, (Object) zv1Var, (Object) pollAnswer3, (byte) 18), false);
                    }
                    if (fc7.E0(ws8Var2.I.k) >= 0 || pollAnswer3.option == null) {
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        str2 = null;
                        z9 = false;
                    } else {
                        pk7 u1 = pk7.u1(ws8Var2.I.K1);
                        tL_messageMediaPoll3 = tL_messageMediaPoll2;
                        String q = qi3.q(u1.d2(fc7.E0(ws8Var2.I.k)));
                        StringBuilder sb = new StringBuilder("https://");
                        sb.append(u1.P2);
                        sb.append("/");
                        if (TextUtils.isEmpty(q)) {
                            q = "c/" + (-fc7.E0(ws8Var2.I.k));
                        }
                        sb.append(q);
                        sb.append("/");
                        sb.append(ws8Var2.I.i1());
                        sb.append("?option=");
                        sb.append(new String(Base64.encode(pollAnswer3.option, 9)));
                        String sb2 = sb.toString();
                        str2 = null;
                        z9 = false;
                        J.b(R.drawable.msg_link, wi6.M0(2131751718, null), new vk8(ws8Var2, sb2, (byte) 9), false);
                    }
                    J.b(R.drawable.msg_copy, wi6.M0(2131751723, str2), new vk8(ws8Var2, pollAnswer3, (byte) 10), z9);
                    TLRPC.Peer peer = pollAnswer3.added_by;
                    if (peer != null) {
                        long n = qi3.n(peer);
                        long e = znc.h(ws8Var2.I.K1).e();
                        sm0Var = sm0Var2;
                        long currentTime = ConnectionsManager.getInstance(ws8Var2.I.K1).getCurrentTime();
                        zv1 zv1Var4 = zv1Var;
                        long g = pk7.u1(ws8Var2.I.K1).n4.c0.g(TimeUnit.SECONDS) + pollAnswer3.date;
                        if (!fc7.v3(ws8Var2.I.k)) {
                            TLRPC.Poll poll2 = tL_messageMediaPoll3.poll;
                            if (!poll2.closed && (poll2.creator || (n == e && currentTime < g))) {
                                J.b(R.drawable.msg_delete, wi6.M0(2131751554, null), new vk8(ws8Var2, bArr2, (byte) 11), true);
                            }
                        }
                        J.k();
                        TLObject d2 = pk7.u1(ws8Var2.I.K1).d2(n);
                        SpannableStringBuilder V2 = bm.V2(wi6.V(null, null, 2131746773, qi3.t(d2), wi6.x(pollAnswer3.date, true)));
                        zv1Var = zv1Var4;
                        kx6 kx6Var = new kx6((Object) ws8Var2, n, (Object) zv1Var, (byte) 23);
                        Context context = J.e;
                        FrameLayout frameLayout = new FrameLayout(context);
                        int i10 = p0c.c6;
                        k0c k0cVar2 = J.d;
                        tx9 W2 = p0c.W(p0c.u0(i10, k0cVar2), 0, 12);
                        n1c M3 = r1c.M(i10);
                        frameLayout.setBackground(W2);
                        r1c.j(frameLayout, W2, null, M3, k0cVar2);
                        mf0 mf0Var = new mf0(context);
                        mf0Var.setRoundRadius(bm.M(17.0f));
                        ad0 ad0Var = new ad0((k0c) null);
                        ad0Var.k(d2);
                        mf0Var.g(d2, ad0Var);
                        frameLayout.addView(mf0Var, o6f.d(34, 34.0f, 51, 13.0f, 11.0f, 0.0f, 11.0f));
                        TextView textView = new TextView(context);
                        r1c.X(textView, p0c.d5, k0cVar2);
                        textView.setTextSize(1, 14.0f);
                        textView.setText(V2);
                        textView.setMaxWidth(bm.M(150.0f));
                        textView.setLineSpacing(bm.M(3.0f), 1.0f);
                        frameLayout.addView(textView, o6f.d(-2, -2.0f, 55, 59.0f, 8.0f, 16.0f, 0.0f));
                        frameLayout.setOnClickListener(new sy5(J, kx6Var, (byte) 2));
                        i = -2;
                        J.r(frameLayout, o6f.o(-1, -2));
                        J.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                        J.T(sm0Var, v7e.k(k0cVar), false);
                        J.b0();
                        ViewGroup viewGroup2 = J.H;
                        ws8Var2.S = viewGroup2;
                        viewGroup2.setPivotX(0.0f);
                        ws8Var2.S.setPivotY(0.0f);
                        ts8Var4.addView(ws8Var2.S, o6f.e(i, i, 51));
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        zv1Var.H6(fc7Var, arrayList8, arrayList9, arrayList10);
                        lm1 lm1Var2 = new lm1(zv1Var, (byte) 10);
                        fc7Var2 = ws8Var2.I;
                        ArrayList arrayList11 = zv1Var.getMediaDataController().n;
                        z = zv1Var.z() && !zv1Var.U7() && zv1Var.f == null && fc7Var2.B2() && !((bf2.T(zv1Var.e) && !zv1Var.e.megagroup) || bf2.p0(zv1Var.e) || arrayList11.isEmpty() || !fc7Var2.k.reactions.can_see_list || fc7Var2.u4());
                        if (fc7Var2.u3()) {
                            if (!fc7Var2.u4() && zv1Var.h4 != 5 && !zv1Var.z() && !zv1Var.U7() && fc7Var2.m4()) {
                                if ((r8 = zv1Var.u8) != null) {
                                }
                            }
                            z2 = false;
                        } else {
                            TLRPC.ChatFull N0 = zv1Var.getMessagesController().N0(-fc7Var2.d1());
                            if (N0 != null) {
                                if (zv1Var.z()) {
                                    if (zv1Var.h4 == 5) {
                                        if (zv1Var.U7()) {
                                            if (!fc7Var2.m4()) {
                                                if (N0.available_reactions instanceof TLRPC.TL_chatReactionsNone) {
                                                }
                                            }
                                        }
                                    }
                                }
                                z2 = false;
                            }
                            z2 = true;
                        }
                        boolean z12 = z2;
                        z3 = (!z || zv1Var.U7() || zv1Var.e == null || !fc7Var2.Y3() || !fc7Var2.z4() || fc7Var2.i3() || fc7Var2.x4() || fc7Var2.w4() || fc7Var2.k.media_unread || fc7Var2.P4() || ConnectionsManager.getInstance(zv1Var.getCurrentAccount()).getCurrentTime() - fc7Var2.k.date >= zv1Var.getMessagesController().n4.d1.f() || (!bf2.n0(zv1Var.e) && bf2.T(zv1Var.e)) || (chatFull = zv1Var.u8) == null || chatFull.participants_count > zv1Var.getMessagesController().n4.c1.f() || (fc7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest) || zv1Var.h4 == 3 || !fc7Var2.z() || bf2.p0(zv1Var.e)) ? false : true;
                        if (zv1Var.e != null && !fc7Var2.X3() && bf2.p0(zv1Var.e) && bf2.A(zv1Var.getCurrentAccount(), zv1Var.e, 24)) {
                            long j = zv1Var.e.linked_monoforum_id;
                            fc7Var2.d1();
                        }
                        if (!z && zv1Var.e == null && zv1Var.h == null && (user = zv1Var.f) != null && !moc.D(user) && !moc.B(zv1Var.f) && !moc.u(zv1Var.f)) {
                            user2 = zv1Var.f;
                            if (!user2.bot && !moc.C(user2.id) && (((userFull = zv1Var.v8) == null || !userFull.read_dates_private) && !zv1Var.U7() && fc7Var2.Y3() && fc7Var2.z4() && !fc7Var2.i3() && !fc7Var2.x4() && !fc7Var2.w4() && !fc7Var2.k.media_unread && !fc7Var2.P4() && zv1Var.getConnectionsManager().getCurrentTime() - fc7Var2.k.date < zv1Var.getMessagesController().n4.e1.f() && !(fc7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
                                z4 = true;
                                TLRPC.User user3 = zv1Var.f;
                                boolean z13 = ((user3 == null && (moc.B(user3) || moc.u(zv1Var.f))) || zv1Var.U7() || !fc7Var2.h3() || (fc7Var2.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest)) ? false : true;
                                g16 J2 = g16.J(ts8Var, zv1Var.getResourceProvider(), null, !z || z3);
                                if (z3) {
                                    fc7Var3 = fc7Var2;
                                    zv1Var2 = zv1Var;
                                    g16Var = J2;
                                    z5 = z12;
                                    arrayList = arrayList10;
                                    lm1Var = lm1Var2;
                                    ws8Var3 = ws8Var2;
                                    if (z4) {
                                        g16Var.r(new jd7(ws8Var3.getContext(), 0, fc7Var3, new os8(ws8Var3, (byte) 1), ws8Var3.b), o6f.o(-1, 36));
                                        g16Var.k();
                                    } else if (z13) {
                                        g16Var.r(new jd7(ws8Var3.getContext(), 1, fc7Var3, new os8(ws8Var3, (byte) 2), ws8Var3.b), o6f.o(-1, 36));
                                        g16Var.k();
                                    }
                                } else {
                                    pd7 pd7Var = new pd7(ws8Var2.getContext(), zv1Var.getCurrentAccount(), fc7Var2, zv1Var.e);
                                    FrameLayout frameLayout2 = new FrameLayout(ws8Var2.getContext());
                                    frameLayout2.addView(pd7Var, o6f.c(36.0f, -1));
                                    g16 M4 = J2.M();
                                    c8 c8Var = new c8(0, ws8Var2.b, ws8Var2.getContext(), true, false);
                                    c8Var.setItemHeight(44);
                                    ws8 ws8Var7 = ws8Var2;
                                    c8Var.k(wi6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                                    c8Var.getTextView().setPadding(wi6.a0 ? 0 : bm.M(40.0f), 0, wi6.a0 ? bm.M(40.0f) : 0, 0);
                                    FrameLayout frameLayout3 = new FrameLayout(ws8Var7.getContext());
                                    LinearLayout linearLayout = new LinearLayout(ws8Var7.getContext());
                                    r1c.h(p0c.A8, k0cVar, linearLayout);
                                    linearLayout.setOrientation(1);
                                    zv1 zv1Var5 = zv1Var;
                                    bi9 a2 = pd7Var.a();
                                    frameLayout3.addView(c8Var);
                                    linearLayout.addView(frameLayout3);
                                    z5 = z12;
                                    linearLayout.addView(new l8(ws8Var7.getContext(), k0cVar), o6f.o(-1, 8));
                                    frameLayout3.setOnClickListener(new rs8(J2, (byte) 0));
                                    fc7Var3 = fc7Var2;
                                    arrayList = arrayList10;
                                    lm1Var = lm1Var2;
                                    zv1Var2 = zv1Var5;
                                    ss8 ss8Var = new ss8(ws8Var7, pd7Var, zv1Var2, a2, linearLayout, J2, M4);
                                    g16Var = J2;
                                    ws8Var3 = ws8Var7;
                                    pd7Var.setOnClickListener(ss8Var);
                                    linearLayout.addView(a2, o6f.o(-1, -2));
                                    M4.q(linearLayout);
                                    g16Var.q(frameLayout2);
                                    g16Var.k();
                                }
                                size = arrayList8.size();
                                i2 = 0;
                                while (i2 < size) {
                                    g16Var.b(((Integer) arrayList8.get(i2)).intValue(), (CharSequence) arrayList9.get(i2), new ga5(ws8Var3, lm1Var, ((Integer) arrayList.get(i2)).intValue(), (byte) 28), false);
                                    i2++;
                                    arrayList8 = arrayList8;
                                }
                                g16Var.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                                g16Var.T(sm0Var, v7e.k(k0cVar), false);
                                g16Var.b0();
                                ViewGroup viewGroup3 = g16Var.H;
                                ws8Var3.U = viewGroup3;
                                viewGroup3.setPivotX(0.0f);
                                ws8Var3.U.setPivotY(0.0f);
                                ts8Var4.addView(ws8Var3.U, o6f.e(-2, -2, 51));
                                viewGroup = ws8Var3.U;
                                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                                    ((ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup).setOnSizeChangedListener(new e78(ws8Var3, (byte) 14));
                                    ws8Var3.U.setOnTouchListener(new c7(ws8Var3, (byte) 14));
                                }
                                if (z5) {
                                    ws8Var4 = ws8Var3;
                                    z6 = true;
                                } else {
                                    zv1 zv1Var6 = zv1Var2;
                                    hf9 hf9Var = new hf9((zv1Var2.getUserConfig().e() > zv1Var2.a() ? 1 : (zv1Var2.getUserConfig().e() == zv1Var2.a() ? 0 : -1)) == 0 ? 3 : 0, zv1Var2.getCurrentAccount(), ws8Var3.b, ws8Var3.getContext(), zv1Var6);
                                    hf9Var.a = true;
                                    hf9Var.setPadding(bm.M(4.0f) + (wi6.a0 ? 0 : 24), bm.M(4.0f), bm.M(4.0f) + (wi6.a0 ? 24 : 0), bm.M(22.0f));
                                    ws8Var4 = ws8Var3;
                                    fc7 fc7Var6 = fc7Var3;
                                    hf9Var.setDelegate(new yja(ws8Var4, zv1Var6, fc7Var6, hf9Var, (byte) 13));
                                    ws8Var4.R = hf9Var;
                                    ts8Var4.addView(hf9Var, o6f.e(-2, (int) ((hf9Var.getTopOffset() / bm.p) + 52.0f + 22.0f), 51));
                                    z6 = true;
                                    hf9Var.m(fc7Var6, zv1Var6.u8, true);
                                    ws8Var4.R.setTransitionProgress(1.0f);
                                }
                                ws8Var4.e();
                                ws8Var4.f0 = new su1(this, (byte) 0);
                                ws8Var4.show();
                                return z6;
                            }
                        }
                        z4 = false;
                        TLRPC.User user32 = zv1Var.f;
                        if (user32 == null) {
                        }
                        g16 J22 = g16.J(ts8Var, zv1Var.getResourceProvider(), null, !z || z3);
                        if (z3) {
                        }
                        size = arrayList8.size();
                        i2 = 0;
                        while (i2 < size) {
                        }
                        g16Var.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                        g16Var.T(sm0Var, v7e.k(k0cVar), false);
                        g16Var.b0();
                        ViewGroup viewGroup32 = g16Var.H;
                        ws8Var3.U = viewGroup32;
                        viewGroup32.setPivotX(0.0f);
                        ws8Var3.U.setPivotY(0.0f);
                        ts8Var4.addView(ws8Var3.U, o6f.e(-2, -2, 51));
                        viewGroup = ws8Var3.U;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z5) {
                        }
                        ws8Var4.e();
                        ws8Var4.f0 = new su1(this, (byte) 0);
                        ws8Var4.show();
                        return z6;
                    }
                    sm0Var = sm0Var2;
                } else {
                    ws8Var2 = ws8Var;
                    zv1Var = zv1Var3;
                    ts8Var = ts8Var3;
                    sm0Var = sm0Var2;
                    fc7Var = primaryMessageObject;
                }
                i = -2;
                J.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                J.T(sm0Var, v7e.k(k0cVar), false);
                J.b0();
                ViewGroup viewGroup22 = J.H;
                ws8Var2.S = viewGroup22;
                viewGroup22.setPivotX(0.0f);
                ws8Var2.S.setPivotY(0.0f);
                ts8Var4.addView(ws8Var2.S, o6f.e(i, i, 51));
                ArrayList arrayList82 = new ArrayList();
                ArrayList arrayList92 = new ArrayList();
                ArrayList arrayList102 = new ArrayList();
                zv1Var.H6(fc7Var, arrayList82, arrayList92, arrayList102);
                lm1 lm1Var22 = new lm1(zv1Var, (byte) 10);
                fc7Var2 = ws8Var2.I;
                ArrayList arrayList112 = zv1Var.getMediaDataController().n;
                if (zv1Var.z()) {
                }
                if (fc7Var2.u3()) {
                }
                boolean z122 = z2;
                if (!z) {
                }
                if (zv1Var.e != null) {
                    long j2 = zv1Var.e.linked_monoforum_id;
                    fc7Var2.d1();
                }
                if (!z) {
                    user2 = zv1Var.f;
                    if (!user2.bot) {
                        z4 = true;
                        TLRPC.User user322 = zv1Var.f;
                        if (user322 == null) {
                        }
                        g16 J222 = g16.J(ts8Var, zv1Var.getResourceProvider(), null, !z || z3);
                        if (z3) {
                        }
                        size = arrayList82.size();
                        i2 = 0;
                        while (i2 < size) {
                        }
                        g16Var.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                        g16Var.T(sm0Var, v7e.k(k0cVar), false);
                        g16Var.b0();
                        ViewGroup viewGroup322 = g16Var.H;
                        ws8Var3.U = viewGroup322;
                        viewGroup322.setPivotX(0.0f);
                        ws8Var3.U.setPivotY(0.0f);
                        ts8Var4.addView(ws8Var3.U, o6f.e(-2, -2, 51));
                        viewGroup = ws8Var3.U;
                        if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                        }
                        if (z5) {
                        }
                        ws8Var4.e();
                        ws8Var4.f0 = new su1(this, (byte) 0);
                        ws8Var4.show();
                        return z6;
                    }
                }
                z4 = false;
                TLRPC.User user3222 = zv1Var.f;
                if (user3222 == null) {
                }
                g16 J2222 = g16.J(ts8Var, zv1Var.getResourceProvider(), null, !z || z3);
                if (z3) {
                }
                size = arrayList82.size();
                i2 = 0;
                while (i2 < size) {
                }
                g16Var.W(p0c.p1(0.06f, p0c.u0(p0c.y8, k0cVar)));
                g16Var.T(sm0Var, v7e.k(k0cVar), false);
                g16Var.b0();
                ViewGroup viewGroup3222 = g16Var.H;
                ws8Var3.U = viewGroup3222;
                viewGroup3222.setPivotX(0.0f);
                ws8Var3.U.setPivotY(0.0f);
                ts8Var4.addView(ws8Var3.U, o6f.e(-2, -2, 51));
                viewGroup = ws8Var3.U;
                if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                }
                if (z5) {
                }
                ws8Var4.e();
                ws8Var4.f0 = new su1(this, (byte) 0);
                ws8Var4.show();
                return z6;
            }
        }
        return false;
    }

    @Override // rd2
    public final ryb x2() {
        return this.a.y9;
    }

    @Override // rd2
    public final void y2(yd2 yd2Var) {
        this.a.Ka(yd2Var);
    }

    @Override // rd2
    public final void z(yd2 yd2Var, float f, float f2) {
        zv1 zv1Var = this.a;
        zv1Var.X5(yd2Var, false, false, f, f2, true, false, false);
        zv1Var.B0.getClass();
        zv1Var.Ic(RecyclerView.U(yd2Var));
    }

    @Override // rd2
    public final void z0(yd2 yd2Var, long j) {
        Bundle k = j47.k(j, "user_id");
        e eVar = this.a;
        if (eVar.getMessagesController().C(k, eVar, yd2Var.getMessageObject(), null)) {
            eVar.presentFragment(new zv1(k));
        }
    }
}
