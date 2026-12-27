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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class gaa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ gaa(xoa xoaVar, String str, String str2, String str3, ArrayList arrayList, omb ombVar) {
        this.a = (byte) 4;
        this.b = xoaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = ombVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        h1c h1cVar;
        e T;
        String str;
        long j = 0;
        byte b = 5;
        TLRPC.PhotoSize photoSize = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                jaa jaaVar = (jaa) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                haa haaVar = (haa) this.h;
                jaaVar.k = false;
                jaaVar.l = true;
                int i3 = jaaVar.a;
                wp7.w1(i3).q4(arrayList, true);
                wp7.w1(i3).j4(arrayList2, true);
                pn.g(i3).d(arrayList3);
                ArrayList arrayList5 = jaaVar.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                jaaVar.l();
                if (!jaaVar.m) {
                    haaVar.run();
                    break;
                }
                break;
            case 1:
                jaa jaaVar2 = (jaa) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                ArrayList arrayList9 = (ArrayList) this.f;
                dv6 dv6Var = (dv6) this.h;
                ArrayList arrayList10 = jaaVar2.c;
                ArrayList arrayList11 = jaaVar2.i;
                int i4 = jaaVar2.a;
                wp7.w1(i4).q4(arrayList6, true);
                wp7.w1(i4).j4(arrayList7, true);
                pn.g(i4).d(arrayList8);
                for (int i5 = 0; i5 < arrayList9.size(); i5++) {
                    jaaVar2.i(((Long) arrayList9.get(i5)).longValue());
                }
                for (int i6 = 0; i6 < dv6Var.m(); i6++) {
                    long j2 = dv6Var.j(i6);
                    hh7 hh7Var = new hh7(jaaVar2.a, (TLRPC.Message) dv6Var.n(i6), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i7 = 0; i7 < arrayList11.size(); i7++) {
                        iaa iaaVar = (iaa) arrayList11.get(i7);
                        if (iaaVar.a == j2) {
                            iaaVar.c = hh7Var.i1();
                            iaaVar.d = hh7Var;
                        }
                    }
                    for (int i8 = 0; i8 < arrayList10.size(); i8++) {
                        iaa iaaVar2 = (iaa) arrayList10.get(i8);
                        if (iaaVar2.a == j2) {
                            iaaVar2.c = hh7Var.i1();
                            iaaVar2.d = hh7Var;
                        }
                    }
                }
                jaaVar2.k();
                break;
            case 2:
                uea ueaVar = (uea) this.b;
                Activity activity = (Activity) this.c;
                df dfVar = (df) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                TLRPC.User user = (TLRPC.User) this.h;
                ueaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        dfVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        lk4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                ueaVar.getMessagesController().m4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = cm3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = ueaVar.getConnectionsManager().getCurrentTime();
                ueaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                ueaVar.getMessagesController().y.add(tL_dialog);
                ueaVar.getMessagesController().o5(null);
                ms7 messagesStorage = ueaVar.getMessagesStorage();
                messagesStorage.a.b(new cb7(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
                ueaVar.getNotificationCenter().k(3, new Object[0]);
                ueaVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new bx9(ueaVar, (byte) 22));
                break;
            case 3:
                final fja fjaVar = (fja) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                w2c w2cVar = (w2c) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                bxc bxcVar = (bxc) this.h;
                if (tL_error != null) {
                    if (fjaVar.d2 != null) {
                        byte b3 = 7;
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (w2cVar == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fjaVar.d2);
                                alertDialog$Builder.a.V = oo6.M0(xg2.V(fjaVar.R1) ? 2131751245 : 2131751238, null);
                                alertDialog$Builder.a.X = an.X2(oo6.a0(null, null, 2131751215, fjaVar.R1.title, nee.k(user2, true)));
                                alertDialog$Builder.j(oo6.M0(2131751219, null), new m5a(fjaVar, user2, b3));
                                String M0 = oo6.M0(2131752532, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M0, new ve() { // from class: via
                                    @Override // ve
                                    public final void o(df dfVar2, int i9) {
                                        byte b4 = objArr;
                                        fja fjaVar2 = fjaVar;
                                        switch (b4) {
                                            case 0:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    fjaVar2.dismiss();
                                                    T2.presentFragment(new mae(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(fjaVar.a).sendRequest(new hrc(), new l39(fjaVar, twoStepVerificationActivity, user2, b3), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (fjaVar.d2 != null && !aee.h(k5.a(fjaVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new ih6(5, fjaVar.a, null, fjaVar.d2, T2);
                                        break;
                                    }
                                } else {
                                    e T3 = LaunchActivity.T();
                                    if (T3 != null) {
                                        fjaVar.dismiss();
                                        T3.presentFragment(new rzd(1));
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
                                    dl.e0(tL_error, T4, xg2.V(fjaVar.R1), xg2.Y(fjaVar.R1), bxcVar);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(fjaVar.d2);
                            alertDialog$Builder2.a.V = oo6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(fjaVar.d2);
                            linearLayout.setPadding(an.M(24.0f), an.M(2.0f), an.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(fjaVar.d2);
                            int i9 = fqd.d5;
                            hrd.X(textView, i9, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((oo6.a0 ? 5 : 3) | 48);
                            if (xg2.V(fjaVar.R1)) {
                                dd9.q(null, null, 2131751206, new Object[]{nee.k(user2, true)}, textView);
                            } else {
                                dd9.q(null, null, 2131751224, new Object[]{nee.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, hyg.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(fjaVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(fjaVar.d2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            hrd.s(imageView, i9, null, mode);
                            TextView textView2 = new TextView(fjaVar.d2);
                            hrd.X(textView2, i9, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((oo6.a0 ? 5 : 3) | 48);
                            textView2.setText(an.X2(oo6.M0(2131751223, null)));
                            if (oo6.a0) {
                                linearLayout2.addView(textView2, hyg.o(-1, -2));
                                linearLayout2.addView(imageView, hyg.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, hyg.o(-2, -2));
                                linearLayout2.addView(textView2, hyg.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(fjaVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(fjaVar.d2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(oo6.a0 ? an.M(11.0f) : 0, an.M(9.0f), oo6.a0 ? 0 : an.M(11.0f), 0);
                            hrd.s(imageView2, i9, null, mode);
                            TextView textView3 = new TextView(fjaVar.d2);
                            hrd.X(textView3, i9, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((oo6.a0 ? 5 : 3) | 48);
                            textView3.setText(an.X2(oo6.M0(2131751222, null)));
                            if (oo6.a0) {
                                linearLayout3.addView(textView3, hyg.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, hyg.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, hyg.o(-2, -2));
                                linearLayout3.addView(textView3, hyg.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b4 = 1;
                                alertDialog$Builder2.j(oo6.M0(2131751214, null), new ve() { // from class: via
                                    @Override // ve
                                    public final void o(df dfVar2, int i92) {
                                        byte b42 = b4;
                                        fja fjaVar2 = fjaVar;
                                        switch (b42) {
                                            case 0:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    fjaVar2.dismiss();
                                                    T22.presentFragment(new mae(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b5 = 2;
                                alertDialog$Builder2.g(oo6.M0(2131752532, null), new ve() { // from class: via
                                    @Override // ve
                                    public final void o(df dfVar2, int i92) {
                                        byte b42 = b5;
                                        fja fjaVar2 = fjaVar;
                                        switch (b42) {
                                            case 0:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    fjaVar2.dismiss();
                                                    T22.presentFragment(new mae(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(fjaVar.d2);
                                hrd.X(textView4, i9, null);
                                textView4.setTextSize(1, 16.0f);
                                dd9.p(textView4, (oo6.a0 ? i2 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, hyg.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b6 = 3;
                                alertDialog$Builder2.g(oo6.M0(2131747396, null), new ve() { // from class: via
                                    @Override // ve
                                    public final void o(df dfVar2, int i92) {
                                        byte b42 = b6;
                                        fja fjaVar2 = fjaVar;
                                        switch (b42) {
                                            case 0:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    fjaVar2.dismiss();
                                                    T22.presentFragment(new mae(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                fjaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            }
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                } else if (w2cVar != null) {
                    bf bfVar = fjaVar.T1;
                    if (bfVar != null) {
                        bfVar.run();
                    }
                    fjaVar.dismiss();
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 4:
                xoa xoaVar = (xoa) this.b;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList12 = (ArrayList) this.c;
                omb ombVar = (omb) this.h;
                soa soaVar = new soa(xoaVar);
                soaVar.f = str2;
                soaVar.e = str3;
                soaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList12.size();
                for (int i10 = 0; i10 < size; i10++) {
                    qoa qoaVar = (qoa) arrayList12.get(i10);
                    File file = new File(qoaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            soaVar.h += length;
                            soaVar.d.add(qoaVar);
                            soaVar.a.put(qoaVar.a, qoaVar);
                            hashMap.put(qoaVar.a, soaVar);
                        }
                    }
                    if (i10 == 0) {
                        an.h3(new xia(ombVar, (byte) 6));
                        break;
                    }
                }
                an.h3(new cs7(xoaVar, soaVar, hashMap, str3, ombVar, (byte) 24));
                break;
            case 5:
                xoa xoaVar2 = (xoa) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                hh7 hh7Var2 = (hh7) this.d;
                File file2 = (File) this.e;
                joa joaVar = (joa) this.f;
                String str5 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = hh7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList13 = new ArrayList();
                    arrayList13.add(hh7Var2.k);
                    xoaVar2.getMessagesStorage().o1(arrayList13, false, true, false, 0, false, hh7Var2.r1 ? 1 : 0, 0L);
                    xoaVar2.getNotificationCenter().k(51, hh7Var2.k);
                    joaVar.g = (TLRPC.PhotoSize) w50.g(1, tL_photo.sizes);
                    joaVar.h = tL_photo;
                    joaVar.l = null;
                    if (joaVar.e == 4) {
                        joaVar.p = true;
                        xoaVar2.L(joaVar, joaVar.x.indexOf(hh7Var2));
                        break;
                    } else {
                        xoaVar2.L(joaVar, -1);
                        break;
                    }
                } else {
                    if (z31.a) {
                        StringBuilder p = g09.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        lk4.d(p.toString());
                    }
                    joaVar.c();
                    break;
                }
            case 6:
                xoa xoaVar3 = (xoa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                joa joaVar2 = (joa) this.e;
                String str6 = (String) this.f;
                hh7 hh7Var3 = (hh7) this.h;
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
                    joaVar2.j = null;
                    joaVar2.i = null;
                    HashMap hashMap2 = joaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = joaVar2.x.indexOf(hh7Var3);
                    ArrayList arrayList14 = joaVar2.A;
                    if (arrayList14 != null && indexOf >= 0 && indexOf < arrayList14.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) joaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = joaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) joaVar2.E.get(str6 + "_t");
                        }
                    }
                    joaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        joaVar2.p = true;
                        xoaVar3.L(joaVar2, indexOf);
                        break;
                    } else {
                        xoaVar3.s0(joaVar2, false);
                        break;
                    }
                } else {
                    joaVar2.c();
                    break;
                }
            case 7:
                final hdb hdbVar = (hdb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                hdbVar.getClass();
                if (tLObject3 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                    ArrayList<n4c> arrayList15 = paymentForm.invoice.prices;
                    int size2 = arrayList15.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        n4c n4cVar = arrayList15.get(i11);
                        i11++;
                        j += n4cVar.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(hdbVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(an.M(23.0f), 0, an.M(23.0f), 0);
                    TextView b7 = q7h.b(hdbVar.getContext(), 16.0f, fqd.d5, false, null);
                    b7.setText(oo6.M0(2131749918, null));
                    linearLayout4.addView(b7, hyg.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    nld nldVar = new nld(hdbVar.getContext(), hdbVar.K0);
                    lld b8 = nldVar.b(charSequence);
                    b8.setFilled(true);
                    y7b y7bVar = (y7b) b8.getChildAt(0);
                    y7bVar.setTextSize(1, 12.0f);
                    y7bVar.setGravity(17);
                    linearLayout4.addView(nldVar, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, hdbVar.K0, hdbVar.getContext());
                    alertDialog$Builder3.a.V = oo6.M0(2131749917, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(oo6.M0(2131752532, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(xhb.b1(oo6.a0(null, null, 2131749919, Integer.valueOf((int) j))), new ve() { // from class: rab
                        @Override // ve
                        public final void o(df dfVar2, int i12) {
                            hdb hdbVar2 = hdb.this;
                            hdbVar2.getClass();
                            e31 h = dfVar2.h(-1, true, true);
                            h.d();
                            rdd rddVar = new rdd();
                            rddVar.form_id = paymentForm.form_id;
                            rddVar.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(hdbVar2.a).sendRequest(rddVar, new vn3(hdbVar2, h, dfVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    hdbVar.j().g0(tL_error2, false);
                    break;
                }
                break;
            case 8:
                hdb hdbVar2 = (hdb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                a85[] a85VarArr = (a85[]) this.d;
                Long l = (Long) this.e;
                hxa hxaVar = (hxa) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (tLObject4 instanceof epc) {
                    epc epcVar = (epc) tLObject4;
                    wp7.w1(hdbVar2.a).q4(epcVar.users, false);
                    wp7.w1(hdbVar2.a).j4(epcVar.chats, false);
                    TLRPC.UserFull userFull = epcVar.full_user;
                    if (userFull != null && (h1cVar = userFull.disallowed_stargifts) != null && h1cVar.disallow_unique_stargifts) {
                        w50.w(oo6.a0(null, null, 2131743191, cm3.s(l.longValue())), new w51(a85VarArr[0].c, hdbVar2.K0), R.raw.error, 36);
                        break;
                    } else {
                        hxaVar.run();
                        break;
                    }
                } else {
                    p51 Z = hdbVar2.j().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 9:
                tfb tfbVar = (tfb) this.b;
                List list = (List) this.c;
                ui2 ui2Var = (ui2) this.d;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.e;
                yk0 yk0Var = (yk0) this.f;
                Activity activity2 = (Activity) this.h;
                if (list.isEmpty()) {
                    an.h3(new meb(ui2Var, null == true ? 1 : 0));
                    break;
                } else {
                    x49 x49Var = (x49) list.get(0);
                    if (x49Var.a() == null) {
                        an.h3(new meb(ui2Var, b2));
                        break;
                    } else {
                        jbd jbdVar = new jbd();
                        jbdVar.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(tfbVar.a).sendRequest(jbdVar, new hq0(x49Var, yk0Var, (xfe) ui2Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 6));
                        break;
                    }
                }
            case 10:
                tfb tfbVar2 = (tfb) this.b;
                boolean[] zArr = (boolean[]) this.c;
                hh7 hh7Var4 = (hh7) this.d;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.f;
                ege egeVar = (ege) this.h;
                zArr[0] = true;
                tfbVar2.Y(hh7Var4, inputInvoice, tL_payments_paymentFormStars, new y92(egeVar, b));
                break;
            case 11:
                tfb tfbVar3 = (tfb) this.b;
                Runnable runnable = (Runnable) this.c;
                hh7 hh7Var5 = (hh7) this.d;
                TLRPC.InputInvoice inputInvoice2 = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = (TLRPC.TL_payments_paymentFormStars) this.f;
                ege egeVar2 = (ege) this.h;
                if (tfbVar3.e) {
                    tfbVar3.X(hh7Var5, inputInvoice2, tL_payments_paymentFormStars2, runnable, egeVar2);
                    break;
                } else {
                    tfb.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 12:
                tfb tfbVar4 = (tfb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                hh7 hh7Var6 = (hh7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                sq1 sq1Var = (sq1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    tfbVar4.X(hh7Var6, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, sq1Var, null);
                } else {
                    tfb.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                sq1Var.run();
                break;
            case 13:
                jfb jfbVar = (jfb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                kfb kfbVar = (kfb) this.e;
                ege egeVar3 = (ege) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = jfbVar.b;
                int i12 = jfbVar.a;
                HashMap hashMap4 = jfbVar.h;
                ArrayList arrayList16 = jfbVar.e;
                jfbVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList16.remove(tL_starGiftCollection);
                    arrayList16.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i13 = tL_starGiftCollection2.collection_id;
                    kfbVar.d = i13;
                    hashMap4.put(Integer.valueOf(i13), kfbVar);
                    jfbVar.j();
                    q28.f(i12).k(q28.N3, Long.valueOf(j4), jfbVar);
                    egeVar3.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (T = LaunchActivity.T()) != null) {
                        w51.b0(T).g0(tL_error5, false);
                    }
                    arrayList16.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    jfbVar.j();
                    q28.f(i12).k(q28.N3, Long.valueOf(j4), jfbVar);
                    break;
                }
                break;
            case 14:
                cnb cnbVar = (cnb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if (!(tLObject7 instanceof moc) || (str = ((moc) tLObject7).short_name) == null) {
                    b2 = 0;
                } else {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    cnbVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), an.M(4.0f), 0, 0);
                if (b2 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 15:
                gob gobVar = (gob) this.b;
                ArrayList arrayList17 = (ArrayList) this.c;
                ArrayList arrayList18 = (ArrayList) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                ArrayList arrayList20 = (ArrayList) this.f;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) gobVar.e);
                sb.append("{");
                sb.append(gobVar.d);
                sb.append("} preloadCache {");
                sb.append(nob.k0(arrayList17));
                dd9.r("}", sb);
                ArrayList arrayList21 = gobVar.g;
                arrayList21.clear();
                arrayList21.addAll(arrayList18);
                gobVar.t = false;
                int i14 = gobVar.c;
                wp7.w1(i14).q4(arrayList19, true);
                wp7.w1(i14).j4(arrayList20, true);
                if (gobVar.v) {
                    gobVar.v = false;
                    gobVar.y = null;
                    gobVar.j();
                    break;
                } else {
                    gobVar.m.addAll(hashSet);
                    gobVar.k.clear();
                    for (int i15 = 0; i15 < arrayList17.size(); i15++) {
                        gobVar.t((hh7) arrayList17.get(i15), true);
                    }
                    gobVar.d(false);
                    fob fobVar = gobVar.y;
                    if (fobVar != null) {
                        fobVar.a(0);
                        gobVar.y = null;
                    }
                    q28.f(i14).k(q28.G5, gobVar);
                    break;
                }
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                break;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (tg5) this.d, (String) this.e, (tg5) this.f, (xfe) this.h);
                break;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (xfe) this.h);
                break;
            default:
                int[] iArr2 = (int[]) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                wp7 wp7Var = (wp7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                j2f j2fVar = (j2f) this.f;
                l82 l82Var = (l82) this.h;
                iArr2[0] = 0;
                if (tLObject8 instanceof aic) {
                    aic aicVar = (aic) tLObject8;
                    wp7Var.q4(aicVar.users, false);
                    wp7Var.j4(aicVar.chats, false);
                    TLRPC.User b22 = wp7Var.b2(Long.valueOf(cm3.n(aicVar.peer)));
                    userArr[0] = b22;
                    if (b22 != null) {
                        j2fVar.run();
                        break;
                    }
                }
                l82Var.a(null);
                break;
        }
    }

    public /* synthetic */ gaa(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
