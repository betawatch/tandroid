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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ fba(wpa wpaVar, String str, String str2, String str3, ArrayList arrayList, nnb nnbVar) {
        this.a = (byte) 4;
        this.b = wpaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = nnbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        o2c o2cVar;
        e T;
        String str;
        long j = 0;
        byte b = 5;
        TLRPC.PhotoSize photoSize = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                iba ibaVar = (iba) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                gba gbaVar = (gba) this.h;
                ibaVar.k = false;
                ibaVar.l = true;
                int i3 = ibaVar.a;
                kq7.w1(i3).q4(arrayList, true);
                kq7.w1(i3).j4(arrayList2, true);
                pn.g(i3).d(arrayList3);
                ArrayList arrayList5 = ibaVar.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                ibaVar.l();
                if (!ibaVar.m) {
                    gbaVar.run();
                    break;
                }
                break;
            case 1:
                iba ibaVar2 = (iba) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                ArrayList arrayList9 = (ArrayList) this.f;
                fv6 fv6Var = (fv6) this.h;
                ArrayList arrayList10 = ibaVar2.c;
                ArrayList arrayList11 = ibaVar2.i;
                int i4 = ibaVar2.a;
                kq7.w1(i4).q4(arrayList6, true);
                kq7.w1(i4).j4(arrayList7, true);
                pn.g(i4).d(arrayList8);
                for (int i5 = 0; i5 < arrayList9.size(); i5++) {
                    ibaVar2.i(((Long) arrayList9.get(i5)).longValue());
                }
                for (int i6 = 0; i6 < fv6Var.m(); i6++) {
                    long j2 = fv6Var.j(i6);
                    vh7 vh7Var = new vh7(ibaVar2.a, (TLRPC.Message) fv6Var.n(i6), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i7 = 0; i7 < arrayList11.size(); i7++) {
                        hba hbaVar = (hba) arrayList11.get(i7);
                        if (hbaVar.a == j2) {
                            hbaVar.c = vh7Var.i1();
                            hbaVar.d = vh7Var;
                        }
                    }
                    for (int i8 = 0; i8 < arrayList10.size(); i8++) {
                        hba hbaVar2 = (hba) arrayList10.get(i8);
                        if (hbaVar2.a == j2) {
                            hbaVar2.c = vh7Var.i1();
                            hbaVar2.d = vh7Var;
                        }
                    }
                }
                ibaVar2.k();
                break;
            case 2:
                tfa tfaVar = (tfa) this.b;
                Activity activity = (Activity) this.c;
                df dfVar = (df) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                TLRPC.User user = (TLRPC.User) this.h;
                tfaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        dfVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        mk4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                tfaVar.getMessagesController().m4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = dm3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = tfaVar.getConnectionsManager().getCurrentTime();
                tfaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                tfaVar.getMessagesController().y.add(tL_dialog);
                tfaVar.getMessagesController().o5(null);
                at7 messagesStorage = tfaVar.getMessagesStorage();
                messagesStorage.a.b(new qb7(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
                tfaVar.getNotificationCenter().k(3, new Object[0]);
                tfaVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new ay9(tfaVar, (byte) 22));
                break;
            case 3:
                final gka gkaVar = (gka) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                d4c d4cVar = (d4c) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                jyc jycVar = (jyc) this.h;
                if (tL_error != null) {
                    if (gkaVar.d2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (d4cVar == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gkaVar.d2);
                                alertDialog$Builder.a.V = qo6.M0(yg2.V(gkaVar.R1) ? 2131751245 : 2131751238, null);
                                alertDialog$Builder.a.X = an.X2(qo6.a0(null, null, 2131751215, gkaVar.R1.title, zfe.k(user2, true)));
                                alertDialog$Builder.j(qo6.M0(2131751219, null), new m6a((Object) gkaVar, (Object) user2, (byte) 7));
                                String M0 = qo6.M0(2131752532, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M0, new ve() { // from class: wja
                                    @Override // ve
                                    public final void o(df dfVar2, int i9) {
                                        byte b3 = objArr;
                                        gka gkaVar2 = gkaVar;
                                        switch (b3) {
                                            case 0:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    gkaVar2.dismiss();
                                                    T2.presentFragment(new ybe(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(gkaVar.a).sendRequest(new psc(), new ui8((Object) gkaVar, (Object) twoStepVerificationActivity, (Object) user2, (byte) 10), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (gkaVar.d2 != null && !mfe.h(k5.a(gkaVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new kh6(5, gkaVar.a, null, gkaVar.d2, T2);
                                        break;
                                    }
                                } else {
                                    e T3 = LaunchActivity.T();
                                    if (T3 != null) {
                                        gkaVar.dismiss();
                                        T3.presentFragment(new d1e(1));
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
                                    dl.e0(tL_error, T4, yg2.V(gkaVar.R1), yg2.Y(gkaVar.R1), jycVar);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(gkaVar.d2);
                            alertDialog$Builder2.a.V = qo6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(gkaVar.d2);
                            linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(gkaVar.d2);
                            int i9 = ord.d5;
                            qsd.X(textView, i9, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((qo6.a0 ? 5 : 3) | 48);
                            if (yg2.V(gkaVar.R1)) {
                                de9.q(null, null, 2131751206, new Object[]{zfe.k(user2, true)}, textView);
                            } else {
                                de9.q(null, null, 2131751224, new Object[]{zfe.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, tzg.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(gkaVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(gkaVar.d2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(qo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), qo6.a0 ? 0 : an.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            qsd.s(imageView, i9, null, mode);
                            TextView textView2 = new TextView(gkaVar.d2);
                            qsd.X(textView2, i9, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((qo6.a0 ? 5 : 3) | 48);
                            textView2.setText(an.X2(qo6.M0(2131751223, null)));
                            if (qo6.a0) {
                                linearLayout2.addView(textView2, tzg.o(-1, -2));
                                linearLayout2.addView(imageView, tzg.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, tzg.o(-2, -2));
                                linearLayout2.addView(textView2, tzg.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(gkaVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(gkaVar.d2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(qo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), qo6.a0 ? 0 : an.M(11.0f), 0);
                            qsd.s(imageView2, i9, null, mode);
                            TextView textView3 = new TextView(gkaVar.d2);
                            qsd.X(textView3, i9, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((qo6.a0 ? 5 : 3) | 48);
                            textView3.setText(an.X2(qo6.M0(2131751222, null)));
                            if (qo6.a0) {
                                linearLayout3.addView(textView3, tzg.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, tzg.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, tzg.o(-2, -2));
                                linearLayout3.addView(textView3, tzg.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b3 = 1;
                                alertDialog$Builder2.j(qo6.M0(2131751214, null), new ve() { // from class: wja
                                    @Override // ve
                                    public final void o(df dfVar2, int i92) {
                                        byte b32 = b3;
                                        gka gkaVar2 = gkaVar;
                                        switch (b32) {
                                            case 0:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    gkaVar2.dismiss();
                                                    T22.presentFragment(new ybe(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b4 = 2;
                                alertDialog$Builder2.g(qo6.M0(2131752532, null), new ve() { // from class: wja
                                    @Override // ve
                                    public final void o(df dfVar2, int i92) {
                                        byte b32 = b4;
                                        gka gkaVar2 = gkaVar;
                                        switch (b32) {
                                            case 0:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    gkaVar2.dismiss();
                                                    T22.presentFragment(new ybe(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(gkaVar.d2);
                                qsd.X(textView4, i9, null);
                                textView4.setTextSize(1, 16.0f);
                                de9.p(textView4, (qo6.a0 ? i2 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, tzg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b5 = 3;
                                alertDialog$Builder2.g(qo6.M0(2131747396, null), new ve() { // from class: wja
                                    @Override // ve
                                    public final void o(df dfVar2, int i92) {
                                        byte b32 = b5;
                                        gka gkaVar2 = gkaVar;
                                        switch (b32) {
                                            case 0:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    gkaVar2.dismiss();
                                                    T22.presentFragment(new ybe(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                gkaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            }
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                } else if (d4cVar != null) {
                    bf bfVar = gkaVar.T1;
                    if (bfVar != null) {
                        bfVar.run();
                    }
                    gkaVar.dismiss();
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 4:
                wpa wpaVar = (wpa) this.b;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList12 = (ArrayList) this.c;
                nnb nnbVar = (nnb) this.h;
                rpa rpaVar = new rpa(wpaVar);
                rpaVar.f = str2;
                rpaVar.e = str3;
                rpaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList12.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ppa ppaVar = (ppa) arrayList12.get(i10);
                    File file = new File(ppaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            rpaVar.h += length;
                            rpaVar.d.add(ppaVar);
                            rpaVar.a.put(ppaVar.a, ppaVar);
                            hashMap.put(ppaVar.a, rpaVar);
                        }
                    }
                    if (i10 == 0) {
                        an.h3(new yja(nnbVar, (byte) 6));
                        break;
                    }
                }
                an.h3(new qs7(wpaVar, rpaVar, hashMap, str3, nnbVar, (byte) 24));
                break;
            case 5:
                wpa wpaVar2 = (wpa) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                vh7 vh7Var2 = (vh7) this.d;
                File file2 = (File) this.e;
                ipa ipaVar = (ipa) this.f;
                String str5 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = vh7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList13 = new ArrayList();
                    arrayList13.add(vh7Var2.k);
                    wpaVar2.getMessagesStorage().o1(arrayList13, false, true, false, 0, false, vh7Var2.r1 ? 1 : 0, 0L);
                    wpaVar2.getNotificationCenter().k(51, vh7Var2.k);
                    ipaVar.g = (TLRPC.PhotoSize) w50.g(1, tL_photo.sizes);
                    ipaVar.h = tL_photo;
                    ipaVar.l = null;
                    if (ipaVar.e == 4) {
                        ipaVar.p = true;
                        wpaVar2.L(ipaVar, ipaVar.x.indexOf(vh7Var2));
                        break;
                    } else {
                        wpaVar2.L(ipaVar, -1);
                        break;
                    }
                } else {
                    if (a41.a) {
                        StringBuilder p = g19.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        mk4.d(p.toString());
                    }
                    ipaVar.c();
                    break;
                }
            case 6:
                wpa wpaVar3 = (wpa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                ipa ipaVar2 = (ipa) this.e;
                String str6 = (String) this.f;
                vh7 vh7Var3 = (vh7) this.h;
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
                    ipaVar2.j = null;
                    ipaVar2.i = null;
                    HashMap hashMap2 = ipaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = ipaVar2.x.indexOf(vh7Var3);
                    ArrayList arrayList14 = ipaVar2.A;
                    if (arrayList14 != null && indexOf >= 0 && indexOf < arrayList14.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) ipaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = ipaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) ipaVar2.E.get(str6 + "_t");
                        }
                    }
                    ipaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        ipaVar2.p = true;
                        wpaVar3.L(ipaVar2, indexOf);
                        break;
                    } else {
                        wpaVar3.s0(ipaVar2, false);
                        break;
                    }
                } else {
                    ipaVar2.c();
                    break;
                }
            case 7:
                final geb gebVar = (geb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                gebVar.getClass();
                if (tLObject3 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                    ArrayList<u5c> arrayList15 = paymentForm.invoice.prices;
                    int size2 = arrayList15.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        u5c u5cVar = arrayList15.get(i11);
                        i11++;
                        j += u5cVar.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(gebVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
                    TextView b6 = c9h.b(gebVar.getContext(), 16.0f, ord.d5, false, null);
                    b6.setText(qo6.M0(2131749918, null));
                    linearLayout4.addView(b6, tzg.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    wmd wmdVar = new wmd(gebVar.getContext(), gebVar.K0);
                    umd b7 = wmdVar.b(charSequence);
                    b7.setFilled(true);
                    x8b x8bVar = (x8b) b7.getChildAt(0);
                    x8bVar.setTextSize(1, 12.0f);
                    x8bVar.setGravity(17);
                    linearLayout4.addView(wmdVar, tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, gebVar.K0, gebVar.getContext());
                    alertDialog$Builder3.a.V = qo6.M0(2131749917, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(qo6.M0(2131752532, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(wib.b1(qo6.a0(null, null, 2131749919, Integer.valueOf((int) j))), new ve() { // from class: rbb
                        @Override // ve
                        public final void o(df dfVar2, int i12) {
                            geb gebVar2 = geb.this;
                            gebVar2.getClass();
                            f31 h = dfVar2.h(-1, true, true);
                            h.d();
                            bfd bfdVar = new bfd();
                            bfdVar.form_id = paymentForm.form_id;
                            bfdVar.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(gebVar2.a).sendRequest(bfdVar, new wn3(gebVar2, h, dfVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    gebVar.j().g0(tL_error2, false);
                    break;
                }
                break;
            case 8:
                geb gebVar2 = (geb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                b85[] b85VarArr = (b85[]) this.d;
                Long l = (Long) this.e;
                kta ktaVar = (kta) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (tLObject4 instanceof mqc) {
                    mqc mqcVar = (mqc) tLObject4;
                    kq7.w1(gebVar2.a).q4(mqcVar.users, false);
                    kq7.w1(gebVar2.a).j4(mqcVar.chats, false);
                    TLRPC.UserFull userFull = mqcVar.full_user;
                    if (userFull != null && (o2cVar = userFull.disallowed_stargifts) != null && o2cVar.disallow_unique_stargifts) {
                        w50.w(qo6.a0(null, null, 2131743191, dm3.s(l.longValue())), new x51(b85VarArr[0].c, gebVar2.K0), R.raw.error, 36);
                        break;
                    } else {
                        ktaVar.run();
                        break;
                    }
                } else {
                    q51 Z = gebVar2.j().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 9:
                sgb sgbVar = (sgb) this.b;
                List list = (List) this.c;
                vi2 vi2Var = (vi2) this.d;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.e;
                yk0 yk0Var = (yk0) this.f;
                Activity activity2 = (Activity) this.h;
                if (list.isEmpty()) {
                    an.h3(new lfb(vi2Var, null == true ? 1 : 0));
                    break;
                } else {
                    w59 w59Var = (w59) list.get(0);
                    if (w59Var.a() == null) {
                        an.h3(new lfb(vi2Var, b2));
                        break;
                    } else {
                        tcd tcdVar = new tcd();
                        tcdVar.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(sgbVar.a).sendRequest(tcdVar, new hq0(w59Var, yk0Var, (jhe) vi2Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 6));
                        break;
                    }
                }
            case 10:
                sgb sgbVar2 = (sgb) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vh7 vh7Var4 = (vh7) this.d;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.f;
                qhe qheVar = (qhe) this.h;
                zArr[0] = true;
                sgbVar2.Y(vh7Var4, inputInvoice, tL_payments_paymentFormStars, new z92(qheVar, b));
                break;
            case 11:
                sgb sgbVar3 = (sgb) this.b;
                Runnable runnable = (Runnable) this.c;
                vh7 vh7Var5 = (vh7) this.d;
                TLRPC.InputInvoice inputInvoice2 = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = (TLRPC.TL_payments_paymentFormStars) this.f;
                qhe qheVar2 = (qhe) this.h;
                if (sgbVar3.e) {
                    sgbVar3.X(vh7Var5, inputInvoice2, tL_payments_paymentFormStars2, runnable, qheVar2);
                    break;
                } else {
                    sgb.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 12:
                sgb sgbVar4 = (sgb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                vh7 vh7Var6 = (vh7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                tq1 tq1Var = (tq1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    sgbVar4.X(vh7Var6, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, tq1Var, null);
                } else {
                    sgb.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                tq1Var.run();
                break;
            case 13:
                igb igbVar = (igb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                jgb jgbVar = (jgb) this.e;
                qhe qheVar3 = (qhe) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = igbVar.b;
                int i12 = igbVar.a;
                HashMap hashMap4 = igbVar.h;
                ArrayList arrayList16 = igbVar.e;
                igbVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList16.remove(tL_starGiftCollection);
                    arrayList16.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i13 = tL_starGiftCollection2.collection_id;
                    jgbVar.d = i13;
                    hashMap4.put(Integer.valueOf(i13), jgbVar);
                    igbVar.j();
                    e38.f(i12).k(e38.N3, Long.valueOf(j4), igbVar);
                    qheVar3.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (T = LaunchActivity.T()) != null) {
                        x51.b0(T).g0(tL_error5, false);
                    }
                    arrayList16.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    igbVar.j();
                    e38.f(i12).k(e38.N3, Long.valueOf(j4), igbVar);
                    break;
                }
                break;
            case 14:
                bob bobVar = (bob) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if (!(tLObject7 instanceof upc) || (str = ((upc) tLObject7).short_name) == null) {
                    b2 = 0;
                } else {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    bobVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), an.M(4.0f), 0, 0);
                if (b2 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 15:
                fpb fpbVar = (fpb) this.b;
                ArrayList arrayList17 = (ArrayList) this.c;
                ArrayList arrayList18 = (ArrayList) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                ArrayList arrayList20 = (ArrayList) this.f;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) fpbVar.e);
                sb.append("{");
                sb.append(fpbVar.d);
                sb.append("} preloadCache {");
                sb.append(npb.k0(arrayList17));
                de9.r("}", sb);
                ArrayList arrayList21 = fpbVar.g;
                arrayList21.clear();
                arrayList21.addAll(arrayList18);
                fpbVar.t = false;
                int i14 = fpbVar.c;
                kq7.w1(i14).q4(arrayList19, true);
                kq7.w1(i14).j4(arrayList20, true);
                if (fpbVar.v) {
                    fpbVar.v = false;
                    fpbVar.y = null;
                    fpbVar.j();
                    break;
                } else {
                    fpbVar.m.addAll(hashSet);
                    fpbVar.k.clear();
                    for (int i15 = 0; i15 < arrayList17.size(); i15++) {
                        fpbVar.t((vh7) arrayList17.get(i15), true);
                    }
                    fpbVar.d(false);
                    epb epbVar = fpbVar.y;
                    if (epbVar != null) {
                        epbVar.a(0);
                        fpbVar.y = null;
                    }
                    e38.f(i14).k(e38.G5, fpbVar);
                    break;
                }
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                break;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (vg5) this.d, (String) this.e, (vg5) this.f, (jhe) this.h);
                break;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (jhe) this.h);
                break;
            default:
                int[] iArr2 = (int[]) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                kq7 kq7Var = (kq7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                y3f y3fVar = (y3f) this.f;
                m82 m82Var = (m82) this.h;
                iArr2[0] = 0;
                if (tLObject8 instanceof ijc) {
                    ijc ijcVar = (ijc) tLObject8;
                    kq7Var.q4(ijcVar.users, false);
                    kq7Var.j4(ijcVar.chats, false);
                    TLRPC.User b22 = kq7Var.b2(Long.valueOf(dm3.n(ijcVar.peer)));
                    userArr[0] = b22;
                    if (b22 != null) {
                        y3fVar.run();
                        break;
                    }
                }
                m82Var.a(null);
                break;
        }
    }

    public /* synthetic */ fba(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
