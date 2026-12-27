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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ qm7(wp7 wp7Var, long j, String str, Runnable runnable, e eVar, tyc tycVar, Runnable runnable2) {
        this.b = wp7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = tycVar;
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
                wp7 wp7Var = (wp7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                tyc tycVar = (tyc) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    an.h3(new jn7((Object) wp7Var, (Object) tL_error, (Object) eVar, (Object) tycVar, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    an.h3(new dn7((Object) wp7Var, this.d, (Object) this.c, (Object) runnable, (byte) 16));
                    break;
                }
            case 1:
                wp7 wp7Var2 = (wp7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                kb5 kb5Var = (kb5) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (tL_inputChatPhoto == null) {
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                p8c p8cVar = updates.updates.get(i);
                                if (p8cVar instanceof tbc) {
                                    TLRPC.MessageAction messageAction = ((tbc) p8cVar).message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                        photo = messageAction.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (p8cVar instanceof wbc) {
                                        TLRPC.MessageAction messageAction2 = ((wbc) p8cVar).message.action;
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
                            TLRPC.PhotoSize y = gk4.y(photo.sizes, q28.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (y == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                wp7Var2.getFileLoader().getClass();
                                File M = gk4.M(y, null, true, true);
                                wp7Var2.getFileLoader().getClass();
                                gk4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String j = uwb.j(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String j2 = uwb.j(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                lz5.z().O(j, j2, mz5.i(y, photo2), true);
                            }
                            TLRPC.PhotoSize y2 = gk4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                wp7Var2.getFileLoader().getClass();
                                File M2 = gk4.M(y2, null, true, true);
                                wp7Var2.getFileLoader().getClass();
                                gk4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                wp7Var2.getFileLoader().getClass();
                                new File(str).renameTo(gk4.M(videoSize, "mp4", true, true));
                            }
                            wp7Var2.W0(-this.d);
                        }
                    }
                    wp7Var2.f4(updates, false);
                    an.h3(new md7(wp7Var2, kb5Var, (byte) 13));
                    break;
                }
                break;
            case 2:
                final hdb hdbVar = (hdb) obj5;
                final df dfVar = (df) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j3 = this.d;
                an.h3(new Runnable() { // from class: mab
                    /* JADX WARN: Removed duplicated region for block: B:14:0x021e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0274  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d8  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0379  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x036a  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0266  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        nld nldVar;
                        TLRPC.Document document2;
                        String str5;
                        nld nldVar2;
                        o oVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        hdb hdbVar2;
                        float f;
                        float f2;
                        boolean z;
                        dfVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        hdb hdbVar3 = hdb.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                hdbVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        d01 h = dd9.h(1, hdbVar3.K0, hdbVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(hdbVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        vg0 vg0Var = new vg0(hdbVar3.getContext());
                        ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        xhb.m1(imageReceiver, document3, q28.p2);
                        linearLayout.addView(vg0Var, hyg.t(q28.p2, q28.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(hdbVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        hrd.X(textView, fqd.Bi, hdbVar3.K0);
                        textView.setTypeface(an.o());
                        textView.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
                        int M3 = an.M(21.0f);
                        int i2 = fqd.xi;
                        ShapeDrawable Z = fqd.Z(M3, fqd.u0(i2, hdbVar3.K0));
                        drd M4 = hrd.M(i2);
                        bqd bqdVar = hdbVar3.K0;
                        textView.setBackground(Z);
                        hrd.j(textView, Z, M4, null, bqdVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, hyg.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(hdbVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        hrd.X(textView2, fqd.d5, hdbVar3.K0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, hyg.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            dd9.q(null, null, 2131749249, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                dd9.q(null, null, 2131749244, new Object[]{str8}, textView2);
                            } else {
                                dd9.q(null, null, 2131749241, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(hdbVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        o oVar2 = new o(hdbVar3, new ls5[1], frameLayout, (byte) 28);
                        nld nldVar3 = new nld(hdbVar3.getContext(), hdbVar3.K0);
                        frameLayout.addView(nldVar3, hyg.e(-1, -1, q28.D1));
                        nldVar3.g(oo6.M0(2131749245, null), oo6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = oo6.M0(2131749246, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        nldVar3.g(M0, xhb.j1(false, w50.k(sb3, vk0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            nldVar3.g(oo6.M0(2131749242, null), oo6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                nldVar = nldVar3;
                                nldVar.g(oo6.M0(2131749243, null), vk0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    nldVar2 = nldVar;
                                    oVar = oVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    oVar = oVar2;
                                    sab sabVar = new sab(oVar, new u71[]{(u71) ((kld) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    nld nldVar4 = nldVar;
                                    TableRow f3 = nldVar4.f(oo6.M0(2131749240, null), vk0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", sabVar, null);
                                    nldVar2 = nldVar4;
                                    f3.setOnClickListener(new nsa(sabVar, (byte) 9));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    sab sabVar2 = new sab(oVar, new u71[]{(u71) ((kld) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = nldVar2.f(oo6.M0(2131749248, str5), vk0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", sabVar2, null);
                                    f4.setOnClickListener(new nsa(sabVar2, (byte) 10));
                                }
                                linearLayout.addView(frameLayout, hyg.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    y71 y71Var = new y71(hdbVar3.K0, hdbVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) oo6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new ao(document2, 1.5f, y71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) oo6.M0(2131749237, null));
                                    y71Var.i(an.J2(spannableStringBuilder, false, an.M(2.0f), an.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    hdbVar2 = hdbVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    y71Var.setOnClickListener(new xh(hdbVar2, str7, j3, (byte) 6));
                                    linearLayout.addView(y71Var, hyg.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    hdbVar2 = hdbVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    y71 y71Var2 = new y71(hdbVar2.K0, hdbVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) oo6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new ao(document2, 1.5f, y71Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) oo6.M0(2131749238, str6));
                                    y71Var2.i(an.J2(spannableStringBuilder2, false, an.M(f2), an.M(f)), false, z);
                                    y71Var2.setOnClickListener(new o59(hdbVar2, uniqueStarGiftValueInfo, (byte) 22));
                                    linearLayout.addView(y71Var2, hyg.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.Q = linearLayout;
                                h.show();
                            }
                            nldVar3.f(oo6.M0(2131749243, null), vk0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + oo6.E(round, ' ') + "%", null, null);
                        }
                        nldVar = nldVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, hyg.t(-1, -2, 7, 0, 0, 0, 12));
                        if (uniqueStarGiftValueInfo.listed_count <= 0) {
                        }
                        if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                        }
                        h.Q = linearLayout;
                        h.show();
                    }
                });
                break;
            default:
                final z7e z7eVar = (z7e) obj5;
                final hh7 hh7Var = (hh7) obj4;
                final p41 p41Var = (p41) obj3;
                final gq8 gq8Var = (gq8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                z7eVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j4 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    an.h3(new Runnable() { // from class: k7e
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j5 = j4;
                            gq8 gq8Var2 = gq8Var;
                            p41 p41Var2 = p41Var;
                            String str6 = str5;
                            hh7 hh7Var2 = hh7Var;
                            z7e z7eVar2 = z7eVar;
                            z7eVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = hh7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    z7eVar2.getMessagesStorage().d2(p41Var2.a, hh7Var2.k);
                                    z7eVar2.R.remove(p41Var2);
                                    an.i3(gq8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                    break;
                                default:
                                    TLRPC.Message message2 = hh7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    z7eVar2.getMessagesStorage().d2(p41Var2.a, hh7Var2.k);
                                    z7eVar2.R.remove(p41Var2);
                                    an.i3(gq8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        an.h3(new hn3(z7eVar, hh7Var, str5, tL_textWithEntities, arrayList.get(0), p41Var, gq8Var, j4));
                        break;
                    } else {
                        final byte b3 = 0;
                        an.h3(new Runnable() { // from class: k7e
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j5 = j4;
                                gq8 gq8Var2 = gq8Var;
                                p41 p41Var2 = p41Var;
                                String str6 = str5;
                                hh7 hh7Var2 = hh7Var;
                                z7e z7eVar2 = z7eVar;
                                z7eVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = hh7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        z7eVar2.getMessagesStorage().d2(p41Var2.a, hh7Var2.k);
                                        z7eVar2.R.remove(p41Var2);
                                        an.i3(gq8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = hh7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        z7eVar2.getMessagesStorage().d2(p41Var2.a, hh7Var2.k);
                                        z7eVar2.R.remove(p41Var2);
                                        an.i3(gq8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ qm7(wp7 wp7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, kb5 kb5Var) {
        this.b = wp7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = kb5Var;
    }

    public /* synthetic */ qm7(hdb hdbVar, df dfVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = hdbVar;
        this.e = dfVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ qm7(z7e z7eVar, hh7 hh7Var, String str, p41 p41Var, gq8 gq8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = z7eVar;
        this.e = hh7Var;
        this.c = str;
        this.f = p41Var;
        this.g = gq8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
