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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ie7(kh7 kh7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = kh7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = tL_channels_updateUsername;
        this.f = runnable2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        boolean z;
        TLRPC.Photo photo;
        boolean z2;
        String str;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                kh7 kh7Var = (kh7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    pl.e3(new ze7((Object) kh7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    pl.e3(new ke7((Object) kh7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                kh7 kh7Var2 = (kh7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                xc5 xc5Var = (xc5) obj;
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
                                kh7Var2.Z3(updates, z);
                                pl.e3(new fd7(kh7Var2, xc5Var, (byte) 1));
                                break;
                            } else {
                                photo = null;
                            }
                        }
                        if (photo != null) {
                            TLRPC.PhotoSize x = ze4.x(photo.sizes, rt7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                z2 = true;
                            } else {
                                kh7Var2.getFileLoader().getClass();
                                File L = ze4.L(x, null, true, true);
                                kh7Var2.getFileLoader().getClass();
                                ze4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = io9.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String k2 = io9.k(sb2, x.location.local_id, "@50_50");
                                z2 = true;
                                kr5.z().O(k, k2, lr5.i(x, photo), true);
                            }
                            TLRPC.PhotoSize x2 = ze4.x(photo.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                kh7Var2.getFileLoader().getClass();
                                File L2 = ze4.L(x2, null, z2, z2);
                                kh7Var2.getFileLoader().getClass();
                                ze4.L(fileLocation2, null, z2, z2).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                kh7Var2.getFileLoader().getClass();
                                new File(str).renameTo(ze4.L(videoSize, "mp4", z2, z2));
                            }
                            kh7Var2.U0(-this.d);
                            z = false;
                            kh7Var2.Z3(updates, z);
                            pl.e3(new fd7(kh7Var2, xc5Var, (byte) 1));
                        }
                    }
                    z = false;
                    kh7Var2.Z3(updates, z);
                    pl.e3(new fd7(kh7Var2, xc5Var, (byte) 1));
                }
                break;
            case 2:
                final d2b d2bVar = (d2b) obj5;
                final qd qdVar = (qd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                pl.e3(new Runnable() { // from class: kza
                    /* JADX WARN: Removed duplicated region for block: B:14:0x021e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0273  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d5  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0376  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x0367  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0264  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        rqb rqbVar;
                        TLRPC.Document document2;
                        String str5;
                        rqb rqbVar2;
                        p pVar;
                        int i2;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        d2b d2bVar2;
                        float f;
                        float f2;
                        boolean z3;
                        qdVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z4 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        d2b d2bVar3 = d2b.this;
                        if (!z4) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                d2bVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        ly0 h = io9.h(1, d2bVar3.H0, d2bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(d2bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(pl.M(16.0f), pl.M(20.0f), pl.M(16.0f), pl.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        bf0 bf0Var = new bf0(d2bVar3.getContext());
                        ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        t6b.e1(imageReceiver, document3, rt7.p2);
                        linearLayout.addView(bf0Var, j0f.t(rt7.p2, rt7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(d2bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        jwb.X(textView, lvb.Ji, d2bVar3.H0);
                        textView.setTypeface(pl.o());
                        textView.setPadding(pl.M(20.0f), 0, pl.M(20.0f), 0);
                        int M = pl.M(21.0f);
                        int i3 = lvb.Fi;
                        ShapeDrawable b0 = lvb.b0(M, lvb.v0(i3, d2bVar3.H0));
                        fwb M2 = jwb.M(i3);
                        hvb hvbVar = d2bVar3.H0;
                        textView.setBackground(b0);
                        jwb.j(textView, b0, M2, null, hvbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, j0f.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(d2bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        jwb.X(textView2, lvb.j5, d2bVar3.H0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, j0f.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z5 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z5) {
                            io9.q(null, null, 2131749352, new Object[]{str7}, textView2);
                        } else {
                            boolean z6 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z6) {
                                io9.q(null, null, 2131749347, new Object[]{str8}, textView2);
                            } else {
                                io9.q(null, null, 2131749344, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(d2bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(d2bVar3, new ok5[1], frameLayout, (byte) 27);
                        rqb rqbVar3 = new rqb(d2bVar3.getContext(), d2bVar3.H0);
                        frameLayout.addView(rqbVar3, j0f.e(-1, -1, rt7.D1));
                        rqbVar3.g(ag6.M0(2131749348, null), ag6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = ag6.M0(2131749349, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        rqbVar3.g(M0, t6b.b1(false, a10.k(sb3, bj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            rqbVar3.g(ag6.M0(2131749345, null), ag6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                rqbVar = rqbVar3;
                                rqbVar.g(ag6.M0(2131749346, null), bj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    rqbVar2 = rqbVar;
                                    pVar = pVar2;
                                    i2 = 1;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    vza vzaVar = new vza(pVar, new x51[]{(x51) ((oqb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    rqb rqbVar4 = rqbVar;
                                    TableRow f3 = rqbVar4.f(ag6.M0(2131749343, null), bj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", vzaVar, null);
                                    rqbVar2 = rqbVar4;
                                    i2 = 1;
                                    f3.setOnClickListener(new dya(vzaVar, (byte) 1));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    x51[] x51VarArr = new x51[i2];
                                    vza vzaVar2 = new vza(pVar, x51VarArr, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = rqbVar2.f(ag6.M0(2131749351, str5), bj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", vzaVar2, null);
                                    x51VarArr[0] = (x51) ((oqb) f4.getChildAt(1)).getChildAt(0);
                                    f4.setOnClickListener(new dya(vzaVar2, (byte) 2));
                                }
                                linearLayout.addView(frameLayout, j0f.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    b61 b61Var = new b61(d2bVar3.H0, d2bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) ag6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new pm(document2, 1.5f, b61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) ag6.M0(2131749340, null));
                                    b61Var.i(pl.G2(spannableStringBuilder, false, pl.M(2.0f), pl.M(1.0f)), false, true);
                                    z3 = true;
                                    charSequence2 = " ";
                                    d2bVar2 = d2bVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    b61Var.setOnClickListener(new lg(d2bVar2, str7, j, (byte) 6));
                                    linearLayout.addView(b61Var, j0f.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    d2bVar2 = d2bVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z3 = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    b61 b61Var2 = new b61(d2bVar2.H0, d2bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) ag6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new pm(document2, 1.5f, b61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) ag6.M0(2131749341, str6));
                                    b61Var2.i(pl.G2(spannableStringBuilder2, false, pl.M(f2), pl.M(f)), false, z3);
                                    b61Var2.setOnClickListener(new o39(d2bVar2, uniqueStarGiftValueInfo, (byte) 20));
                                    linearLayout.addView(b61Var2, j0f.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.N = linearLayout;
                                h.show();
                            }
                            rqbVar3.f(ag6.M0(2131749346, null), bj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + ag6.E(round, ' ') + "%", null, null);
                        }
                        rqbVar = rqbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, j0f.t(-1, -2, 7, 0, 0, 0, 12));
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
                final ncc nccVar = (ncc) obj5;
                final e97 e97Var = (e97) obj4;
                final u21 u21Var = (u21) obj3;
                final xg8 xg8Var = (xg8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                nccVar.getClass();
                boolean z3 = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z3) {
                    final byte b2 = 1;
                    pl.e3(new Runnable() { // from class: ybc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            xg8 xg8Var2 = xg8Var;
                            u21 u21Var2 = u21Var;
                            String str6 = str5;
                            e97 e97Var2 = e97Var;
                            ncc nccVar2 = nccVar;
                            nccVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = e97Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    nccVar2.getMessagesStorage().a2(u21Var2.a, e97Var2.k);
                                    nccVar2.N.remove(u21Var2);
                                    pl.f3(xg8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = e97Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    nccVar2.getMessagesStorage().a2(u21Var2.a, e97Var2.k);
                                    nccVar2.N.remove(u21Var2);
                                    pl.f3(xg8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        pl.e3(new cj3(nccVar, e97Var, str5, tL_textWithEntities, arrayList.get(0), u21Var, xg8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        pl.e3(new Runnable() { // from class: ybc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                xg8 xg8Var2 = xg8Var;
                                u21 u21Var2 = u21Var;
                                String str6 = str5;
                                e97 e97Var2 = e97Var;
                                ncc nccVar2 = nccVar;
                                nccVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = e97Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        nccVar2.getMessagesStorage().a2(u21Var2.a, e97Var2.k);
                                        nccVar2.N.remove(u21Var2);
                                        pl.f3(xg8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = e97Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        nccVar2.getMessagesStorage().a2(u21Var2.a, e97Var2.k);
                                        nccVar2.N.remove(u21Var2);
                                        pl.f3(xg8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ ie7(kh7 kh7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, xc5 xc5Var) {
        this.b = kh7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = xc5Var;
    }

    public /* synthetic */ ie7(d2b d2bVar, qd qdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = d2bVar;
        this.e = qdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ ie7(ncc nccVar, e97 e97Var, String str, u21 u21Var, xg8 xg8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = nccVar;
        this.e = e97Var;
        this.c = str;
        this.f = u21Var;
        this.g = xg8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
