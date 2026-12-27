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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn7 implements RequestDelegate {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ fn7(kq7 kq7Var, long j, String str, Runnable runnable, e eVar, b0d b0dVar, Runnable runnable2) {
        this.b = kq7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = b0dVar;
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
                kq7 kq7Var = (kq7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                b0d b0dVar = (b0d) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    an.h3(new yn7((Object) kq7Var, (Object) tL_error, (Object) eVar, (Object) b0dVar, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    an.h3(new sn7((Object) kq7Var, this.d, (Object) this.c, (Object) runnable, (byte) 16));
                    break;
                }
            case 1:
                kq7 kq7Var2 = (kq7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                lb5 lb5Var = (lb5) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (tL_inputChatPhoto == null) {
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                x9c x9cVar = updates.updates.get(i);
                                if (x9cVar instanceof bdc) {
                                    TLRPC.MessageAction messageAction = ((bdc) x9cVar).message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                        photo = messageAction.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (x9cVar instanceof edc) {
                                        TLRPC.MessageAction messageAction2 = ((edc) x9cVar).message.action;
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
                            TLRPC.PhotoSize y = hk4.y(photo.sizes, e38.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (y == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                kq7Var2.getFileLoader().getClass();
                                File M = hk4.M(y, null, true, true);
                                kq7Var2.getFileLoader().getClass();
                                hk4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String j = ayb.j(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String j2 = ayb.j(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                nz5.z().O(j, j2, oz5.i(y, photo2), true);
                            }
                            TLRPC.PhotoSize y2 = hk4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                kq7Var2.getFileLoader().getClass();
                                File M2 = hk4.M(y2, null, true, true);
                                kq7Var2.getFileLoader().getClass();
                                hk4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                kq7Var2.getFileLoader().getClass();
                                new File(str).renameTo(hk4.M(videoSize, "mp4", true, true));
                            }
                            kq7Var2.W0(-this.d);
                        }
                    }
                    kq7Var2.f4(updates, false);
                    an.h3(new xd7(kq7Var2, lb5Var, (byte) 14));
                    break;
                }
                break;
            case 2:
                final geb gebVar = (geb) obj5;
                final df dfVar = (df) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j3 = this.d;
                an.h3(new Runnable() { // from class: mbb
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
                        wmd wmdVar;
                        TLRPC.Document document2;
                        String str5;
                        wmd wmdVar2;
                        o oVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        geb gebVar2;
                        float f;
                        float f2;
                        boolean z;
                        dfVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        geb gebVar3 = geb.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                gebVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        d01 h = de9.h(1, gebVar3.K0, gebVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(gebVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(an.M(16.0f), an.M(20.0f), an.M(16.0f), an.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        vg0 vg0Var = new vg0(gebVar3.getContext());
                        ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        wib.m1(imageReceiver, document3, e38.p2);
                        linearLayout.addView(vg0Var, tzg.t(e38.p2, e38.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(gebVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        qsd.X(textView, ord.Bi, gebVar3.K0);
                        textView.setTypeface(an.o());
                        textView.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
                        int M3 = an.M(21.0f);
                        int i2 = ord.xi;
                        ShapeDrawable Z = ord.Z(M3, ord.u0(i2, gebVar3.K0));
                        msd M4 = qsd.M(i2);
                        krd krdVar = gebVar3.K0;
                        textView.setBackground(Z);
                        qsd.j(textView, Z, M4, null, krdVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, tzg.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(gebVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        qsd.X(textView2, ord.d5, gebVar3.K0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, tzg.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            de9.q(null, null, 2131749249, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                de9.q(null, null, 2131749244, new Object[]{str8}, textView2);
                            } else {
                                de9.q(null, null, 2131749241, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(gebVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        o oVar2 = new o(gebVar3, new ns5[1], frameLayout, (byte) 28);
                        wmd wmdVar3 = new wmd(gebVar3.getContext(), gebVar3.K0);
                        frameLayout.addView(wmdVar3, tzg.e(-1, -1, e38.D1));
                        wmdVar3.g(qo6.M0(2131749245, null), qo6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = qo6.M0(2131749246, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        wmdVar3.g(M0, wib.j1(false, w50.k(sb3, vk0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            wmdVar3.g(qo6.M0(2131749242, null), qo6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                wmdVar = wmdVar3;
                                wmdVar.g(qo6.M0(2131749243, null), vk0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    wmdVar2 = wmdVar;
                                    oVar = oVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    oVar = oVar2;
                                    sbb sbbVar = new sbb(oVar, new v71[]{(v71) ((tmd) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    wmd wmdVar4 = wmdVar;
                                    TableRow f3 = wmdVar4.f(qo6.M0(2131749240, null), vk0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", sbbVar, null);
                                    wmdVar2 = wmdVar4;
                                    f3.setOnClickListener(new nta(sbbVar, (byte) 9));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    sbb sbbVar2 = new sbb(oVar, new v71[]{(v71) ((tmd) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = wmdVar2.f(qo6.M0(2131749248, str5), vk0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", sbbVar2, null);
                                    f4.setOnClickListener(new nta(sbbVar2, (byte) 10));
                                }
                                linearLayout.addView(frameLayout, tzg.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z71 z71Var = new z71(gebVar3.K0, gebVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) qo6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new ao(document2, 1.5f, z71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) qo6.M0(2131749237, null));
                                    z71Var.i(an.J2(spannableStringBuilder, false, an.M(2.0f), an.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    gebVar2 = gebVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    z71Var.setOnClickListener(new xh(gebVar2, str7, j3, (byte) 6));
                                    linearLayout.addView(z71Var, tzg.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    gebVar2 = gebVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    z71 z71Var2 = new z71(gebVar2.K0, gebVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) qo6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new ao(document2, 1.5f, z71Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) qo6.M0(2131749238, str6));
                                    z71Var2.i(an.J2(spannableStringBuilder2, false, an.M(f2), an.M(f)), false, z);
                                    z71Var2.setOnClickListener(new n69(gebVar2, uniqueStarGiftValueInfo, (byte) 22));
                                    linearLayout.addView(z71Var2, tzg.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.Q = linearLayout;
                                h.show();
                            }
                            wmdVar3.f(qo6.M0(2131749243, null), vk0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + qo6.E(round, ' ') + "%", null, null);
                        }
                        wmdVar = wmdVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, tzg.t(-1, -2, 7, 0, 0, 0, 12));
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
                final l9e l9eVar = (l9e) obj5;
                final vh7 vh7Var = (vh7) obj4;
                final q41 q41Var = (q41) obj3;
                final gr8 gr8Var = (gr8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                l9eVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j4 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    an.h3(new Runnable() { // from class: w8e
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j5 = j4;
                            gr8 gr8Var2 = gr8Var;
                            q41 q41Var2 = q41Var;
                            String str6 = str5;
                            vh7 vh7Var2 = vh7Var;
                            l9e l9eVar2 = l9eVar;
                            l9eVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = vh7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    l9eVar2.getMessagesStorage().d2(q41Var2.a, vh7Var2.k);
                                    l9eVar2.R.remove(q41Var2);
                                    an.i3(gr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                    break;
                                default:
                                    TLRPC.Message message2 = vh7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    l9eVar2.getMessagesStorage().d2(q41Var2.a, vh7Var2.k);
                                    l9eVar2.R.remove(q41Var2);
                                    an.i3(gr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        an.h3(new in3(l9eVar, vh7Var, str5, tL_textWithEntities, arrayList.get(0), q41Var, gr8Var, j4));
                        break;
                    } else {
                        final byte b3 = 0;
                        an.h3(new Runnable() { // from class: w8e
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j5 = j4;
                                gr8 gr8Var2 = gr8Var;
                                q41 q41Var2 = q41Var;
                                String str6 = str5;
                                vh7 vh7Var2 = vh7Var;
                                l9e l9eVar2 = l9eVar;
                                l9eVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = vh7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        l9eVar2.getMessagesStorage().d2(q41Var2.a, vh7Var2.k);
                                        l9eVar2.R.remove(q41Var2);
                                        an.i3(gr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = vh7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        l9eVar2.getMessagesStorage().d2(q41Var2.a, vh7Var2.k);
                                        l9eVar2.R.remove(q41Var2);
                                        an.i3(gr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j5)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ fn7(kq7 kq7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, lb5 lb5Var) {
        this.b = kq7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = lb5Var;
    }

    public /* synthetic */ fn7(geb gebVar, df dfVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = gebVar;
        this.e = dfVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ fn7(l9e l9eVar, vh7 vh7Var, String str, q41 q41Var, gr8 gr8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = l9eVar;
        this.e = vh7Var;
        this.c = str;
        this.f = q41Var;
        this.g = gr8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
