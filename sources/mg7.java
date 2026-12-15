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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mg7 implements RequestDelegate {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ mg7(mj7 mj7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = mj7Var;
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
                mj7 mj7Var = (mj7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    bm.f3(new wg7((Object) mj7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    bm.f3(new sg7((Object) mj7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                mj7 mj7Var2 = (mj7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                xb5 xb5Var = (xb5) obj;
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
                            TLRPC.PhotoSize x = xf4.x(photo.sizes, sv7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                mj7Var2.getFileLoader().getClass();
                                File L = xf4.L(x, null, true, true);
                                mj7Var2.getFileLoader().getClass();
                                xf4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = qs9.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String k2 = qs9.k(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                st5.z().O(k, k2, tt5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = xf4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                mj7Var2.getFileLoader().getClass();
                                File L2 = xf4.L(x2, null, true, true);
                                mj7Var2.getFileLoader().getClass();
                                xf4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                mj7Var2.getFileLoader().getClass();
                                new File(str).renameTo(xf4.L(videoSize, "mp4", true, true));
                            }
                            mj7Var2.U0(-this.d);
                        }
                    }
                    mj7Var2.Z3(updates, false);
                    bm.f3(new bf7(mj7Var2, xb5Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                final t4b t4bVar = (t4b) obj5;
                final de deVar = (de) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                bm.f3(new Runnable() { // from class: u1b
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
                        mtb mtbVar;
                        TLRPC.Document document2;
                        String str5;
                        mtb mtbVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        t4b t4bVar2;
                        float f;
                        float f2;
                        boolean z;
                        deVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        t4b t4bVar3 = t4b.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                t4bVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        vy0 g = qs9.g(1, t4bVar3.H0, t4bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(t4bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        mf0 mf0Var = new mf0(t4bVar3.getContext());
                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        k9b.f1(imageReceiver, document3, sv7.p2);
                        linearLayout.addView(mf0Var, j3f.t(sv7.p2, sv7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(t4bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        gzb.X(textView, eyb.Bi, t4bVar3.H0);
                        textView.setTypeface(bm.o());
                        textView.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
                        int M = bm.M(21.0f);
                        int i2 = eyb.xi;
                        ShapeDrawable Y = eyb.Y(M, eyb.u0(i2, t4bVar3.H0));
                        czb M2 = gzb.M(i2);
                        ayb aybVar = t4bVar3.H0;
                        textView.setBackground(Y);
                        gzb.j(textView, Y, M2, null, aybVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, j3f.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(t4bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        gzb.X(textView2, eyb.d5, t4bVar3.H0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, j3f.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            qs9.q(null, null, 2131749327, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                qs9.q(null, null, 2131749322, new Object[]{str8}, textView2);
                            } else {
                                qs9.q(null, null, 2131749319, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(t4bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(t4bVar3, new vm5[1], frameLayout, (byte) 27);
                        mtb mtbVar3 = new mtb(t4bVar3.getContext(), t4bVar3.H0);
                        frameLayout.addView(mtbVar3, j3f.e(-1, -1, sv7.D1));
                        mtbVar3.g(ii6.M0(2131749323, null), ii6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = ii6.M0(2131749324, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        mtbVar3.g(M0, k9b.c1(false, o40.l(sb3, mj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            mtbVar3.g(ii6.M0(2131749320, null), ii6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                mtbVar = mtbVar3;
                                mtbVar.g(ii6.M0(2131749321, null), mj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    mtbVar2 = mtbVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    c2b c2bVar = new c2b(pVar, new k61[]{(k61) ((jtb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    mtb mtbVar4 = mtbVar;
                                    TableRow f3 = mtbVar4.f(ii6.M0(2131749318, null), mj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", c2bVar, null);
                                    mtbVar2 = mtbVar4;
                                    f3.setOnClickListener(new nra(c2bVar, (byte) 5));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    c2b c2bVar2 = new c2b(pVar, new k61[]{(k61) ((jtb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = mtbVar2.f(ii6.M0(2131749326, str5), mj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", c2bVar2, null);
                                    f4.setOnClickListener(new nra(c2bVar2, (byte) 6));
                                }
                                linearLayout.addView(frameLayout, j3f.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    o61 o61Var = new o61(t4bVar3.H0, t4bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) ii6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new bn(document2, 1.5f, o61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) ii6.M0(2131749315, null));
                                    o61Var.i(bm.H2(spannableStringBuilder, false, bm.M(2.0f), bm.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    t4bVar2 = t4bVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    o61Var.setOnClickListener(new xg(t4bVar2, str7, j, (byte) 6));
                                    linearLayout.addView(o61Var, j3f.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    t4bVar2 = t4bVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    o61 o61Var2 = new o61(t4bVar2.H0, t4bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) ii6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new bn(document2, 1.5f, o61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) ii6.M0(2131749316, str6));
                                    o61Var2.i(bm.H2(spannableStringBuilder2, false, bm.M(f2), bm.M(f)), false, z);
                                    o61Var2.setOnClickListener(new ly8(t4bVar2, uniqueStarGiftValueInfo, (byte) 22));
                                    linearLayout.addView(o61Var2, j3f.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                g.N = linearLayout;
                                g.show();
                            }
                            mtbVar3.f(ii6.M0(2131749321, null), mj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + ii6.E(round, ' ') + "%", null, null);
                        }
                        mtbVar = mtbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, j3f.t(-1, -2, 7, 0, 0, 0, 12));
                        if (uniqueStarGiftValueInfo.listed_count <= 0) {
                        }
                        if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                        }
                        g.N = linearLayout;
                        g.show();
                    }
                });
                break;
            default:
                final jfc jfcVar = (jfc) obj5;
                final bb7 bb7Var = (bb7) obj4;
                final e31 e31Var = (e31) obj3;
                final fj8 fj8Var = (fj8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                jfcVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    bm.f3(new Runnable() { // from class: uec
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            fj8 fj8Var2 = fj8Var;
                            e31 e31Var2 = e31Var;
                            String str6 = str5;
                            bb7 bb7Var2 = bb7Var;
                            jfc jfcVar2 = jfcVar;
                            jfcVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = bb7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    jfcVar2.getMessagesStorage().c2(e31Var2.a, bb7Var2.k);
                                    jfcVar2.N.remove(e31Var2);
                                    bm.g3(fj8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = bb7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    jfcVar2.getMessagesStorage().c2(e31Var2.a, bb7Var2.k);
                                    jfcVar2.N.remove(e31Var2);
                                    bm.g3(fj8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        bm.f3(new ak3(jfcVar, bb7Var, str5, tL_textWithEntities, arrayList.get(0), e31Var, fj8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        bm.f3(new Runnable() { // from class: uec
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                fj8 fj8Var2 = fj8Var;
                                e31 e31Var2 = e31Var;
                                String str6 = str5;
                                bb7 bb7Var2 = bb7Var;
                                jfc jfcVar2 = jfcVar;
                                jfcVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = bb7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        jfcVar2.getMessagesStorage().c2(e31Var2.a, bb7Var2.k);
                                        jfcVar2.N.remove(e31Var2);
                                        bm.g3(fj8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = bb7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        jfcVar2.getMessagesStorage().c2(e31Var2.a, bb7Var2.k);
                                        jfcVar2.N.remove(e31Var2);
                                        bm.g3(fj8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ mg7(mj7 mj7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, xb5 xb5Var) {
        this.b = mj7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = xb5Var;
    }

    public /* synthetic */ mg7(t4b t4bVar, de deVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = t4bVar;
        this.e = deVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ mg7(jfc jfcVar, bb7 bb7Var, String str, e31 e31Var, fj8 fj8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = jfcVar;
        this.e = bb7Var;
        this.c = str;
        this.f = e31Var;
        this.g = fj8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
