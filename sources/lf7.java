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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ lf7(li7 li7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = li7Var;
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
                li7 li7Var = (li7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    am.f3(new vf7((Object) li7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    am.f3(new rf7((Object) li7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                li7 li7Var2 = (li7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                cb5 cb5Var = (cb5) obj;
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
                            TLRPC.PhotoSize x = gf4.x(photo.sizes, ru7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                li7Var2.getFileLoader().getClass();
                                File L = gf4.L(x, null, true, true);
                                li7Var2.getFileLoader().getClass();
                                gf4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = gp9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String l2 = gp9.l(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                us5.z().O(l, l2, vs5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = gf4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                li7Var2.getFileLoader().getClass();
                                File L2 = gf4.L(x2, null, true, true);
                                li7Var2.getFileLoader().getClass();
                                gf4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                li7Var2.getFileLoader().getClass();
                                new File(str).renameTo(gf4.L(videoSize, "mp4", true, true));
                            }
                            li7Var2.U0(-this.d);
                        }
                    }
                    li7Var2.Z3(updates, false);
                    am.f3(new zd7(li7Var2, cb5Var, (byte) 3));
                    break;
                }
                break;
            case 2:
                final d3b d3bVar = (d3b) obj5;
                final ce ceVar = (ce) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                am.f3(new Runnable() { // from class: i0b
                    /* JADX WARN: Removed duplicated region for block: B:14:0x021e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0273  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d6  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0377  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x0368  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0265  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        qrb qrbVar;
                        TLRPC.Document document2;
                        String str5;
                        qrb qrbVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        d3b d3bVar2;
                        float f;
                        float f2;
                        boolean z;
                        ceVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        d3b d3bVar3 = d3b.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                d3bVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        vy0 h = gp9.h(1, d3bVar3.H0, d3bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(d3bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        lf0 lf0Var = new lf0(d3bVar3.getContext());
                        ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        t7b.f1(imageReceiver, document3, ru7.p2);
                        linearLayout.addView(lf0Var, b1f.t(ru7.p2, ru7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(d3bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        hxb.X(textView, jwb.Hi, d3bVar3.H0);
                        textView.setTypeface(am.o());
                        textView.setPadding(am.M(20.0f), 0, am.M(20.0f), 0);
                        int M = am.M(21.0f);
                        int i2 = jwb.Di;
                        ShapeDrawable b0 = jwb.b0(M, jwb.w0(i2, d3bVar3.H0));
                        dxb M2 = hxb.M(i2);
                        ewb ewbVar = d3bVar3.H0;
                        textView.setBackground(b0);
                        hxb.j(textView, b0, M2, null, ewbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, b1f.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(d3bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        hxb.X(textView2, jwb.j5, d3bVar3.H0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, b1f.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            gp9.r(null, null, 2131749336, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                gp9.r(null, null, 2131749331, new Object[]{str8}, textView2);
                            } else {
                                gp9.r(null, null, 2131749328, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(d3bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(d3bVar3, new xl5[1], frameLayout, (byte) 27);
                        qrb qrbVar3 = new qrb(d3bVar3.getContext(), d3bVar3.H0);
                        frameLayout.addView(qrbVar3, b1f.e(-1, -1, ru7.D1));
                        qrbVar3.g(jh6.M0(2131749332, null), jh6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = jh6.M0(2131749333, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        qrbVar3.g(M0, t7b.c1(false, j10.k(sb3, mj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            qrbVar3.g(jh6.M0(2131749329, null), jh6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                qrbVar = qrbVar3;
                                qrbVar.g(jh6.M0(2131749330, null), mj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    qrbVar2 = qrbVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    t0b t0bVar = new t0b(pVar, new h61[]{(h61) ((nrb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    qrb qrbVar4 = qrbVar;
                                    TableRow f3 = qrbVar4.f(jh6.M0(2131749327, null), mj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", t0bVar, null);
                                    qrbVar2 = qrbVar4;
                                    f3.setOnClickListener(new opa(t0bVar, (byte) 6));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    t0b t0bVar2 = new t0b(pVar, new h61[]{(h61) ((nrb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = qrbVar2.f(jh6.M0(2131749335, str5), mj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", t0bVar2, null);
                                    f4.setOnClickListener(new opa(t0bVar2, (byte) 7));
                                }
                                linearLayout.addView(frameLayout, b1f.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    l61 l61Var = new l61(d3bVar3.H0, d3bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) jh6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new an(document2, 1.5f, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) jh6.M0(2131749324, null));
                                    l61Var.i(am.H2(spannableStringBuilder, false, am.M(2.0f), am.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    d3bVar2 = d3bVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    l61Var.setOnClickListener(new wg(d3bVar2, str7, j, (byte) 6));
                                    linearLayout.addView(l61Var, b1f.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    d3bVar2 = d3bVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    l61 l61Var2 = new l61(d3bVar2.H0, d3bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) jh6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new an(document2, 1.5f, l61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) jh6.M0(2131749325, str6));
                                    l61Var2.i(am.H2(spannableStringBuilder2, false, am.M(f2), am.M(f)), false, z);
                                    l61Var2.setOnClickListener(new gx8(d3bVar2, uniqueStarGiftValueInfo, (byte) 21));
                                    linearLayout.addView(l61Var2, b1f.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.N = linearLayout;
                                h.show();
                            }
                            qrbVar3.f(jh6.M0(2131749330, null), mj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + jh6.E(round, ' ') + "%", null, null);
                        }
                        qrbVar = qrbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, b1f.t(-1, -2, 7, 0, 0, 0, 12));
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
                final hdc hdcVar = (hdc) obj5;
                final ca7 ca7Var = (ca7) obj4;
                final e31 e31Var = (e31) obj3;
                final ai8 ai8Var = (ai8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                hdcVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    am.f3(new Runnable() { // from class: scc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            ai8 ai8Var2 = ai8Var;
                            e31 e31Var2 = e31Var;
                            String str6 = str5;
                            ca7 ca7Var2 = ca7Var;
                            hdc hdcVar2 = hdcVar;
                            hdcVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = ca7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    hdcVar2.getMessagesStorage().a2(e31Var2.a, ca7Var2.k);
                                    hdcVar2.N.remove(e31Var2);
                                    am.g3(ai8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = ca7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    hdcVar2.getMessagesStorage().a2(e31Var2.a, ca7Var2.k);
                                    hdcVar2.N.remove(e31Var2);
                                    am.g3(ai8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        am.f3(new mj3(hdcVar, ca7Var, str5, tL_textWithEntities, arrayList.get(0), e31Var, ai8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        am.f3(new Runnable() { // from class: scc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                ai8 ai8Var2 = ai8Var;
                                e31 e31Var2 = e31Var;
                                String str6 = str5;
                                ca7 ca7Var2 = ca7Var;
                                hdc hdcVar2 = hdcVar;
                                hdcVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = ca7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        hdcVar2.getMessagesStorage().a2(e31Var2.a, ca7Var2.k);
                                        hdcVar2.N.remove(e31Var2);
                                        am.g3(ai8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = ca7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        hdcVar2.getMessagesStorage().a2(e31Var2.a, ca7Var2.k);
                                        hdcVar2.N.remove(e31Var2);
                                        am.g3(ai8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ lf7(li7 li7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, cb5 cb5Var) {
        this.b = li7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = cb5Var;
    }

    public /* synthetic */ lf7(d3b d3bVar, ce ceVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = d3bVar;
        this.e = ceVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ lf7(hdc hdcVar, ca7 ca7Var, String str, e31 e31Var, ai8 ai8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = hdcVar;
        this.e = ca7Var;
        this.c = str;
        this.f = e31Var;
        this.g = ai8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
