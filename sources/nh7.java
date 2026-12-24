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
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class nh7 implements RequestDelegate {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ nh7(pk7 pk7Var, long j, String str, Runnable runnable, e eVar, TLMethod_channels_updateUsername tLMethod_channels_updateUsername, Runnable runnable2) {
        this.b = pk7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = tLMethod_channels_updateUsername;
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
                pk7 pk7Var = (pk7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = (TLMethod_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    bm.g3(new di7((byte) 1, (Object) pk7Var, (Object) eVar, (Object) tLMethod_channels_updateUsername, (Object) runnable2, tL_error));
                    break;
                } else {
                    bm.g3(new ph7((Object) pk7Var, this.d, (Object) this.c, (Object) runnable, (byte) 16));
                    break;
                }
            case 1:
                pk7 pk7Var2 = (pk7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                ya5 ya5Var = (ya5) obj;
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
                            TLRPC.PhotoSize y = uf4.y(photo.sizes, xw7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (y == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                pk7Var2.getFileLoader().getClass();
                                File M = uf4.M(y, null, true, true);
                                pk7Var2.getFileLoader().getClass();
                                uf4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = nu9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String l2 = nu9.l(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                fu5.z().O(l, l2, gu5.i(y, photo2), true);
                            }
                            TLRPC.PhotoSize y2 = uf4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                pk7Var2.getFileLoader().getClass();
                                File M2 = uf4.M(y2, null, true, true);
                                pk7Var2.getFileLoader().getClass();
                                uf4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                pk7Var2.getFileLoader().getClass();
                                new File(str).renameTo(uf4.M(videoSize, "mp4", true, true));
                            }
                            pk7Var2.U0(-this.d);
                        }
                    }
                    pk7Var2.b4(updates, false);
                    bm.g3(new uf7(pk7Var2, ya5Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                final o6b o6bVar = (o6b) obj5;
                final de deVar = (de) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                bm.g3(new Runnable() { // from class: w3b
                    /* JADX WARN: Removed duplicated region for block: B:14:0x021e  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0273  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d5  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0376  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x0367  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0265  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        vvb vvbVar;
                        TLRPC.Document document2;
                        String str5;
                        vvb vvbVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        o6b o6bVar2;
                        float f;
                        float f2;
                        boolean z;
                        deVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        o6b o6bVar3 = o6b.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                o6bVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        ry0 g = nu9.g(1, o6bVar3.H0, o6bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(o6bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        mf0 mf0Var = new mf0(o6bVar3.getContext());
                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        fbb.f1(imageReceiver, document3, xw7.p2);
                        linearLayout.addView(mf0Var, o6f.t(xw7.p2, xw7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(o6bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        r1c.X(textView, p0c.Bi, o6bVar3.H0);
                        textView.setTypeface(bm.o());
                        textView.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
                        int M3 = bm.M(21.0f);
                        int i2 = p0c.xi;
                        ShapeDrawable Z = p0c.Z(M3, p0c.u0(i2, o6bVar3.H0));
                        n1c M4 = r1c.M(i2);
                        k0c k0cVar = o6bVar3.H0;
                        textView.setBackground(Z);
                        r1c.j(textView, Z, M4, null, k0cVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, o6f.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(o6bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        r1c.X(textView2, p0c.d5, o6bVar3.H0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, o6f.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            nu9.r(null, null, 2131749279, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                nu9.r(null, null, 2131749274, new Object[]{str8}, textView2);
                            } else {
                                nu9.r(null, null, 2131749271, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(o6bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(o6bVar3, new in5[1], frameLayout, (byte) 28);
                        vvb vvbVar3 = new vvb(o6bVar3.getContext(), o6bVar3.H0);
                        frameLayout.addView(vvbVar3, o6f.e(-1, -1, xw7.D1));
                        vvbVar3.g(wi6.M0(2131749275, null), wi6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = wi6.M0(2131749276, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        vvbVar3.g(M0, fbb.c1(false, o40.l(sb3, mj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            vvbVar3.g(wi6.M0(2131749272, null), wi6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                vvbVar = vvbVar3;
                                vvbVar.g(wi6.M0(2131749273, null), mj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    vvbVar2 = vvbVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    d4b d4bVar = new d4b(pVar, new h61[]{(h61) ((svb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    vvb vvbVar4 = vvbVar;
                                    TableRow f3 = vvbVar4.f(wi6.M0(2131749270, null), mj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", d4bVar, null);
                                    vvbVar2 = vvbVar4;
                                    f3.setOnClickListener(new wsa(d4bVar, (byte) 7));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    d4b d4bVar2 = new d4b(pVar, new h61[]{(h61) ((svb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = vvbVar2.f(wi6.M0(2131749278, str5), mj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", d4bVar2, null);
                                    f4.setOnClickListener(new wsa(d4bVar2, (byte) 8));
                                }
                                linearLayout.addView(frameLayout, o6f.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    l61 l61Var = new l61(o6bVar3.H0, o6bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) wi6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new bn(document2, 1.5f, l61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) wi6.M0(2131749267, null));
                                    l61Var.i(bm.I2(spannableStringBuilder, false, bm.M(2.0f), bm.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    o6bVar2 = o6bVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    l61Var.setOnClickListener(new xg(o6bVar2, str7, j, (byte) 6));
                                    linearLayout.addView(l61Var, o6f.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    o6bVar2 = o6bVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    l61 l61Var2 = new l61(o6bVar2.H0, o6bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) wi6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new bn(document2, 1.5f, l61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) wi6.M0(2131749268, str6));
                                    l61Var2.i(bm.I2(spannableStringBuilder2, false, bm.M(f2), bm.M(f)), false, z);
                                    l61Var2.setOnClickListener(new b09(o6bVar2, uniqueStarGiftValueInfo, (byte) 22));
                                    linearLayout.addView(l61Var2, o6f.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                g.N = linearLayout;
                                g.show();
                            }
                            vvbVar3.f(wi6.M0(2131749273, null), mj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + wi6.E(round, ' ') + "%", null, null);
                        }
                        vvbVar = vvbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, o6f.t(-1, -2, 7, 0, 0, 0, 12));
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
                final bic bicVar = (bic) obj5;
                final fc7 fc7Var = (fc7) obj4;
                final b31 b31Var = (b31) obj3;
                final xk8 xk8Var = (xk8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                bicVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    bm.g3(new Runnable() { // from class: lhc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            xk8 xk8Var2 = xk8Var;
                            b31 b31Var2 = b31Var;
                            String str6 = str5;
                            fc7 fc7Var2 = fc7Var;
                            bic bicVar2 = bicVar;
                            bicVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = fc7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    bicVar2.getMessagesStorage().c2(b31Var2.a, fc7Var2.k);
                                    bicVar2.N.remove(b31Var2);
                                    bm.h3(xk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = fc7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    bicVar2.getMessagesStorage().c2(b31Var2.a, fc7Var2.k);
                                    bicVar2.N.remove(b31Var2);
                                    bm.h3(xk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        bm.g3(new wj3(bicVar, fc7Var, str5, tL_textWithEntities, arrayList.get(0), b31Var, xk8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        bm.g3(new Runnable() { // from class: lhc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                xk8 xk8Var2 = xk8Var;
                                b31 b31Var2 = b31Var;
                                String str6 = str5;
                                fc7 fc7Var2 = fc7Var;
                                bic bicVar2 = bicVar;
                                bicVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = fc7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        bicVar2.getMessagesStorage().c2(b31Var2.a, fc7Var2.k);
                                        bicVar2.N.remove(b31Var2);
                                        bm.h3(xk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = fc7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        bicVar2.getMessagesStorage().c2(b31Var2.a, fc7Var2.k);
                                        bicVar2.N.remove(b31Var2);
                                        bm.h3(xk8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ nh7(pk7 pk7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, ya5 ya5Var) {
        this.b = pk7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = ya5Var;
    }

    public /* synthetic */ nh7(o6b o6bVar, de deVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = o6bVar;
        this.e = deVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ nh7(bic bicVar, fc7 fc7Var, String str, b31 b31Var, xk8 xk8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = bicVar;
        this.e = fc7Var;
        this.c = str;
        this.f = b31Var;
        this.g = xk8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
