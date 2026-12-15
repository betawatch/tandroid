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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ig7 implements RequestDelegate {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ig7(ij7 ij7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = ij7Var;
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
                ij7 ij7Var = (ij7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    bm.f3(new sg7((Object) ij7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    bm.f3(new og7((Object) ij7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                ij7 ij7Var2 = (ij7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                ub5 ub5Var = (ub5) obj;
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
                            TLRPC.PhotoSize x = uf4.x(photo.sizes, ov7.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                ij7Var2.getFileLoader().getClass();
                                File L = uf4.L(x, null, true, true);
                                ij7Var2.getFileLoader().getClass();
                                uf4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String k = ms9.k(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String k2 = ms9.k(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                pt5.z().O(k, k2, qt5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = uf4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                ij7Var2.getFileLoader().getClass();
                                File L2 = uf4.L(x2, null, true, true);
                                ij7Var2.getFileLoader().getClass();
                                uf4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                ij7Var2.getFileLoader().getClass();
                                new File(str).renameTo(uf4.L(videoSize, "mp4", true, true));
                            }
                            ij7Var2.U0(-this.d);
                        }
                    }
                    ij7Var2.Z3(updates, false);
                    bm.f3(new xe7(ij7Var2, ub5Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                final p4b p4bVar = (p4b) obj5;
                final de deVar = (de) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                bm.f3(new Runnable() { // from class: q1b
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
                        ctb ctbVar;
                        TLRPC.Document document2;
                        String str5;
                        ctb ctbVar2;
                        p pVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        p4b p4bVar2;
                        float f;
                        float f2;
                        boolean z;
                        deVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        p4b p4bVar3 = p4b.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                p4bVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        vy0 g = ms9.g(1, p4bVar3.H0, p4bVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(p4bVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        mf0 mf0Var = new mf0(p4bVar3.getContext());
                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        g9b.f1(imageReceiver, document3, ov7.p2);
                        linearLayout.addView(mf0Var, x2f.t(ov7.p2, ov7.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(p4bVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        xyb.X(textView, vxb.Bi, p4bVar3.H0);
                        textView.setTypeface(bm.o());
                        textView.setPadding(bm.M(20.0f), 0, bm.M(20.0f), 0);
                        int M = bm.M(21.0f);
                        int i2 = vxb.xi;
                        ShapeDrawable Y = vxb.Y(M, vxb.u0(i2, p4bVar3.H0));
                        tyb M2 = xyb.M(i2);
                        rxb rxbVar = p4bVar3.H0;
                        textView.setBackground(Y);
                        xyb.j(textView, Y, M2, null, rxbVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, x2f.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(p4bVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        xyb.X(textView2, vxb.d5, p4bVar3.H0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, x2f.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            ms9.q(null, null, 2131749327, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                ms9.q(null, null, 2131749322, new Object[]{str8}, textView2);
                            } else {
                                ms9.q(null, null, 2131749319, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(p4bVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        p pVar2 = new p(p4bVar3, new sm5[1], frameLayout, (byte) 27);
                        ctb ctbVar3 = new ctb(p4bVar3.getContext(), p4bVar3.H0);
                        frameLayout.addView(ctbVar3, x2f.e(-1, -1, ov7.D1));
                        ctbVar3.g(fi6.M0(2131749323, null), fi6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = fi6.M0(2131749324, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        ctbVar3.g(M0, g9b.c1(false, o40.l(sb3, mj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            ctbVar3.g(fi6.M0(2131749320, null), fi6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                ctbVar = ctbVar3;
                                ctbVar.g(fi6.M0(2131749321, null), mj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    ctbVar2 = ctbVar;
                                    pVar = pVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    pVar = pVar2;
                                    y1b y1bVar = new y1b(pVar, new k61[]{(k61) ((zsb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    ctb ctbVar4 = ctbVar;
                                    TableRow f3 = ctbVar4.f(fi6.M0(2131749318, null), mj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", y1bVar, null);
                                    ctbVar2 = ctbVar4;
                                    f3.setOnClickListener(new jra(y1bVar, (byte) 5));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    y1b y1bVar2 = new y1b(pVar, new k61[]{(k61) ((zsb) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = ctbVar2.f(fi6.M0(2131749326, str5), mj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", y1bVar2, null);
                                    f4.setOnClickListener(new jra(y1bVar2, (byte) 6));
                                }
                                linearLayout.addView(frameLayout, x2f.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    o61 o61Var = new o61(p4bVar3.H0, p4bVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) fi6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new bn(document2, 1.5f, o61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) fi6.M0(2131749315, null));
                                    o61Var.i(bm.H2(spannableStringBuilder, false, bm.M(2.0f), bm.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    p4bVar2 = p4bVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    o61Var.setOnClickListener(new xg(p4bVar2, str7, j, (byte) 6));
                                    linearLayout.addView(o61Var, x2f.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    p4bVar2 = p4bVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    o61 o61Var2 = new o61(p4bVar2.H0, p4bVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) fi6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new bn(document2, 1.5f, o61Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) fi6.M0(2131749316, str6));
                                    o61Var2.i(bm.H2(spannableStringBuilder2, false, bm.M(f2), bm.M(f)), false, z);
                                    o61Var2.setOnClickListener(new gy8(p4bVar2, uniqueStarGiftValueInfo, (byte) 22));
                                    linearLayout.addView(o61Var2, x2f.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                g.N = linearLayout;
                                g.show();
                            }
                            ctbVar3.f(fi6.M0(2131749321, null), mj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + fi6.E(round, ' ') + "%", null, null);
                        }
                        ctbVar = ctbVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, x2f.t(-1, -2, 7, 0, 0, 0, 12));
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
                final afc afcVar = (afc) obj5;
                final xa7 xa7Var = (xa7) obj4;
                final e31 e31Var = (e31) obj3;
                final bj8 bj8Var = (bj8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                afcVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    bm.f3(new Runnable() { // from class: lec
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            bj8 bj8Var2 = bj8Var;
                            e31 e31Var2 = e31Var;
                            String str6 = str5;
                            xa7 xa7Var2 = xa7Var;
                            afc afcVar2 = afcVar;
                            afcVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = xa7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    afcVar2.getMessagesStorage().b2(e31Var2.a, xa7Var2.k);
                                    afcVar2.N.remove(e31Var2);
                                    bm.g3(bj8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = xa7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    afcVar2.getMessagesStorage().b2(e31Var2.a, xa7Var2.k);
                                    afcVar2.N.remove(e31Var2);
                                    bm.g3(bj8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        bm.f3(new zj3(afcVar, xa7Var, str5, tL_textWithEntities, arrayList.get(0), e31Var, bj8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        bm.f3(new Runnable() { // from class: lec
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                bj8 bj8Var2 = bj8Var;
                                e31 e31Var2 = e31Var;
                                String str6 = str5;
                                xa7 xa7Var2 = xa7Var;
                                afc afcVar2 = afcVar;
                                afcVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = xa7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        afcVar2.getMessagesStorage().b2(e31Var2.a, xa7Var2.k);
                                        afcVar2.N.remove(e31Var2);
                                        bm.g3(bj8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = xa7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        afcVar2.getMessagesStorage().b2(e31Var2.a, xa7Var2.k);
                                        afcVar2.N.remove(e31Var2);
                                        bm.g3(bj8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ ig7(ij7 ij7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, ub5 ub5Var) {
        this.b = ij7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = ub5Var;
    }

    public /* synthetic */ ig7(p4b p4bVar, de deVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = p4bVar;
        this.e = deVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ ig7(afc afcVar, xa7 xa7Var, String str, e31 e31Var, bj8 bj8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = afcVar;
        this.e = xa7Var;
        this.c = str;
        this.f = e31Var;
        this.g = bj8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
