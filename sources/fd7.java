// default package

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd7 implements RequestDelegate {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ fd7(fg7 fg7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = fg7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = tL_channels_updateUsername;
        this.f = runnable2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        TLRPC.Photo photo;
        TLRPC.Photo photo2;
        String str;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                fg7 fg7Var = (fg7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    gl.d3(new wd7((Object) fg7Var, tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 1));
                    break;
                } else {
                    gl.d3(new md7((Object) fg7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                fg7 fg7Var2 = (fg7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                ql4 ql4Var = (ql4) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (tL_inputChatPhoto == null) {
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                TLRPC.Update update = updates.updates.get(i);
                                if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewChannelMessage) update).message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                        photo = messageAction.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (update instanceof TL_update.TL_updateNewMessage) {
                                        TLRPC.MessageAction messageAction2 = ((TL_update.TL_updateNewMessage) update).message.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                            photo = messageAction2.photo;
                                            if (!(photo instanceof TLRPC.TL_photo)) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                }
                            } else {
                                photo = null;
                            }
                        }
                        if (photo != null) {
                            TLRPC.PhotoSize x = vd4.x(photo.sizes, nr7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                fg7Var2.getFileLoader().getClass();
                                File L = vd4.L(x, null, true, true);
                                fg7Var2.getFileLoader().getClass();
                                vd4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = mm9.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String k2 = mm9.k(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                iq5.z().N(k, k2, jq5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = vd4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                fg7Var2.getFileLoader().getClass();
                                File L2 = vd4.L(x2, null, true, true);
                                fg7Var2.getFileLoader().getClass();
                                vd4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                fg7Var2.getFileLoader().getClass();
                                new File(str).renameTo(vd4.L(videoSize, "mp4", true, true));
                            }
                            fg7Var2.U0(-this.d);
                        }
                    }
                    fg7Var2.Y3(updates, false);
                    gl.d3(new tq6((Object) fg7Var2, (Object) ql4Var, (byte) 28));
                    break;
                }
                break;
            case 2:
                final wza wzaVar = (wza) obj5;
                final hd hdVar = (hd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                gl.d3(new Runnable() { // from class: cxa
                    /* JADX WARN: Removed duplicated region for block: B:14:0x021e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0272  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d4  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0375  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x0366  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0264  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        kob kobVar;
                        TLRPC.Document document2;
                        String str5;
                        kob kobVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        wza wzaVar2;
                        float f;
                        float f2;
                        boolean z;
                        hdVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        wza wzaVar3 = wza.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                wzaVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        yx0 h = mm9.h(1, wzaVar3.H0, wzaVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(wzaVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        ne0 ne0Var = new ne0(wzaVar3.getContext());
                        ImageReceiver imageReceiver = ne0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        l4b.d1(imageReceiver, document3, nr7.p2);
                        linearLayout.addView(ne0Var, uxe.t(nr7.p2, nr7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(wzaVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        aub.X(textView, ctb.Ji, wzaVar3.H0);
                        textView.setTypeface(gl.o());
                        textView.setPadding(gl.M(20.0f), 0, gl.M(20.0f), 0);
                        int M = gl.M(21.0f);
                        int i2 = ctb.Fi;
                        ShapeDrawable b0 = ctb.b0(M, ctb.v0(i2, wzaVar3.H0));
                        wtb M2 = aub.M(i2);
                        ysb ysbVar = wzaVar3.H0;
                        textView.setBackground(b0);
                        aub.j(textView, b0, M2, null, ysbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, uxe.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(wzaVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        aub.X(textView2, ctb.j5, wzaVar3.H0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, uxe.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            mm9.q(null, null, 2131749352, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                mm9.q(null, null, 2131749347, new Object[]{str8}, textView2);
                            } else {
                                mm9.q(null, null, 2131749344, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(wzaVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(wzaVar3, new lj5[1], frameLayout, (byte) 27);
                        kob kobVar3 = new kob(wzaVar3.getContext(), wzaVar3.H0);
                        frameLayout.addView(kobVar3, uxe.e(-1, -1, nr7.D1));
                        kobVar3.g(ve6.M0(2131749348, null), ve6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = ve6.M0(2131749349, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        kobVar3.g(M0, l4b.a1(false, m00.k(sb3, ni0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            kobVar3.g(ve6.M0(2131749345, null), ve6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                kobVar = kobVar3;
                                kobVar.g(ve6.M0(2131749346, null), ni0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    kobVar2 = kobVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    lxa lxaVar = new lxa(pVar, new k51[]{(k51) ((hob) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    kob kobVar4 = kobVar;
                                    TableRow f3 = kobVar4.f(ve6.M0(2131749343, null), ni0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", lxaVar, null);
                                    kobVar2 = kobVar4;
                                    f3.setOnClickListener(new mxa(lxaVar, (byte) 0));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    lxa lxaVar2 = new lxa(pVar, new k51[]{(k51) ((hob) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = kobVar2.f(ve6.M0(2131749351, str5), ni0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", lxaVar2, null);
                                    f4.setOnClickListener(new mxa(lxaVar2, (byte) 1));
                                }
                                linearLayout.addView(frameLayout, uxe.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    o51 o51Var = new o51(wzaVar3.H0, wzaVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) ve6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new gm(document2, 1.5f, o51Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) ve6.M0(2131749340, null));
                                    o51Var.i(gl.F2(spannableStringBuilder, false, gl.M(2.0f), gl.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    wzaVar2 = wzaVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    o51Var.setOnClickListener(new cg(wzaVar2, str7, j, (byte) 6));
                                    linearLayout.addView(o51Var, uxe.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    wzaVar2 = wzaVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    o51 o51Var2 = new o51(wzaVar2.H0, wzaVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) ve6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new gm(document2, 1.5f, o51Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) ve6.M0(2131749341, str6));
                                    o51Var2.i(gl.F2(spannableStringBuilder2, false, gl.M(f2), gl.M(f)), false, z);
                                    o51Var2.setOnClickListener(new e29(wzaVar2, uniqueStarGiftValueInfo, (byte) 19));
                                    linearLayout.addView(o51Var2, uxe.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.N = linearLayout;
                                h.show();
                            }
                            kobVar3.f(ve6.M0(2131749346, null), ni0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + ve6.E(round, ' ') + "%", null, null);
                        }
                        kobVar = kobVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, uxe.t(-1, -2, 7, 0, 0, 0, 12));
                        if (uniqueStarGiftValueInfo.listed_count <= 0) {
                        }
                        if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                        }
                        h.N = linearLayout;
                        h.show();
                    }
                });
                break;
            default:
                final dac dacVar = (dac) obj5;
                final a87 a87Var = (a87) obj4;
                final h21 h21Var = (h21) obj3;
                final ye8 ye8Var = (ye8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                dacVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    gl.d3(new Runnable() { // from class: p9c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            ye8 ye8Var2 = ye8Var;
                            h21 h21Var2 = h21Var;
                            String str6 = str5;
                            a87 a87Var2 = a87Var;
                            dac dacVar2 = dacVar;
                            dacVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = a87Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    dacVar2.getMessagesStorage().Z1(h21Var2.a, a87Var2.k);
                                    dacVar2.M.remove(h21Var2);
                                    gl.e3(ye8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = a87Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    dacVar2.getMessagesStorage().Z1(h21Var2.a, a87Var2.k);
                                    dacVar2.M.remove(h21Var2);
                                    gl.e3(ye8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        gl.d3(new ji3(dacVar, a87Var, str5, tL_textWithEntities, arrayList.get(0), h21Var, ye8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        gl.d3(new Runnable() { // from class: p9c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                ye8 ye8Var2 = ye8Var;
                                h21 h21Var2 = h21Var;
                                String str6 = str5;
                                a87 a87Var2 = a87Var;
                                dac dacVar2 = dacVar;
                                dacVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = a87Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        dacVar2.getMessagesStorage().Z1(h21Var2.a, a87Var2.k);
                                        dacVar2.M.remove(h21Var2);
                                        gl.e3(ye8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = a87Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        dacVar2.getMessagesStorage().Z1(h21Var2.a, a87Var2.k);
                                        dacVar2.M.remove(h21Var2);
                                        gl.e3(ye8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ fd7(fg7 fg7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, ql4 ql4Var) {
        this.b = fg7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = ql4Var;
    }

    public /* synthetic */ fd7(wza wzaVar, hd hdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = wzaVar;
        this.e = hdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ fd7(dac dacVar, a87 a87Var, String str, h21 h21Var, ye8 ye8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = dacVar;
        this.e = a87Var;
        this.c = str;
        this.f = h21Var;
        this.g = ye8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
