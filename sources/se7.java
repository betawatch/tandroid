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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class se7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ se7(qh7 qh7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = qh7Var;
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
        byte b2 = 0;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                qh7 qh7Var = (qh7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    ul.e3(new cf7((Object) qh7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    ul.e3(new ye7((Object) qh7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                qh7 qh7Var2 = (qh7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                dd5 dd5Var = (dd5) obj;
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
                            TLRPC.PhotoSize x = df4.x(photo.sizes, yt7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                qh7Var2.getFileLoader().getClass();
                                File L = df4.L(x, null, true, true);
                                qh7Var2.getFileLoader().getClass();
                                df4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = to9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String l2 = to9.l(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                rr5.z().O(l, l2, sr5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = df4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                qh7Var2.getFileLoader().getClass();
                                File L2 = df4.L(x2, null, true, true);
                                qh7Var2.getFileLoader().getClass();
                                df4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                qh7Var2.getFileLoader().getClass();
                                new File(str).renameTo(df4.L(videoSize, "mp4", true, true));
                            }
                            qh7Var2.U0(-this.d);
                        }
                    }
                    qh7Var2.Z3(updates, false);
                    ul.e3(new od7(qh7Var2, dd5Var, b2));
                    break;
                }
                break;
            case 2:
                final m2b m2bVar = (m2b) obj5;
                final wd wdVar = (wd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                ul.e3(new Runnable() { // from class: tza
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
                        zqb zqbVar;
                        TLRPC.Document document2;
                        String str5;
                        zqb zqbVar2;
                        p pVar;
                        int i2;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        m2b m2bVar2;
                        float f;
                        float f2;
                        boolean z;
                        wdVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        m2b m2bVar3 = m2b.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                m2bVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        qy0 h = to9.h(1, m2bVar3.H0, m2bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(m2bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(ul.M(16.0f), ul.M(20.0f), ul.M(16.0f), ul.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        gf0 gf0Var = new gf0(m2bVar3.getContext());
                        ImageReceiver imageReceiver = gf0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        c7b.e1(imageReceiver, document3, yt7.p2);
                        linearLayout.addView(gf0Var, n0f.t(yt7.p2, yt7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(m2bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        qwb.X(textView, svb.Hi, m2bVar3.H0);
                        textView.setTypeface(ul.o());
                        textView.setPadding(ul.M(20.0f), 0, ul.M(20.0f), 0);
                        int M = ul.M(21.0f);
                        int i3 = svb.Di;
                        ShapeDrawable b0 = svb.b0(M, svb.w0(i3, m2bVar3.H0));
                        mwb M2 = qwb.M(i3);
                        nvb nvbVar = m2bVar3.H0;
                        textView.setBackground(b0);
                        qwb.j(textView, b0, M2, null, nvbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, n0f.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(m2bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        qwb.X(textView2, svb.j5, m2bVar3.H0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, n0f.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            to9.r(null, null, 2131749353, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                to9.r(null, null, 2131749348, new Object[]{str8}, textView2);
                            } else {
                                to9.r(null, null, 2131749345, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(m2bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(m2bVar3, new uk5[1], frameLayout, (byte) 27);
                        zqb zqbVar3 = new zqb(m2bVar3.getContext(), m2bVar3.H0);
                        frameLayout.addView(zqbVar3, n0f.e(-1, -1, yt7.D1));
                        zqbVar3.g(fg6.M0(2131749349, null), fg6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = fg6.M0(2131749350, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        zqbVar3.g(M0, c7b.b1(false, f10.k(sb3, gj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            zqbVar3.g(fg6.M0(2131749346, null), fg6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                zqbVar = zqbVar3;
                                zqbVar.g(fg6.M0(2131749347, null), gj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    zqbVar2 = zqbVar;
                                    pVar = pVar2;
                                    i2 = 1;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    e0b e0bVar = new e0b(pVar, new c61[]{(c61) ((wqb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    zqb zqbVar4 = zqbVar;
                                    TableRow f3 = zqbVar4.f(fg6.M0(2131749344, null), gj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", e0bVar, null);
                                    zqbVar2 = zqbVar4;
                                    i2 = 1;
                                    f3.setOnClickListener(new mya(e0bVar, (byte) 1));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    c61[] c61VarArr = new c61[i2];
                                    e0b e0bVar2 = new e0b(pVar, c61VarArr, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = zqbVar2.f(fg6.M0(2131749352, str5), gj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", e0bVar2, null);
                                    c61VarArr[0] = (c61) ((wqb) f4.getChildAt(1)).getChildAt(0);
                                    f4.setOnClickListener(new mya(e0bVar2, (byte) 2));
                                }
                                linearLayout.addView(frameLayout, n0f.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    g61 g61Var = new g61(m2bVar3.H0, m2bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) fg6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new um(document2, 1.5f, g61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) fg6.M0(2131749341, null));
                                    g61Var.i(ul.G2(spannableStringBuilder, false, ul.M(2.0f), ul.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    m2bVar2 = m2bVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    g61Var.setOnClickListener(new rg(m2bVar2, str7, j, (byte) 6));
                                    linearLayout.addView(g61Var, n0f.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    m2bVar2 = m2bVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    g61 g61Var2 = new g61(m2bVar2.H0, m2bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) fg6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new um(document2, 1.5f, g61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) fg6.M0(2131749342, str6));
                                    g61Var2.i(ul.G2(spannableStringBuilder2, false, ul.M(f2), ul.M(f)), false, z);
                                    g61Var2.setOnClickListener(new x39(m2bVar2, uniqueStarGiftValueInfo, (byte) 20));
                                    linearLayout.addView(g61Var2, n0f.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.N = linearLayout;
                                h.show();
                            }
                            zqbVar3.f(fg6.M0(2131749347, null), gj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + fg6.E(round, ' ') + "%", null, null);
                        }
                        zqbVar = zqbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, n0f.t(-1, -2, 7, 0, 0, 0, 12));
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
                final tcc tccVar = (tcc) obj5;
                final k97 k97Var = (k97) obj4;
                final z21 z21Var = (z21) obj3;
                final eh8 eh8Var = (eh8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                tccVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b3 = 1;
                    ul.e3(new Runnable() { // from class: ecc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b4 = b3;
                            long j3 = j2;
                            eh8 eh8Var2 = eh8Var;
                            z21 z21Var2 = z21Var;
                            String str6 = str5;
                            k97 k97Var2 = k97Var;
                            tcc tccVar2 = tccVar;
                            tccVar2.getClass();
                            switch (b4) {
                                case 0:
                                    TLRPC.Message message = k97Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    tccVar2.getMessagesStorage().a2(z21Var2.a, k97Var2.k);
                                    tccVar2.N.remove(z21Var2);
                                    ul.f3(eh8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = k97Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    tccVar2.getMessagesStorage().a2(z21Var2.a, k97Var2.k);
                                    tccVar2.N.remove(z21Var2);
                                    ul.f3(eh8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        ul.e3(new ij3(tccVar, k97Var, str5, tL_textWithEntities, arrayList.get(0), z21Var, eh8Var, j2));
                        break;
                    } else {
                        final byte b4 = 0;
                        ul.e3(new Runnable() { // from class: ecc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                long j3 = j2;
                                eh8 eh8Var2 = eh8Var;
                                z21 z21Var2 = z21Var;
                                String str6 = str5;
                                k97 k97Var2 = k97Var;
                                tcc tccVar2 = tccVar;
                                tccVar2.getClass();
                                switch (b42) {
                                    case 0:
                                        TLRPC.Message message = k97Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        tccVar2.getMessagesStorage().a2(z21Var2.a, k97Var2.k);
                                        tccVar2.N.remove(z21Var2);
                                        ul.f3(eh8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = k97Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        tccVar2.getMessagesStorage().a2(z21Var2.a, k97Var2.k);
                                        tccVar2.N.remove(z21Var2);
                                        ul.f3(eh8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ se7(qh7 qh7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, dd5 dd5Var) {
        this.b = qh7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = dd5Var;
    }

    public /* synthetic */ se7(m2b m2bVar, wd wdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = m2bVar;
        this.e = wdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ se7(tcc tccVar, k97 k97Var, String str, z21 z21Var, eh8 eh8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = tccVar;
        this.e = k97Var;
        this.c = str;
        this.f = z21Var;
        this.g = eh8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
