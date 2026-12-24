// default package

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class on7 implements RequestDelegate {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ on7(pq7 pq7Var, long j, String str, Runnable runnable, e eVar, TLMethod_channels_updateUsername tLMethod_channels_updateUsername, Runnable runnable2) {
        this.b = pq7Var;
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
                pq7 pq7Var = (pq7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = (TLMethod_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    cn.g3(new fo7((byte) 1, (Object) pq7Var, (Object) eVar, (Object) tLMethod_channels_updateUsername, (Object) runnable2, tL_error));
                    break;
                } else {
                    cn.g3(new qn7((Object) pq7Var, this.d, (Object) this.c, (Object) runnable, (byte) 16));
                    break;
                }
            case 1:
                pq7 pq7Var2 = (pq7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                rb5 rb5Var = (rb5) obj;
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
                            TLRPC.PhotoSize y = ok4.y(photo.sizes, j38.f2, false, null, false);
                            TLRPC.VideoSize videoSize = photo.video_sizes.isEmpty() ? null : photo.video_sizes.get(0);
                            if (y == null || fileLocation == null) {
                                photo2 = photo;
                            } else {
                                pq7Var2.getFileLoader().getClass();
                                File M = ok4.M(y, null, true, true);
                                pq7Var2.getFileLoader().getClass();
                                ok4.M(fileLocation, null, true, true).renameTo(M);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String i2 = xyb.i(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(y.location.volume_id);
                                sb2.append("_");
                                String i3 = xyb.i(sb2, y.location.local_id, "@50_50");
                                photo2 = photo;
                                wz5.z().O(i2, i3, xz5.i(y, photo2), true);
                            }
                            TLRPC.PhotoSize y2 = ok4.y(photo2.sizes, 800, false, null, false);
                            if (y2 != null && fileLocation2 != null) {
                                pq7Var2.getFileLoader().getClass();
                                File M2 = ok4.M(y2, null, true, true);
                                pq7Var2.getFileLoader().getClass();
                                ok4.M(fileLocation2, null, true, true).renameTo(M2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                pq7Var2.getFileLoader().getClass();
                                new File(str).renameTo(ok4.M(videoSize, "mp4", true, true));
                            }
                            pq7Var2.V0(-this.d);
                        }
                    }
                    pq7Var2.d4(updates, false);
                    cn.g3(new fe7(pq7Var2, rb5Var, (byte) 11));
                    break;
                }
                break;
            case 2:
                final meb mebVar = (meb) obj5;
                final ef efVar = (ef) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                cn.g3(new Runnable() { // from class: tbb
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:14:0x0220  */
                    /* JADX WARN: Removed duplicated region for block: B:17:0x0273  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x02d4  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x037a  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x036c  */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x0267  */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r12v6 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        r3c r3cVar;
                        r3c r3cVar2;
                        TLRPC.Document document2;
                        o oVar;
                        View view;
                        CharSequence charSequence;
                        CharSequence charSequence2;
                        meb mebVar2;
                        ?? r12;
                        String str5;
                        float f;
                        float f2;
                        efVar.dismiss();
                        TLObject tLObject2 = tLObject;
                        boolean z = tLObject2 instanceof TL_stars.UniqueStarGiftValueInfo;
                        meb mebVar3 = meb.this;
                        if (!z) {
                            TLRPC.TL_error tL_error2 = tL_error;
                            if (tL_error2 != null) {
                                mebVar3.j().g0(tL_error2, false);
                                return;
                            }
                            return;
                        }
                        TL_stars.UniqueStarGiftValueInfo uniqueStarGiftValueInfo = (TL_stars.UniqueStarGiftValueInfo) tLObject2;
                        i01 h = dg9.h(1, mebVar3.K0, mebVar3.getContext(), false);
                        LinearLayout linearLayout = new LinearLayout(mebVar3.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
                        linearLayout.setClipChildren(false);
                        linearLayout.setClipToPadding(false);
                        yg0 yg0Var = new yg0(mebVar3.getContext());
                        ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                        TLRPC.Document document3 = document;
                        djb.m1(imageReceiver, document3, j38.p2);
                        linearLayout.addView(yg0Var, mgf.t(j38.p2, j38.p2, 1, 0, 0, 0, 0));
                        TextView textView = new TextView(mebVar3.getContext());
                        textView.setTextSize(1, 20.0f);
                        n9c.X(textView, l8c.Bi, mebVar3.K0);
                        textView.setTypeface(cn.o());
                        textView.setPadding(cn.M(20.0f), 0, cn.M(20.0f), 0);
                        int M3 = cn.M(21.0f);
                        int i4 = l8c.xi;
                        ShapeDrawable Z = l8c.Z(M3, l8c.u0(i4, mebVar3.K0));
                        j9c M4 = n9c.M(i4);
                        h8c h8cVar = mebVar3.K0;
                        textView.setBackground(Z);
                        n9c.j(textView, Z, M4, null, h8cVar);
                        textView.setGravity(17);
                        linearLayout.addView(textView, mgf.t(-2, 42, 1, 0, 12, 0, 15));
                        textView.setText(str4);
                        TextView textView2 = new TextView(mebVar3.getContext());
                        textView2.setTextSize(1, 14.0f);
                        n9c.X(textView2, l8c.d5, mebVar3.K0);
                        textView2.setGravity(17);
                        linearLayout.addView(textView2, mgf.t(-2, -2, 1, 16, 0, 16, 19));
                        boolean z2 = uniqueStarGiftValueInfo.value_is_average;
                        String str6 = str2;
                        if (z2) {
                            dg9.r(null, null, 2131749246, new Object[]{str6}, textView2);
                        } else {
                            boolean z3 = uniqueStarGiftValueInfo.last_sale_on_fragment;
                            String str7 = str3;
                            if (z3) {
                                dg9.r(null, null, 2131749241, new Object[]{str7}, textView2);
                            } else {
                                dg9.r(null, null, 2131749238, new Object[]{str7}, textView2);
                            }
                        }
                        FrameLayout frameLayout = new FrameLayout(mebVar3.getContext());
                        frameLayout.setClipChildren(false);
                        frameLayout.setClipToPadding(false);
                        o oVar2 = new o(mebVar3, new ws5[1], frameLayout, (byte) 28);
                        r3c r3cVar3 = new r3c(mebVar3.getContext(), mebVar3.K0);
                        frameLayout.addView(r3cVar3, mgf.e(-1, -1, j38.D1));
                        r3cVar3.g(xo6.M0(2131749242, null), xo6.f0(uniqueStarGiftValueInfo.initial_sale_date), null, null);
                        String M0 = xo6.M0(2131749243, null);
                        StringBuilder sb3 = new StringBuilder("⭐️");
                        sb3.append(uniqueStarGiftValueInfo.initial_sale_stars);
                        sb3.append(" (~");
                        r3cVar3.g(M0, djb.j1(false, y50.k(sb3, yk0.h().e(uniqueStarGiftValueInfo.initial_sale_price, uniqueStarGiftValueInfo.currency), ")"), 0.8f, null), null, null);
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 1)) {
                            r3cVar3.g(xo6.M0(2131749239, null), xo6.f0(uniqueStarGiftValueInfo.last_sale_date), null, null);
                            int round = ((int) (Math.round((uniqueStarGiftValueInfo.last_sale_price / uniqueStarGiftValueInfo.initial_sale_price) * 1000.0d) / 10)) - 100;
                            if (round <= 0) {
                                r3cVar = r3cVar3;
                                r3cVar.g(xo6.M0(2131749240, null), yk0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), null, null);
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                                    r3cVar2 = r3cVar;
                                    document2 = document3;
                                    oVar = oVar2;
                                    view = frameLayout;
                                } else {
                                    document2 = document3;
                                    oVar = oVar2;
                                    zbb zbbVar = new zbb(oVar, new b81[]{(b81) ((o3c) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str6, (byte) 0);
                                    view = frameLayout;
                                    r3c r3cVar4 = r3cVar;
                                    TableRow f3 = r3cVar4.f(xo6.M0(2131749237, null), yk0.h().e(uniqueStarGiftValueInfo.floor_price, uniqueStarGiftValueInfo.currency), "?", zbbVar, null);
                                    r3cVar2 = r3cVar4;
                                    f3.setOnClickListener(new rxa(zbbVar, (byte) 8));
                                }
                                if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                                    zbb zbbVar2 = new zbb(oVar, new b81[]{(b81) ((o3c) r3.getChildAt(1)).getChildAt(0)}, uniqueStarGiftValueInfo, str6, (byte) 1);
                                    TableRow f4 = r3cVar2.f(xo6.M0(2131749245, null), yk0.h().e(uniqueStarGiftValueInfo.average_price, uniqueStarGiftValueInfo.currency), "?", zbbVar2, null);
                                    f4.setOnClickListener(new rxa(zbbVar2, (byte) 9));
                                }
                                linearLayout.addView(view, mgf.t(-1, -2, 7, 0, 0, 0, 12));
                                if (uniqueStarGiftValueInfo.listed_count <= 0) {
                                    f = 1.0f;
                                    f81 f81Var = new f81(mebVar3.K0, mebVar3.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                    spannableStringBuilder.append((CharSequence) xo6.E(uniqueStarGiftValueInfo.listed_count, ' '));
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) "e");
                                    f2 = 2.0f;
                                    spannableStringBuilder.setSpan(new co(document2, 1.5f, f81Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                                    spannableStringBuilder.append((CharSequence) " ");
                                    spannableStringBuilder.append((CharSequence) xo6.M0(2131749234, null));
                                    f81Var.i(cn.I2(spannableStringBuilder, false, cn.M(2.0f), cn.M(1.0f)), false, true);
                                    charSequence2 = " ";
                                    str5 = null;
                                    charSequence = "e";
                                    mebVar2 = mebVar3;
                                    r12 = 1;
                                    f81Var.setOnClickListener(new yh(mebVar2, str6, j, (byte) 6));
                                    linearLayout.addView(f81Var, mgf.t(-1, 42, 7, 0, 0, 0, 2));
                                } else {
                                    charSequence = "e";
                                    charSequence2 = " ";
                                    mebVar2 = mebVar3;
                                    r12 = 1;
                                    str5 = null;
                                    f = 1.0f;
                                    f2 = 2.0f;
                                }
                                if (uniqueStarGiftValueInfo.fragment_listed_count > 0) {
                                    f81 f81Var2 = new f81(mebVar2.K0, mebVar2.getContext(), false);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) xo6.E(uniqueStarGiftValueInfo.fragment_listed_count, ' '));
                                    spannableStringBuilder2.append(charSequence);
                                    spannableStringBuilder2.setSpan(new co(document2, 1.5f, f81Var2.getTextPaint().getFontMetricsInt()), spannableStringBuilder2.length() - r12, spannableStringBuilder2.length(), 33);
                                    spannableStringBuilder2.append(charSequence2);
                                    spannableStringBuilder2.append((CharSequence) xo6.M0(2131749235, str5));
                                    f81Var2.i(cn.I2(spannableStringBuilder2, false, cn.M(f2), cn.M(f)), false, r12);
                                    f81Var2.setOnClickListener(new s69(mebVar2, uniqueStarGiftValueInfo, (byte) 22));
                                    linearLayout.addView(f81Var2, mgf.t(-1, 42, 7, 0, 0, 0, 0));
                                }
                                h.Q = linearLayout;
                                h.show();
                            }
                            r3cVar3.f(xo6.M0(2131749240, null), yk0.h().e(uniqueStarGiftValueInfo.last_sale_price, uniqueStarGiftValueInfo.currency), "+" + xo6.E(round, ' ') + "%", null, null);
                        }
                        r3cVar = r3cVar3;
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 4)) {
                        }
                        if (TLObject.hasFlag(uniqueStarGiftValueInfo.flags, 8)) {
                        }
                        linearLayout.addView(view, mgf.t(-1, -2, 7, 0, 0, 0, 12));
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
                final hqc hqcVar = (hqc) obj5;
                final fi7 fi7Var = (fi7) obj4;
                final w41 w41Var = (w41) obj3;
                final lr8 lr8Var = (lr8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                hqcVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (!z) {
                    final byte b2 = 1;
                    cn.g3(new Runnable() { // from class: spc
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            long j3 = j2;
                            lr8 lr8Var2 = lr8Var;
                            w41 w41Var2 = w41Var;
                            String str6 = str5;
                            fi7 fi7Var2 = fi7Var;
                            hqc hqcVar2 = hqcVar;
                            hqcVar2.getClass();
                            switch (b3) {
                                case 0:
                                    TLRPC.Message message = fi7Var2.k;
                                    message.translatedToLanguage = str6;
                                    message.translatedText = null;
                                    hqcVar2.getMessagesStorage().c2(w41Var2.a, fi7Var2.k);
                                    hqcVar2.Q.remove(w41Var2);
                                    cn.h3(lr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                                default:
                                    TLRPC.Message message2 = fi7Var2.k;
                                    message2.translatedToLanguage = str6;
                                    message2.translatedText = null;
                                    hqcVar2.getMessagesStorage().c2(w41Var2.a, fi7Var2.k);
                                    hqcVar2.Q.remove(w41Var2);
                                    cn.h3(lr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() > 0) {
                        cn.g3(new pn3(hqcVar, fi7Var, str5, tL_textWithEntities, arrayList.get(0), w41Var, lr8Var, j2));
                        break;
                    } else {
                        final byte b3 = 0;
                        cn.g3(new Runnable() { // from class: spc
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b32 = b3;
                                long j3 = j2;
                                lr8 lr8Var2 = lr8Var;
                                w41 w41Var2 = w41Var;
                                String str6 = str5;
                                fi7 fi7Var2 = fi7Var;
                                hqc hqcVar2 = hqcVar;
                                hqcVar2.getClass();
                                switch (b32) {
                                    case 0:
                                        TLRPC.Message message = fi7Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        hqcVar2.getMessagesStorage().c2(w41Var2.a, fi7Var2.k);
                                        hqcVar2.Q.remove(w41Var2);
                                        cn.h3(lr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                    default:
                                        TLRPC.Message message2 = fi7Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        hqcVar2.getMessagesStorage().c2(w41Var2.a, fi7Var2.k);
                                        hqcVar2.Q.remove(w41Var2);
                                        cn.h3(lr8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
        }
    }

    public /* synthetic */ on7(pq7 pq7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, rb5 rb5Var) {
        this.b = pq7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = rb5Var;
    }

    public /* synthetic */ on7(meb mebVar, ef efVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = mebVar;
        this.e = efVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public /* synthetic */ on7(hqc hqcVar, fi7 fi7Var, String str, w41 w41Var, lr8 lr8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = hqcVar;
        this.e = fi7Var;
        this.c = str;
        this.f = w41Var;
        this.g = lr8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
