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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ cb7(ce7 ce7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = ce7Var;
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
                ce7 ce7Var = (ce7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    gl.d3(new tb7((Object) ce7Var, tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 1));
                    break;
                } else {
                    gl.d3(new jb7((Object) ce7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                ce7 ce7Var2 = (ce7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                lm4 lm4Var = (lm4) obj;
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
                            TLRPC.PhotoSize x = tc4.x(photo.sizes, ep7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                ce7Var2.getFileLoader().getClass();
                                File K = tc4.K(x, null, true, true);
                                ce7Var2.getFileLoader().getClass();
                                tc4.K(fileLocation, null, true, true).renameTo(K);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = ck9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String l2 = ck9.l(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                ho5.z().N(l, l2, io5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = tc4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                ce7Var2.getFileLoader().getClass();
                                File K2 = tc4.K(x2, null, true, true);
                                ce7Var2.getFileLoader().getClass();
                                tc4.K(fileLocation2, null, true, true).renameTo(K2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                ce7Var2.getFileLoader().getClass();
                                new File(str).renameTo(tc4.K(videoSize, "mp4", true, true));
                            }
                            ce7Var2.U0(-this.d);
                        }
                    }
                    ce7Var2.Y3(updates, false);
                    gl.d3(new ro6((Object) ce7Var2, (Object) lm4Var, (byte) 28));
                    break;
                }
                break;
            case 2:
                final kxa kxaVar = (kxa) obj5;
                final hd hdVar = (hd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                gl.d3(new Runnable() { // from class: qua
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
                        xlb xlbVar;
                        TLRPC.Document document2;
                        String str5;
                        xlb xlbVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        kxa kxaVar2;
                        float f;
                        float f2;
                        boolean z;
                        hdVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        kxa kxaVar3 = kxa.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                kxaVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        nx0 h = ck9.h(1, kxaVar3.J0, kxaVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(kxaVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(gl.M(16.0f), gl.M(20.0f), gl.M(16.0f), gl.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        de0 de0Var = new de0(kxaVar3.getContext());
                        ImageReceiver imageReceiver = de0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        b2b.d1(imageReceiver, document3, ep7.p2);
                        linearLayout.addView(de0Var, que.t(ep7.p2, ep7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(kxaVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        nrb.X(textView, pqb.Ji, kxaVar3.J0);
                        textView.setTypeface(gl.o());
                        textView.setPadding(gl.M(20.0f), 0, gl.M(20.0f), 0);
                        int M = gl.M(21.0f);
                        int i2 = pqb.Fi;
                        ShapeDrawable b0 = pqb.b0(M, pqb.v0(i2, kxaVar3.J0));
                        jrb M2 = nrb.M(i2);
                        kqb kqbVar = kxaVar3.J0;
                        textView.setBackground(b0);
                        nrb.j(textView, b0, M2, null, kqbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, que.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(kxaVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        nrb.X(textView2, pqb.j5, kxaVar3.J0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, que.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            ck9.r(null, null, 2131749352, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                ck9.r(null, null, 2131749347, new Object[]{str8}, textView2);
                            } else {
                                ck9.r(null, null, 2131749344, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(kxaVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(kxaVar3, new jh5[1], frameLayout, (byte) 27);
                        xlb xlbVar3 = new xlb(kxaVar3.getContext(), kxaVar3.J0);
                        frameLayout.addView(xlbVar3, que.e(-1, -1, ep7.D1));
                        xlbVar3.g(sc6.M0(2131749348, null), sc6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = sc6.M0(2131749349, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        xlbVar3.g(M0, b2b.a1(false, b00.k(sb3, di0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            xlbVar3.g(sc6.M0(2131749345, null), sc6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                xlbVar = xlbVar3;
                                xlbVar.g(sc6.M0(2131749346, null), di0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    xlbVar2 = xlbVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    zua zuaVar = new zua(pVar, new z41[]{(z41) ((ulb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    xlb xlbVar4 = xlbVar;
                                    TableRow f3 = xlbVar4.f(sc6.M0(2131749343, null), di0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", zuaVar, null);
                                    xlbVar2 = xlbVar4;
                                    f3.setOnClickListener(new ava(zuaVar, (byte) 0));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    zua zuaVar2 = new zua(pVar, new z41[]{(z41) ((ulb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = xlbVar2.f(sc6.M0(2131749351, str5), di0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", zuaVar2, null);
                                    f4.setOnClickListener(new ava(zuaVar2, (byte) 1));
                                }
                                linearLayout.addView(frameLayout, que.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    d51 d51Var = new d51(kxaVar3.J0, kxaVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) sc6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new gm(document2, 1.5f, d51Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) sc6.M0(2131749340, null));
                                    d51Var.i(gl.F2(spannableStringBuilder, false, gl.M(2.0f), gl.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    kxaVar2 = kxaVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    d51Var.setOnClickListener(new cg(kxaVar2, str7, j, (byte) 6));
                                    linearLayout.addView(d51Var, que.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    kxaVar2 = kxaVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    d51 d51Var2 = new d51(kxaVar2.J0, kxaVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) sc6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new gm(document2, 1.5f, d51Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) sc6.M0(2131749341, str6));
                                    d51Var2.i(gl.F2(spannableStringBuilder2, false, gl.M(f2), gl.M(f)), false, z);
                                    d51Var2.setOnClickListener(new sz8(kxaVar2, uniqueStarGiftValueInfo, (byte) 18));
                                    linearLayout.addView(d51Var2, que.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.O = linearLayout;
                                h.show();
                            }
                            xlbVar3.f(sc6.M0(2131749346, null), di0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + sc6.E(round, ' ') + "%", null, null);
                        }
                        xlbVar = xlbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, que.t(-1, -2, 7, 0, 0, 0, 12));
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
                final r7c r7cVar = (r7c) obj5;
                final y57 y57Var = (y57) obj4;
                final w11 w11Var = (w11) obj3;
                final nc8 nc8Var = (nc8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                r7cVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    gl.d3(new Runnable() { // from class: d7c
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            nc8 nc8Var2 = nc8Var;
                            w11 w11Var2 = w11Var;
                            String str6 = str5;
                            y57 y57Var2 = y57Var;
                            r7c r7cVar2 = r7cVar;
                            r7cVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = y57Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    r7cVar2.getMessagesStorage().Z1(w11Var2.a, y57Var2.k);
                                    r7cVar2.M.remove(w11Var2);
                                    gl.e3(nc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = y57Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    r7cVar2.getMessagesStorage().Z1(w11Var2.a, y57Var2.k);
                                    r7cVar2.M.remove(w11Var2);
                                    gl.e3(nc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        gl.d3(new nh3(r7cVar, y57Var, str5, tL_textWithEntities, arrayList.get(0), w11Var, nc8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        gl.d3(new Runnable() { // from class: d7c
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                nc8 nc8Var2 = nc8Var;
                                w11 w11Var2 = w11Var;
                                String str6 = str5;
                                y57 y57Var2 = y57Var;
                                r7c r7cVar2 = r7cVar;
                                r7cVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = y57Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        r7cVar2.getMessagesStorage().Z1(w11Var2.a, y57Var2.k);
                                        r7cVar2.M.remove(w11Var2);
                                        gl.e3(nc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = y57Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        r7cVar2.getMessagesStorage().Z1(w11Var2.a, y57Var2.k);
                                        r7cVar2.M.remove(w11Var2);
                                        gl.e3(nc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ cb7(ce7 ce7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, lm4 lm4Var) {
        this.b = ce7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = lm4Var;
    }

    public /* synthetic */ cb7(kxa kxaVar, hd hdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = kxaVar;
        this.e = hdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ cb7(r7c r7cVar, y57 y57Var, String str, w11 w11Var, nc8 nc8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = r7cVar;
        this.e = y57Var;
        this.c = str;
        this.f = w11Var;
        this.g = nc8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
