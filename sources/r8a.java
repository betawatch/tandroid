// default package

import android.app.Activity;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ r8a(WalletEngine2 walletEngine2, String str, String str2, String str3, byte[] bArr, zec zecVar) {
        this.a = (byte) 13;
        this.b = walletEngine2;
        this.d = str;
        this.f = str2;
        this.e = str3;
        this.h = bArr;
        this.c = zecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        e S;
        String str;
        byte b = this.a;
        TLRPC.PhotoSize photoSize = null;
        byte b2 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.h;
        Object obj4 = this.e;
        Object obj5 = this.f;
        Object obj6 = this.b;
        byte b3 = 0;
        switch (b) {
            case 0:
                eaa eaaVar = (eaa) obj6;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) obj5;
                y57 y57Var = (y57) obj4;
                File file = (File) obj3;
                p9a p9aVar = (p9a) obj2;
                String str2 = (String) obj;
                if (tL_photo != null) {
                    TLRPC.Message message = y57Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file.toString();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(y57Var.k);
                    eaaVar.getMessagesStorage().k1(arrayList, false, true, false, 0, false, y57Var.r1 ? 1 : 0, 0L);
                    eaaVar.getNotificationCenter().k(49, y57Var.k);
                    p9aVar.g = (TLRPC.PhotoSize) b00.g(1, tL_photo.sizes);
                    p9aVar.h = tL_photo;
                    p9aVar.l = null;
                    if (p9aVar.e == 4) {
                        p9aVar.p = true;
                        eaaVar.L(p9aVar, p9aVar.x.indexOf(y57Var));
                        break;
                    } else {
                        eaaVar.L(p9aVar, -1);
                        break;
                    }
                } else {
                    if (g11.a) {
                        StringBuilder p = km8.p("can't load image ", str2, " to file ");
                        p.append(file.toString());
                        yc4.d(p.toString());
                    }
                    p9aVar.c();
                    break;
                }
            case 1:
                eaa eaaVar2 = (eaa) obj6;
                TLObject tLObject = (TLObject) obj5;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) obj3;
                p9a p9aVar2 = (p9a) obj2;
                String str3 = (String) obj;
                y57 y57Var2 = (y57) obj4;
                if (tLObject instanceof TLRPC.TL_messageMediaPhoto) {
                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject).photo;
                    TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
                    tL_inputPhoto.id = photo.id;
                    tL_inputPhoto.access_hash = photo.access_hash;
                    tL_inputPhoto.file_reference = photo.file_reference;
                    if (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) {
                        inputMedia.flags |= 64;
                        inputMedia.video_cover = tL_inputPhoto;
                    } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                        inputMedia.flags |= 8;
                        inputMedia.video_cover = tL_inputPhoto;
                    }
                    p9aVar2.j = null;
                    p9aVar2.i = null;
                    HashMap hashMap = p9aVar2.E;
                    if (hashMap != null) {
                        hashMap.remove(str3 + "_ct");
                    }
                    int indexOf = p9aVar2.x.indexOf(y57Var2);
                    ArrayList arrayList2 = p9aVar2.A;
                    if (arrayList2 != null && indexOf >= 0 && indexOf < arrayList2.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) p9aVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap2 = p9aVar2.E;
                    if (hashMap2 != null) {
                        if (hashMap2.containsKey(str3 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) p9aVar2.E.get(str3 + "_t");
                        }
                    }
                    p9aVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        p9aVar2.p = true;
                        eaaVar2.L(p9aVar2, indexOf);
                        break;
                    } else {
                        eaaVar2.s0(p9aVar2, false);
                        break;
                    }
                } else {
                    p9aVar2.c();
                    break;
                }
            case 2:
                final kxa kxaVar = (kxa) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                final CharSequence charSequence = (CharSequence) obj4;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                kxaVar.getClass();
                if (tLObject2 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList3 = paymentForm.invoice.prices;
                    int size = arrayList3.size();
                    long j = 0;
                    int i = 0;
                    while (i < size) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList3.get(i);
                        i++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout = new LinearLayout(kxaVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
                    TextView b4 = y2f.b(kxaVar.getContext(), 16.0f, pqb.j5, false, null);
                    b4.setText(sc6.M0(2131749991, null));
                    linearLayout.addView(b4, que.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    xlb xlbVar = new xlb(kxaVar.getContext(), kxaVar.J0);
                    vlb b5 = xlbVar.b(charSequence);
                    b5.setFilled(true);
                    fsa fsaVar = (fsa) b5.getChildAt(0);
                    fsaVar.setTextSize(1, 12.0f);
                    fsaVar.setGravity(17);
                    linearLayout.addView(xlbVar, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kxaVar.J0, kxaVar.getContext());
                    alertDialog$Builder.a.S = sc6.M0(2131749990, null);
                    alertDialog$Builder.n(linearLayout);
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    final long j2 = j;
                    alertDialog$Builder.j(b2b.S0(sc6.a0(null, null, 2131749992, Integer.valueOf((int) j))), new ed() { // from class: yua
                        @Override // ed
                        public final void w(hd hdVar, int i2) {
                            kxa kxaVar2 = kxa.this;
                            kxaVar2.getClass();
                            m01 g = hdVar.g(-1, true, true);
                            g.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(kxaVar2.a).sendRequest(tL_payments_sendStarsForm, new zh3(kxaVar2, g, hdVar, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder.o();
                    break;
                } else if (tL_error != null) {
                    kxaVar.j().g0(tL_error, false);
                    break;
                }
                break;
            case 3:
                kxa kxaVar2 = (kxa) obj6;
                TLObject tLObject3 = (TLObject) obj5;
                yx4[] yx4VarArr = (yx4[]) obj4;
                Long l = (Long) obj3;
                hp9 hp9Var = (hp9) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                if (tLObject3 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject3;
                    ce7.s1(kxaVar2.a).j4(tL_users_userFull.users, false);
                    ce7.s1(kxaVar2.a).c4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        b00.v(sc6.a0(null, null, 2131743389, fg3.s(l.longValue())), new e31(yx4VarArr[0].c, kxaVar2.J0), R.raw.error, 36);
                        break;
                    } else {
                        hp9Var.run();
                        break;
                    }
                } else {
                    w21 Z = kxaVar2.j().Z(tL_error2);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 4:
                wza wzaVar = (wza) obj6;
                List list = (List) obj5;
                ze2 ze2Var = (ze2) obj4;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj3;
                gi0 gi0Var = (gi0) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    gl.d3(new qya(ze2Var, b3));
                    break;
                } else {
                    cr8 cr8Var = (cr8) list.get(0);
                    if (cr8Var.a() == null) {
                        gl.d3(new qya(ze2Var, b2));
                        break;
                    } else {
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(wzaVar.a).sendRequest(tL_payments_canPurchaseStore, new mn0(cr8Var, gi0Var, (zec) ze2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                        break;
                    }
                }
            case 5:
                ((boolean[]) obj5)[0] = true;
                ((wza) obj6).Y((y57) obj4, (TLRPC.InputInvoice) obj3, (TLRPC.TL_payments_paymentFormStars) obj2, new s62((gfc) obj, (byte) 5));
                break;
            case 6:
                wza wzaVar2 = (wza) obj6;
                Runnable runnable = (Runnable) obj5;
                y57 y57Var3 = (y57) obj4;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj3;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) obj2;
                gfc gfcVar = (gfc) obj;
                if (wzaVar2.e) {
                    wzaVar2.X(y57Var3, inputInvoice, tL_payments_paymentFormStars, runnable, gfcVar);
                    break;
                } else {
                    wza.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 7:
                wza wzaVar3 = (wza) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                y57 y57Var4 = (y57) obj4;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) obj3;
                io1 io1Var = (io1) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                if (tLObject4 instanceof TLRPC.TL_payments_paymentFormStars) {
                    wzaVar3.X(y57Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject4, io1Var, null);
                } else {
                    wza.c(tL_error3 == null ? "NO_PAYMENT_FORM" : tL_error3.text);
                }
                io1Var.run();
                break;
            case 8:
                mza mzaVar = (mza) obj6;
                TLObject tLObject5 = (TLObject) obj5;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj4;
                nza nzaVar = (nza) obj3;
                gfc gfcVar2 = (gfc) obj2;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj;
                long j3 = mzaVar.b;
                int i2 = mzaVar.a;
                HashMap hashMap3 = mzaVar.h;
                ArrayList arrayList4 = mzaVar.e;
                mzaVar.k = false;
                if (tLObject5 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject5;
                    arrayList4.remove(tL_starGiftCollection);
                    arrayList4.add(tL_starGiftCollection2);
                    hashMap3.remove(-1);
                    int i3 = tL_starGiftCollection2.collection_id;
                    nzaVar.d = i3;
                    hashMap3.put(Integer.valueOf(i3), nzaVar);
                    mzaVar.j();
                    ep7.f(i2).k(ep7.J3, Long.valueOf(j3), mzaVar);
                    gfcVar2.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error4 != null && (S = LaunchActivity.S()) != null) {
                        e31.b0(S).g0(tL_error4, false);
                    }
                    arrayList4.remove(tL_starGiftCollection);
                    hashMap3.remove(-1);
                    mzaVar.j();
                    ep7.f(i2).k(ep7.J3, Long.valueOf(j3), mzaVar);
                    break;
                }
                break;
            case 9:
                i7b i7bVar = (i7b) obj6;
                TLObject tLObject6 = (TLObject) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView = (TextView) obj3;
                TextView textView2 = (TextView) obj2;
                int[] iArr = (int[]) obj;
                if (!(tLObject6 instanceof TLRPC.TL_stickers_suggestedShortName) || (str = ((TLRPC.TL_stickers_suggestedShortName) tLObject6).short_name) == null) {
                    b2 = 0;
                } else {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    i7bVar.F0(textView, editTextBoldCursor.getText().toString(), true);
                }
                textView2.setVisibility(0);
                editTextBoldCursor.setPadding(textView2.getMeasuredWidth(), gl.M(4.0f), 0, 0);
                if (b2 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 10:
                l8b l8bVar = (l8b) obj6;
                ArrayList arrayList5 = (ArrayList) obj5;
                HashSet hashSet = (HashSet) obj;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) l8bVar.e);
                sb.append("{");
                sb.append(l8bVar.d);
                sb.append("} preloadCache {");
                sb.append(s8b.k0(arrayList5));
                ck9.s("}", sb);
                ArrayList arrayList6 = l8bVar.g;
                arrayList6.clear();
                arrayList6.addAll((ArrayList) obj4);
                l8bVar.t = false;
                int i4 = l8bVar.c;
                ce7.s1(i4).j4((ArrayList) obj3, true);
                ce7.s1(i4).c4((ArrayList) obj2, true);
                if (l8bVar.v) {
                    l8bVar.v = false;
                    l8bVar.y = null;
                    l8bVar.j();
                    break;
                } else {
                    l8bVar.m.addAll(hashSet);
                    l8bVar.k.clear();
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        l8bVar.t((y57) arrayList5.get(i5), true);
                    }
                    l8bVar.d(false);
                    k8b k8bVar = l8bVar.y;
                    if (k8bVar != null) {
                        k8bVar.a(0);
                        l8bVar.y = null;
                    }
                    ep7.f(i4).k(ep7.A5, l8bVar);
                    break;
                }
            case 11:
                ((VideoSource) obj6).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) obj5, (Integer) obj4, (VideoSource.AspectRatio) obj3, (Integer) obj2, (Integer) obj);
                break;
            case 12:
                ((WalletEngine2) obj6).lambda$prepareTonConnectTransferPair$8((byte[]) obj5, (w55) obj4, (String) obj, (w55) obj3, (zec) obj2);
                break;
            case 13:
                ((WalletEngine2) obj6).lambda$prepareSendNFT$29((String) obj, (String) obj5, (String) obj4, (byte[]) obj3, (zec) obj2);
                break;
            default:
                TLObject tLObject7 = (TLObject) obj5;
                ce7 ce7Var = (ce7) obj4;
                TLRPC.User[] userArr = (TLRPC.User[]) obj3;
                ozc ozcVar = (ozc) obj2;
                k52 k52Var = (k52) obj;
                ((int[]) obj6)[0] = 0;
                if (tLObject7 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject7;
                    ce7Var.j4(tL_contacts_resolvedPeer.users, false);
                    ce7Var.c4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = ce7Var.X1(Long.valueOf(fg3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        ozcVar.run();
                        break;
                    }
                }
                k52Var.a(null);
                break;
        }
    }

    public /* synthetic */ r8a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.e = obj3;
        this.h = obj4;
        this.c = obj5;
        this.d = obj6;
    }

    public /* synthetic */ r8a(eaa eaaVar, TLObject tLObject, TLRPC.InputMedia inputMedia, p9a p9aVar, String str, y57 y57Var) {
        this.a = (byte) 1;
        this.b = eaaVar;
        this.f = tLObject;
        this.h = inputMedia;
        this.c = p9aVar;
        this.d = str;
        this.e = y57Var;
    }

    public /* synthetic */ r8a(WalletEngine2 walletEngine2, byte[] bArr, w55 w55Var, String str, w55 w55Var2, zec zecVar) {
        this.a = (byte) 12;
        this.b = walletEngine2;
        this.f = bArr;
        this.e = w55Var;
        this.d = str;
        this.h = w55Var2;
        this.c = zecVar;
    }
}
