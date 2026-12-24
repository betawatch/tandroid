// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_channels_editCreator_layer222;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_payments_sendStarsForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class nba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ nba(eqa eqaVar, String str, String str2, String str3, ArrayList arrayList, unb unbVar) {
        this.a = (byte) 4;
        this.b = eqaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = unbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        e T;
        String str;
        byte b = 6;
        long j = 0;
        byte b2 = 5;
        TLRPC.PhotoSize photoSize = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                qba qbaVar = (qba) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                oba obaVar = (oba) this.h;
                qbaVar.k = false;
                qbaVar.l = true;
                int i3 = qbaVar.a;
                pq7.v1(i3).o4(arrayList, true);
                pq7.v1(i3).h4(arrayList2, true);
                rn.g(i3).d(arrayList3);
                ArrayList arrayList5 = qbaVar.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                qbaVar.l();
                if (!qbaVar.m) {
                    obaVar.run();
                    break;
                }
                break;
            case 1:
                qba qbaVar2 = (qba) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                ArrayList arrayList9 = (ArrayList) this.f;
                mv6 mv6Var = (mv6) this.h;
                ArrayList arrayList10 = qbaVar2.c;
                ArrayList arrayList11 = qbaVar2.i;
                int i4 = qbaVar2.a;
                pq7.v1(i4).o4(arrayList6, true);
                pq7.v1(i4).h4(arrayList7, true);
                rn.g(i4).d(arrayList8);
                for (int i5 = 0; i5 < arrayList9.size(); i5++) {
                    qbaVar2.i(((Long) arrayList9.get(i5)).longValue());
                }
                for (int i6 = 0; i6 < mv6Var.m(); i6++) {
                    long j2 = mv6Var.j(i6);
                    fi7 fi7Var = new fi7(qbaVar2.a, (TLRPC.Message) mv6Var.n(i6), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i7 = 0; i7 < arrayList11.size(); i7++) {
                        pba pbaVar = (pba) arrayList11.get(i7);
                        if (pbaVar.a == j2) {
                            pbaVar.c = fi7Var.i1();
                            pbaVar.d = fi7Var;
                        }
                    }
                    for (int i8 = 0; i8 < arrayList10.size(); i8++) {
                        pba pbaVar2 = (pba) arrayList10.get(i8);
                        if (pbaVar2.a == j2) {
                            pbaVar2.c = fi7Var.i1();
                            pbaVar2.d = fi7Var;
                        }
                    }
                }
                qbaVar2.k();
                break;
            case 2:
                bga bgaVar = (bga) this.b;
                Activity activity = (Activity) this.c;
                ef efVar = (ef) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                TLRPC.User user = (TLRPC.User) this.h;
                bgaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        efVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        tk4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                bgaVar.getMessagesController().k4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = km3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = bgaVar.getConnectionsManager().getCurrentTime();
                bgaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                bgaVar.getMessagesController().y.add(tL_dialog);
                bgaVar.getMessagesController().m5(null);
                et7 messagesStorage = bgaVar.getMessagesStorage();
                messagesStorage.a.b(new yb7(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
                bgaVar.getNotificationCenter().k(3, new Object[0]);
                bgaVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new hy9(bgaVar, (byte) 22));
                break;
            case 3:
                final nka nkaVar = (nka) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLMethod_channels_editCreator_layer222 tLMethod_channels_editCreator_layer222 = (TLMethod_channels_editCreator_layer222) this.h;
                if (tL_error != null) {
                    if (nkaVar.d2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nkaVar.d2);
                                alertDialog$Builder.a.V = xo6.M0(hh2.V(nkaVar.R1) ? 2131751245 : 2131751238, null);
                                alertDialog$Builder.a.X = cn.W2(xo6.a0(null, null, 2131751215, nkaVar.R1.title, uwc.k(user2, true)));
                                alertDialog$Builder.j(xo6.M0(2131751219, null), new l9a(nkaVar, user2, b));
                                String M0 = xo6.M0(2131752532, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M0, new we() { // from class: dka
                                    @Override // we
                                    public final void y(ef efVar2, int i9) {
                                        byte b4 = objArr;
                                        nka nkaVar2 = nkaVar;
                                        switch (b4) {
                                            case 0:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    nkaVar2.dismiss();
                                                    T2.presentFragment(new usc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(nkaVar.a).sendRequest(new TLMethod_account_getPassword(), new zi8((Object) nkaVar, (Object) twoStepVerificationActivity, (Object) user2, (byte) 11), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (nkaVar.d2 != null && !hwc.h(k5.a(nkaVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new rh6(5, nkaVar.a, null, nkaVar.d2, T2);
                                        break;
                                    }
                                } else {
                                    e T3 = LaunchActivity.T();
                                    if (T3 != null) {
                                        nkaVar.dismiss();
                                        T3.presentFragment(new aic(1));
                                        break;
                                    }
                                }
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.B0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e T4 = LaunchActivity.T();
                                if (T4 != null) {
                                    el.e0(tL_error, T4, hh2.V(nkaVar.R1), hh2.Y(nkaVar.R1), tLMethod_channels_editCreator_layer222);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(nkaVar.d2);
                            alertDialog$Builder2.a.V = xo6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(nkaVar.d2);
                            linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(nkaVar.d2);
                            int i9 = l8c.d5;
                            n9c.X(textView, i9, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((xo6.a0 ? 5 : 3) | 48);
                            if (hh2.V(nkaVar.R1)) {
                                dg9.r(null, null, 2131751206, new Object[]{uwc.k(user2, true)}, textView);
                            } else {
                                dg9.r(null, null, 2131751224, new Object[]{uwc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, mgf.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(nkaVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(nkaVar.d2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            n9c.s(imageView, i9, null, mode);
                            TextView textView2 = new TextView(nkaVar.d2);
                            n9c.X(textView2, i9, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((xo6.a0 ? 5 : 3) | 48);
                            textView2.setText(cn.W2(xo6.M0(2131751223, null)));
                            if (xo6.a0) {
                                linearLayout2.addView(textView2, mgf.o(-1, -2));
                                linearLayout2.addView(imageView, mgf.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, mgf.o(-2, -2));
                                linearLayout2.addView(textView2, mgf.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(nkaVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(nkaVar.d2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
                            n9c.s(imageView2, i9, null, mode);
                            TextView textView3 = new TextView(nkaVar.d2);
                            n9c.X(textView3, i9, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((xo6.a0 ? 5 : 3) | 48);
                            textView3.setText(cn.W2(xo6.M0(2131751222, null)));
                            if (xo6.a0) {
                                linearLayout3.addView(textView3, mgf.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, mgf.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, mgf.o(-2, -2));
                                linearLayout3.addView(textView3, mgf.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b4 = 1;
                                alertDialog$Builder2.j(xo6.M0(2131751214, null), new we() { // from class: dka
                                    @Override // we
                                    public final void y(ef efVar2, int i92) {
                                        byte b42 = b4;
                                        nka nkaVar2 = nkaVar;
                                        switch (b42) {
                                            case 0:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    nkaVar2.dismiss();
                                                    T22.presentFragment(new usc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b5 = 2;
                                alertDialog$Builder2.g(xo6.M0(2131752532, null), new we() { // from class: dka
                                    @Override // we
                                    public final void y(ef efVar2, int i92) {
                                        byte b42 = b5;
                                        nka nkaVar2 = nkaVar;
                                        switch (b42) {
                                            case 0:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    nkaVar2.dismiss();
                                                    T22.presentFragment(new usc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(nkaVar.d2);
                                n9c.X(textView4, i9, null);
                                textView4.setTextSize(1, 16.0f);
                                dg9.q(textView4, (xo6.a0 ? i2 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b6 = 3;
                                alertDialog$Builder2.g(xo6.M0(2131747393, null), new we() { // from class: dka
                                    @Override // we
                                    public final void y(ef efVar2, int i92) {
                                        byte b42 = b6;
                                        nka nkaVar2 = nkaVar;
                                        switch (b42) {
                                            case 0:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    nkaVar2.dismiss();
                                                    T22.presentFragment(new usc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                nkaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            }
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                } else if (tL_inputCheckPasswordSRP != null) {
                    cf cfVar = nkaVar.T1;
                    if (cfVar != null) {
                        cfVar.run();
                    }
                    nkaVar.dismiss();
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 4:
                eqa eqaVar = (eqa) this.b;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList12 = (ArrayList) this.c;
                unb unbVar = (unb) this.h;
                zpa zpaVar = new zpa(eqaVar);
                zpaVar.f = str2;
                zpaVar.e = str3;
                zpaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList12.size();
                for (int i10 = 0; i10 < size; i10++) {
                    xpa xpaVar = (xpa) arrayList12.get(i10);
                    File file = new File(xpaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            zpaVar.h += length;
                            zpaVar.d.add(xpaVar);
                            zpaVar.a.put(xpaVar.a, xpaVar);
                            hashMap.put(xpaVar.a, zpaVar);
                        }
                    }
                    if (i10 == 0) {
                        cn.g3(new fka(unbVar, b));
                        break;
                    }
                }
                cn.g3(new tz7((Object) eqaVar, (Object) zpaVar, (Object) hashMap, (Object) str3, (Object) unbVar, (byte) 24));
                break;
            case 5:
                eqa eqaVar2 = (eqa) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                fi7 fi7Var2 = (fi7) this.d;
                File file2 = (File) this.e;
                qpa qpaVar = (qpa) this.f;
                String str5 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = fi7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList13 = new ArrayList();
                    arrayList13.add(fi7Var2.k);
                    eqaVar2.getMessagesStorage().n1(arrayList13, false, true, false, 0, false, fi7Var2.r1 ? 1 : 0, 0L);
                    eqaVar2.getNotificationCenter().k(51, fi7Var2.k);
                    qpaVar.g = (TLRPC.PhotoSize) y50.g(1, tL_photo.sizes);
                    qpaVar.h = tL_photo;
                    qpaVar.l = null;
                    if (qpaVar.e == 4) {
                        qpaVar.p = true;
                        eqaVar2.L(qpaVar, qpaVar.x.indexOf(fi7Var2));
                        break;
                    } else {
                        eqaVar2.L(qpaVar, -1);
                        break;
                    }
                } else {
                    if (g41.a) {
                        StringBuilder p = j19.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        tk4.d(p.toString());
                    }
                    qpaVar.c();
                    break;
                }
            case 6:
                eqa eqaVar3 = (eqa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                qpa qpaVar2 = (qpa) this.e;
                String str6 = (String) this.f;
                fi7 fi7Var3 = (fi7) this.h;
                if (tLObject2 instanceof TLRPC.TL_messageMediaPhoto) {
                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo;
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
                    qpaVar2.j = null;
                    qpaVar2.i = null;
                    HashMap hashMap2 = qpaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = qpaVar2.x.indexOf(fi7Var3);
                    ArrayList arrayList14 = qpaVar2.A;
                    if (arrayList14 != null && indexOf >= 0 && indexOf < arrayList14.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) qpaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = qpaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) qpaVar2.E.get(str6 + "_t");
                        }
                    }
                    qpaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        qpaVar2.p = true;
                        eqaVar3.L(qpaVar2, indexOf);
                        break;
                    } else {
                        eqaVar3.s0(qpaVar2, false);
                        break;
                    }
                } else {
                    qpaVar2.c();
                    break;
                }
            case 7:
                final meb mebVar = (meb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                mebVar.getClass();
                if (tLObject3 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList15 = paymentForm.invoice.prices;
                    int size2 = arrayList15.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList15.get(i11);
                        i11++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(mebVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
                    TextView b7 = lpf.b(mebVar.getContext(), 16.0f, l8c.d5, false, null);
                    b7.setText(xo6.M0(2131749919, null));
                    linearLayout4.addView(b7, mgf.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    r3c r3cVar = new r3c(mebVar.getContext(), mebVar.K0);
                    p3c b8 = r3cVar.b(charSequence);
                    b8.setFilled(true);
                    e9b e9bVar = (e9b) b8.getChildAt(0);
                    e9bVar.setTextSize(1, 12.0f);
                    e9bVar.setGravity(17);
                    linearLayout4.addView(r3cVar, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                    alertDialog$Builder3.a.V = xo6.M0(2131749918, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(xo6.M0(2131752532, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(djb.b1(xo6.a0(null, null, 2131749920, Integer.valueOf((int) j))), new we() { // from class: ybb
                        @Override // we
                        public final void y(ef efVar2, int i12) {
                            meb mebVar2 = meb.this;
                            mebVar2.getClass();
                            l31 h = efVar2.h(-1, true, true);
                            h.d();
                            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tLMethod_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(mebVar2.a).sendRequest(tLMethod_payments_sendStarsForm, new do3(mebVar2, h, efVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    mebVar.j().g0(tL_error2, false);
                    break;
                }
                break;
            case 8:
                meb mebVar2 = (meb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                g85[] g85VarArr = (g85[]) this.d;
                Long l = (Long) this.e;
                sta staVar = (sta) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    pq7.v1(mebVar2.a).o4(tL_users_userFull.users, false);
                    pq7.v1(mebVar2.a).h4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        y50.w(xo6.a0(null, null, 2131743188, km3.s(l.longValue())), new d61(g85VarArr[0].c, mebVar2.K0), R.raw.error, 36);
                        break;
                    } else {
                        staVar.run();
                        break;
                    }
                } else {
                    w51 Z = mebVar2.j().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 9:
                ygb ygbVar = (ygb) this.b;
                List list = (List) this.c;
                ej2 ej2Var = (ej2) this.d;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.e;
                bl0 bl0Var = (bl0) this.f;
                Activity activity2 = (Activity) this.h;
                if (list.isEmpty()) {
                    cn.g3(new rfb(ej2Var, null == true ? 1 : 0));
                    break;
                } else {
                    b69 b69Var = (b69) list.get(0);
                    if (b69Var.a() == null) {
                        cn.g3(new rfb(ej2Var, b3));
                        break;
                    } else {
                        TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                        tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(ygbVar.a).sendRequest(tLMethod_payments_canPurchaseStore, new lq0(b69Var, bl0Var, (dyc) ej2Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 6));
                        break;
                    }
                }
            case 10:
                ygb ygbVar2 = (ygb) this.b;
                boolean[] zArr = (boolean[]) this.c;
                fi7 fi7Var4 = (fi7) this.d;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.f;
                kyc kycVar = (kyc) this.h;
                zArr[0] = true;
                ygbVar2.Y(fi7Var4, inputInvoice, tL_payments_paymentFormStars, new ga2(kycVar, b2));
                break;
            case 11:
                ygb ygbVar3 = (ygb) this.b;
                Runnable runnable = (Runnable) this.c;
                fi7 fi7Var5 = (fi7) this.d;
                TLRPC.InputInvoice inputInvoice2 = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = (TLRPC.TL_payments_paymentFormStars) this.f;
                kyc kycVar2 = (kyc) this.h;
                if (ygbVar3.e) {
                    ygbVar3.X(fi7Var5, inputInvoice2, tL_payments_paymentFormStars2, runnable, kycVar2);
                    break;
                } else {
                    ygb.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 12:
                ygb ygbVar4 = (ygb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                fi7 fi7Var6 = (fi7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                zq1 zq1Var = (zq1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    ygbVar4.X(fi7Var6, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, zq1Var, null);
                } else {
                    ygb.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                zq1Var.run();
                break;
            case 13:
                ogb ogbVar = (ogb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                pgb pgbVar = (pgb) this.e;
                kyc kycVar3 = (kyc) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = ogbVar.b;
                int i12 = ogbVar.a;
                HashMap hashMap4 = ogbVar.h;
                ArrayList arrayList16 = ogbVar.e;
                ogbVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList16.remove(tL_starGiftCollection);
                    arrayList16.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i13 = tL_starGiftCollection2.collection_id;
                    pgbVar.d = i13;
                    hashMap4.put(Integer.valueOf(i13), pgbVar);
                    ogbVar.j();
                    j38.f(i12).k(j38.N3, Long.valueOf(j4), ogbVar);
                    kycVar3.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (T = LaunchActivity.T()) != null) {
                        d61.b0(T).g0(tL_error5, false);
                    }
                    arrayList16.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    ogbVar.j();
                    j38.f(i12).k(j38.N3, Long.valueOf(j4), ogbVar);
                    break;
                }
                break;
            case 14:
                iob iobVar = (iob) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if (!(tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) || (str = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) == null) {
                    b3 = 0;
                } else {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    iobVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), cn.M(4.0f), 0, 0);
                if (b3 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 15:
                mpb mpbVar = (mpb) this.b;
                ArrayList arrayList17 = (ArrayList) this.c;
                ArrayList arrayList18 = (ArrayList) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                ArrayList arrayList20 = (ArrayList) this.f;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) mpbVar.e);
                sb.append("{");
                sb.append(mpbVar.d);
                sb.append("} preloadCache {");
                sb.append(upb.k0(arrayList17));
                dg9.s("}", sb);
                ArrayList arrayList21 = mpbVar.g;
                arrayList21.clear();
                arrayList21.addAll(arrayList18);
                mpbVar.t = false;
                int i14 = mpbVar.c;
                pq7.v1(i14).o4(arrayList19, true);
                pq7.v1(i14).h4(arrayList20, true);
                if (mpbVar.v) {
                    mpbVar.v = false;
                    mpbVar.y = null;
                    mpbVar.j();
                    break;
                } else {
                    mpbVar.m.addAll(hashSet);
                    mpbVar.k.clear();
                    for (int i15 = 0; i15 < arrayList17.size(); i15++) {
                        mpbVar.t((fi7) arrayList17.get(i15), true);
                    }
                    mpbVar.d(false);
                    lpb lpbVar = mpbVar.y;
                    if (lpbVar != null) {
                        lpbVar.a(0);
                        mpbVar.y = null;
                    }
                    j38.f(i14).k(j38.G5, mpbVar);
                    break;
                }
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                break;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (eh5) this.d, (String) this.e, (eh5) this.f, (dyc) this.h);
                break;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (dyc) this.h);
                break;
            default:
                int[] iArr2 = (int[]) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                pq7 pq7Var = (pq7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                rkd rkdVar = (rkd) this.f;
                t82 t82Var = (t82) this.h;
                iArr2[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    pq7Var.o4(tL_contacts_resolvedPeer.users, false);
                    pq7Var.h4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User a2 = pq7Var.a2(Long.valueOf(km3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = a2;
                    if (a2 != null) {
                        rkdVar.run();
                        break;
                    }
                }
                t82Var.a(null);
                break;
        }
    }

    public /* synthetic */ nba(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
