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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class dm7 implements RequestDelegate {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ dm7(ep7 ep7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = ep7Var;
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
                ep7 ep7Var = (ep7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    cm.f3(new nm7((Object) ep7Var, (Object) tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 0));
                    break;
                } else {
                    cm.f3(new jm7((Object) ep7Var, this.d, (Object) this.c, (Object) runnable, (byte) 17));
                    break;
                }
            case 1:
                ep7 ep7Var2 = (ep7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                ff5 ff5Var = (ff5) obj;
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
                            TLRPC.PhotoSize x = kj4.x(photo.sizes, v18.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (x == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                ep7Var2.getFileLoader().getClass();
                                File L = kj4.L(x, null, true, true);
                                ep7Var2.getFileLoader().getClass();
                                kj4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String h = cyb.h(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String h2 = cyb.h(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                py5.z().O(h, h2, qy5.i(x, photo2), true);
                            }
                            TLRPC.PhotoSize x2 = kj4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                ep7Var2.getFileLoader().getClass();
                                File L2 = kj4.L(x2, null, true, true);
                                ep7Var2.getFileLoader().getClass();
                                kj4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                ep7Var2.getFileLoader().getClass();
                                new File(str).renameTo(kj4.L(videoSize, "mp4", true, true));
                            }
                            ep7Var2.U0(-this.d);
                        }
                    }
                    ep7Var2.Z3(updates, false);
                    cm.f3(new kg7(ep7Var2, ff5Var, (byte) 11));
                    break;
                }
                break;
            case 2:
                final pcb pcbVar = (pcb) obj5;
                final ee eeVar = (ee) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                cm.f3(new Runnable() { // from class: u9b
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
                        q1c q1cVar;
                        TLRPC.Document document2;
                        String str5;
                        q1c q1cVar2;
                        o oVar;
                        String str6;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        pcb pcbVar2;
                        float f;
                        float f2;
                        boolean z;
                        eeVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z2 = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        pcb pcbVar3 = pcb.this;
                        if (!z2) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                pcbVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        jz0 i2 = le9.i(1, pcbVar3.K0, pcbVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(pcbVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        xf0 xf0Var = new xf0(pcbVar3.getContext());
                        ImageReceiver imageReceiver = xf0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        fhb.m1(imageReceiver, document3, v18.p2);
                        linearLayout.addView(xf0Var, zdf.t(v18.p2, v18.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(pcbVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        m7c.X(textView, j6c.Bi, pcbVar3.K0);
                        textView.setTypeface(cm.o());
                        textView.setPadding(cm.M(20.0f), 0, cm.M(20.0f), 0);
                        int M = cm.M(21.0f);
                        int i3 = j6c.xi;
                        ShapeDrawable Y = j6c.Y(M, j6c.u0(i3, pcbVar3.K0));
                        i7c M2 = m7c.M(i3);
                        f6c f6cVar = pcbVar3.K0;
                        textView.setBackground(Y);
                        m7c.j(textView, Y, M2, null, f6cVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, zdf.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(pcbVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        m7c.X(textView2, j6c.d5, pcbVar3.K0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, zdf.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z3 = uniqueStarGiftValueInfo.value_is_average;
                        String str7 = str2;
                        if (z3) {
                            le9.r(null, null, 2131749292, new Object[]{str7}, textView2);
                        } else {
                            boolean z4 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str8 = str3;
                            if (z4) {
                                le9.r(null, null, 2131749287, new Object[]{str8}, textView2);
                            } else {
                                le9.r(null, null, 2131749284, new Object[]{str8}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(pcbVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        o oVar2 = new o(pcbVar3, new pr5[1], frameLayout, (byte) 27);
                        q1c q1cVar3 = new q1c(pcbVar3.getContext(), pcbVar3.K0);
                        frameLayout.addView(q1cVar3, zdf.e(-1, -1, v18.D1));
                        q1cVar3.g(on6.M0(2131749288, null), on6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = on6.M0(2131749289, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        q1cVar3.g(M0, fhb.j1(false, y40.k(sb3, yj0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            q1cVar3.g(on6.M0(2131749285, null), on6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                q1cVar = q1cVar3;
                                q1cVar.g(on6.M0(2131749286, null), yj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    document2 = document3;
                                    str5 = null;
                                    q1cVar2 = q1cVar;
                                    oVar = oVar2;
                                } else {
                                    document2 = document3;
                                    str5 = null;
                                    oVar = oVar2;
                                    bab babVar = new bab(oVar, new b71[]{(b71) ((n1c) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 0);
                                    q1c q1cVar4 = q1cVar;
                                    TableRow f3 = q1cVar4.f(on6.M0(2131749283, null), yj0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", babVar, null);
                                    q1cVar2 = q1cVar4;
                                    f3.setOnClickListener(new wya(babVar, (byte) 6));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    bab babVar2 = new bab(oVar, new b71[]{(b71) ((n1c) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str7, (byte) 1);
                                    TableRow f4 = q1cVar2.f(on6.M0(2131749291, str5), yj0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", babVar2, null);
                                    f4.setOnClickListener(new wya(babVar2, (byte) 7));
                                }
                                linearLayout.addView(frameLayout, zdf.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    f71 f71Var = new f71(pcbVar3.K0, pcbVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) on6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    spannableStringBuilder.setSpan(new cn(document2, 1.5f, f71Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) on6.M0(2131749280, null));
                                    f71Var.i(cm.H2(spannableStringBuilder, false, cm.M(2.0f), cm.M(1.0f)), false, true);
                                    z = true;
                                    charSequence2 = " ";
                                    pcbVar2 = pcbVar3;
                                    charSequence = "e";
                                    str6 = null;
                                    f71Var.setOnClickListener(new yg(pcbVar2, str7, j, (byte) 6));
                                    linearLayout.addView(f71Var, zdf.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    str6 = str5;
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    pcbVar2 = pcbVar3;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                    z = true;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    f71 f71Var2 = new f71(pcbVar2.K0, pcbVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) on6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new cn(document2, 1.5f, f71Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) on6.M0(2131749281, str6));
                                    f71Var2.i(cm.H2(spannableStringBuilder2, false, cm.M(f2), cm.M(f)), false, z);
                                    f71Var2.setOnClickListener(new g59(pcbVar2, uniqueStarGiftValueInfo, (byte) 22));
                                    linearLayout.addView(f71Var2, zdf.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                i2.Q = linearLayout;
                                i2.show();
                            }
                            q1cVar3.f(on6.M0(2131749286, null), yj0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + on6.E(round, ' ') + "%", null, null);
                        }
                        q1cVar = q1cVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(frameLayout, zdf.t(-1, -2, 7, 0, 0, 0, 12));
                        if (uniqueStarGiftValueInfo.listed_count <= 0) {
                        }
                        if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                        }
                        i2.Q = linearLayout;
                        i2.show();
                    }
                });
                break;
            default:
                final boc bocVar = (boc) obj5;
                final ug7 ug7Var = (ug7) obj4;
                final w31 w31Var = (w31) obj3;
                final xp8 xp8Var = (xp8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                bocVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    cm.f3(new Runnable() { // from class: mnc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            xp8 xp8Var2 = xp8Var;
                            w31 w31Var2 = w31Var;
                            String str6 = str5;
                            ug7 ug7Var2 = ug7Var;
                            boc bocVar2 = bocVar;
                            bocVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = ug7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    bocVar2.getMessagesStorage().c2(w31Var2.a, ug7Var2.k);
                                    bocVar2.Q.remove(w31Var2);
                                    cm.g3(xp8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = ug7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    bocVar2.getMessagesStorage().c2(w31Var2.a, ug7Var2.k);
                                    bocVar2.Q.remove(w31Var2);
                                    cm.g3(xp8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        cm.f3(new nm3(bocVar, ug7Var, str5, tL_textWithEntities, arrayList.get(0), w31Var, xp8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        cm.f3(new Runnable() { // from class: mnc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                xp8 xp8Var2 = xp8Var;
                                w31 w31Var2 = w31Var;
                                String str6 = str5;
                                ug7 ug7Var2 = ug7Var;
                                boc bocVar2 = bocVar;
                                bocVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = ug7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        bocVar2.getMessagesStorage().c2(w31Var2.a, ug7Var2.k);
                                        bocVar2.Q.remove(w31Var2);
                                        cm.g3(xp8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = ug7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        bocVar2.getMessagesStorage().c2(w31Var2.a, ug7Var2.k);
                                        bocVar2.Q.remove(w31Var2);
                                        cm.g3(xp8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ dm7(ep7 ep7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, ff5 ff5Var) {
        this.b = ep7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = ff5Var;
    }

    public /* synthetic */ dm7(pcb pcbVar, ee eeVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = pcbVar;
        this.e = eeVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ dm7(boc bocVar, ug7 ug7Var, String str, w31 w31Var, xp8 xp8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = bocVar;
        this.e = ug7Var;
        this.c = str;
        this.f = w31Var;
        this.g = xp8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
