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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ec7(ef7 ef7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = ef7Var;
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
                ef7 ef7Var = (ef7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    hl.d3(new vc7((Object) ef7Var, tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 1));
                    break;
                } else {
                    hl.d3(new lc7((Object) ef7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                ef7 ef7Var2 = (ef7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                qm4 qm4Var = (qm4) obj;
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
                            TLRPC.PhotoSize x = zc4.x(photo.sizes, lq7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                ef7Var2.getFileLoader().getClass();
                                File K = zc4.K(x, null, true, true);
                                ef7Var2.getFileLoader().getClass();
                                zc4.K(fileLocation, null, true, true).renameTo(K);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = jl9.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String k2 = jl9.k(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                lp5.z().N(k, k2, mp5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = zc4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                ef7Var2.getFileLoader().getClass();
                                File K2 = zc4.K(x2, null, true, true);
                                ef7Var2.getFileLoader().getClass();
                                zc4.K(fileLocation2, null, true, true).renameTo(K2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                ef7Var2.getFileLoader().getClass();
                                new File(str).renameTo(zc4.K(videoSize, "mp4", true, true));
                            }
                            ef7Var2.U0(-this.d);
                        }
                    }
                    ef7Var2.Y3(updates, false);
                    hl.d3(new vp6((Object) ef7Var2, (Object) qm4Var, (byte) 29));
                    break;
                }
                break;
            case 2:
                final sya syaVar = (sya) obj5;
                final id idVar = (id) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                hl.d3(new Runnable() { // from class: yva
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
                        fnb fnbVar;
                        TLRPC.Document document2;
                        String str5;
                        fnb fnbVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        sya syaVar2;
                        float f;
                        float f2;
                        boolean z;
                        idVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        sya syaVar3 = sya.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                syaVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        nx0 h = jl9.h(1, syaVar3.J0, syaVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(syaVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        de0 de0Var = new de0(syaVar3.getContext());
                        ImageReceiver imageReceiver = de0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        h3b.d1(imageReceiver, document3, lq7.p2);
                        linearLayout.addView(de0Var, rwe.t(lq7.p2, lq7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(syaVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        vsb.X(textView, xrb.Ji, syaVar3.J0);
                        textView.setTypeface(hl.o());
                        textView.setPadding(hl.M(20.0f), 0, hl.M(20.0f), 0);
                        int M = hl.M(21.0f);
                        int i2 = xrb.Fi;
                        ShapeDrawable b0 = xrb.b0(M, xrb.v0(i2, syaVar3.J0));
                        rsb M2 = vsb.M(i2);
                        trb trbVar = syaVar3.J0;
                        textView.setBackground(b0);
                        vsb.j(textView, b0, M2, null, trbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, rwe.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(syaVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        vsb.X(textView2, xrb.j5, syaVar3.J0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, rwe.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            jl9.q(null, null, 2131749352, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                jl9.q(null, null, 2131749347, new Object[]{str8}, textView2);
                            } else {
                                jl9.q(null, null, 2131749344, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(syaVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(syaVar3, new ni5[1], frameLayout, (byte) 27);
                        fnb fnbVar3 = new fnb(syaVar3.getContext(), syaVar3.J0);
                        frameLayout.addView(fnbVar3, rwe.e(-1, -1, lq7.D1));
                        fnbVar3.g(xd6.M0(2131749348, null), xd6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = xd6.M0(2131749349, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        fnbVar3.g(M0, h3b.a1(false, b00.k(sb3, di0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            fnbVar3.g(xd6.M0(2131749345, null), xd6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                fnbVar = fnbVar3;
                                fnbVar.g(xd6.M0(2131749346, null), di0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    fnbVar2 = fnbVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    hwa hwaVar = new hwa(pVar, new z41[]{(z41) ((cnb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    fnb fnbVar4 = fnbVar;
                                    TableRow f3 = fnbVar4.f(xd6.M0(2131749343, null), di0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", hwaVar, null);
                                    fnbVar2 = fnbVar4;
                                    f3.setOnClickListener(new iwa(hwaVar, (byte) 0));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    hwa hwaVar2 = new hwa(pVar, new z41[]{(z41) ((cnb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = fnbVar2.f(xd6.M0(2131749351, str5), di0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", hwaVar2, null);
                                    f4.setOnClickListener(new iwa(hwaVar2, (byte) 1));
                                }
                                linearLayout.addView(frameLayout, rwe.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    d51 d51Var = new d51(syaVar3.J0, syaVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) xd6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new hm(document2, 1.5f, d51Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) xd6.M0(2131749340, null));
                                    d51Var.i(hl.F2(spannableStringBuilder, false, hl.M(2.0f), hl.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    syaVar2 = syaVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    d51Var.setOnClickListener(new dg(syaVar2, str7, j, (byte) 6));
                                    linearLayout.addView(d51Var, rwe.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    syaVar2 = syaVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    d51 d51Var2 = new d51(syaVar2.J0, syaVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) xd6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new hm(document2, 1.5f, d51Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) xd6.M0(2131749341, str6));
                                    d51Var2.i(hl.F2(spannableStringBuilder2, false, hl.M(f2), hl.M(f)), false, z);
                                    d51Var2.setOnClickListener(new b19(syaVar2, uniqueStarGiftValueInfo, (byte) 18));
                                    linearLayout.addView(d51Var2, rwe.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.O = linearLayout;
                                h.show();
                            }
                            fnbVar3.f(xd6.M0(2131749346, null), di0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + xd6.E(round, ' ') + "%", null, null);
                        }
                        fnbVar = fnbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, rwe.t(-1, -2, 7, 0, 0, 0, 12));
                        if (uniqueStarGiftValueInfo.listed_count <= 0) {
                        }
                        if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                        }
                        h.O = linearLayout;
                        h.show();
                    }
                });
                break;
            default:
                final y8c y8cVar = (y8c) obj5;
                final a77 a77Var = (a77) obj4;
                final w11 w11Var = (w11) obj3;
                final ud8 ud8Var = (ud8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                y8cVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    hl.d3(new Runnable() { // from class: k8c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            ud8 ud8Var2 = ud8Var;
                            w11 w11Var2 = w11Var;
                            String str6 = str5;
                            a77 a77Var2 = a77Var;
                            y8c y8cVar2 = y8cVar;
                            y8cVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = a77Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    y8cVar2.getMessagesStorage().Z1(w11Var2.a, a77Var2.k);
                                    y8cVar2.M.remove(w11Var2);
                                    hl.e3(ud8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = a77Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    y8cVar2.getMessagesStorage().Z1(w11Var2.a, a77Var2.k);
                                    y8cVar2.M.remove(w11Var2);
                                    hl.e3(ud8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        hl.d3(new qh3(y8cVar, a77Var, str5, tL_textWithEntities, arrayList.get(0), w11Var, ud8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        hl.d3(new Runnable() { // from class: k8c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                ud8 ud8Var2 = ud8Var;
                                w11 w11Var2 = w11Var;
                                String str6 = str5;
                                a77 a77Var2 = a77Var;
                                y8c y8cVar2 = y8cVar;
                                y8cVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = a77Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        y8cVar2.getMessagesStorage().Z1(w11Var2.a, a77Var2.k);
                                        y8cVar2.M.remove(w11Var2);
                                        hl.e3(ud8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = a77Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        y8cVar2.getMessagesStorage().Z1(w11Var2.a, a77Var2.k);
                                        y8cVar2.M.remove(w11Var2);
                                        hl.e3(ud8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ ec7(ef7 ef7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, qm4 qm4Var) {
        this.b = ef7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = qm4Var;
    }

    public /* synthetic */ ec7(sya syaVar, id idVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = syaVar;
        this.e = idVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ ec7(y8c y8cVar, a77 a77Var, String str, w11 w11Var, ud8 ud8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = y8cVar;
        this.e = a77Var;
        this.c = str;
        this.f = w11Var;
        this.g = ud8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
