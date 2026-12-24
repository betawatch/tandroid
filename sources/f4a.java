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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ f4a(pia piaVar, String str, String str2, String str3, ArrayList arrayList, zfb zfbVar) {
        this.a = (byte) 3;
        this.b = piaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = zfbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        e T;
        String str;
        long j = 0;
        TLRPC.PhotoSize photoSize = null;
        byte b = 1;
        switch (this.a) {
            case 0:
                h4a h4aVar = (h4a) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                kp6 kp6Var = (kp6) this.h;
                ArrayList arrayList5 = h4aVar.c;
                ArrayList arrayList6 = h4aVar.i;
                int i2 = h4aVar.a;
                pk7.u1(i2).m4(arrayList, true);
                pk7.u1(i2).f4(arrayList2, true);
                qm.g(i2).d(arrayList3);
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    h4aVar.i(((Long) arrayList4.get(i3)).longValue());
                }
                for (int i4 = 0; i4 < kp6Var.m(); i4++) {
                    long j2 = kp6Var.j(i4);
                    fc7 fc7Var = new fc7(h4aVar.a, (TLRPC.Message) kp6Var.n(i4), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                        g4a g4aVar = (g4a) arrayList6.get(i5);
                        if (g4aVar.a == j2) {
                            g4aVar.c = fc7Var.i1();
                            g4aVar.d = fc7Var;
                        }
                    }
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        g4a g4aVar2 = (g4a) arrayList5.get(i6);
                        if (g4aVar2.a == j2) {
                            g4aVar2.c = fc7Var.i1();
                            g4aVar2.d = fc7Var;
                        }
                    }
                }
                h4aVar.k();
                break;
            case 1:
                q8a q8aVar = (q8a) this.b;
                Activity activity = (Activity) this.c;
                de deVar = (de) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                TLRPC.User user = (TLRPC.User) this.h;
                q8aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        zf4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                q8aVar.getMessagesController().i4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = qi3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = q8aVar.getConnectionsManager().getCurrentTime();
                q8aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                q8aVar.getMessagesController().y.add(tL_dialog);
                q8aVar.getMessagesController().k5(null);
                en7 messagesStorage = q8aVar.getMessagesStorage();
                messagesStorage.a.b(new h67(messagesStorage, encryptedChat, user, tL_dialog, (byte) 9));
                q8aVar.getNotificationCenter().k(3, new Object[0]);
                q8aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new gx9(q8aVar, (byte) 15));
                break;
            case 2:
                final yca ycaVar = (yca) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLMethod_channels_editCreator_layer222 tLMethod_channels_editCreator_layer222 = (TLMethod_channels_editCreator_layer222) this.h;
                if (tL_error != null) {
                    if (ycaVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ycaVar.a2);
                                alertDialog$Builder.a.S = wi6.M0(bf2.V(ycaVar.O1) ? 2131751278 : 2131751271, null);
                                alertDialog$Builder.a.U = bm.W2(wi6.a0(null, null, 2131751248, ycaVar.O1.title, moc.k(user2, true)));
                                alertDialog$Builder.j(wi6.M0(2131751252, null), new n2a(ycaVar, user2, r9));
                                String M0 = wi6.M0(2131752564, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M0, new vd() { // from class: pca
                                    @Override // vd
                                    public final void u(de deVar2, int i7) {
                                        byte b2 = objArr;
                                        yca ycaVar2 = ycaVar;
                                        switch (b2) {
                                            case 0:
                                                ycaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    ycaVar2.dismiss();
                                                    T2.presentFragment(new lkc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                ycaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                ycaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(ycaVar.a).sendRequest(new TLMethod_account_getPassword(), new lc8((Object) ycaVar, (Object) twoStepVerificationActivity, (Object) user2, (byte) 11), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (ycaVar.a2 != null && !znc.h(k5.a(ycaVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new qb6(5, ycaVar.a, null, ycaVar.a2, T2);
                                        break;
                                    }
                                } else {
                                    e T3 = LaunchActivity.T();
                                    if (T3 != null) {
                                        ycaVar.dismiss();
                                        T3.presentFragment(new cac(1));
                                        break;
                                    }
                                }
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.u0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e T4 = LaunchActivity.T();
                                if (T4 != null) {
                                    dk.e0(tL_error, T4, bf2.V(ycaVar.O1), bf2.Y(ycaVar.O1), tLMethod_channels_editCreator_layer222);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.u0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ycaVar.a2);
                            alertDialog$Builder2.a.S = wi6.M0(2131751253, null);
                            LinearLayout linearLayout = new LinearLayout(ycaVar.a2);
                            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(ycaVar.a2);
                            int i7 = p0c.d5;
                            r1c.X(textView, i7, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((wi6.a0 ? 5 : 3) | 48);
                            if (bf2.V(ycaVar.O1)) {
                                nu9.r(null, null, 2131751239, new Object[]{moc.k(user2, true)}, textView);
                            } else {
                                nu9.r(null, null, 2131751257, new Object[]{moc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, n6f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(ycaVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(ycaVar.a2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            r1c.s(imageView, i7, null, mode);
                            TextView textView2 = new TextView(ycaVar.a2);
                            r1c.X(textView2, i7, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((wi6.a0 ? 5 : 3) | 48);
                            textView2.setText(bm.W2(wi6.M0(2131751256, null)));
                            if (wi6.a0) {
                                linearLayout2.addView(textView2, n6f.o(-1, -2));
                                linearLayout2.addView(imageView, n6f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, n6f.o(-2, -2));
                                linearLayout2.addView(textView2, n6f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(ycaVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(ycaVar.a2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(wi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), wi6.a0 ? 0 : bm.M(11.0f), 0);
                            r1c.s(imageView2, i7, null, mode);
                            TextView textView3 = new TextView(ycaVar.a2);
                            r1c.X(textView3, i7, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((wi6.a0 ? 5 : 3) | 48);
                            textView3.setText(bm.W2(wi6.M0(2131751255, null)));
                            if (wi6.a0) {
                                linearLayout3.addView(textView3, n6f.o(-1, -2));
                                linearLayout3.addView(imageView2, n6f.r(-2, -2, 5));
                            } else {
                                linearLayout3.addView(imageView2, n6f.o(-2, -2));
                                linearLayout3.addView(textView3, n6f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b2 = 1;
                                alertDialog$Builder2.j(wi6.M0(2131751247, null), new vd() { // from class: pca
                                    @Override // vd
                                    public final void u(de deVar2, int i72) {
                                        byte b22 = b2;
                                        yca ycaVar2 = ycaVar;
                                        switch (b22) {
                                            case 0:
                                                ycaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ycaVar2.dismiss();
                                                    T22.presentFragment(new lkc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                ycaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                ycaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b3 = 2;
                                alertDialog$Builder2.g(wi6.M0(2131752564, null), new vd() { // from class: pca
                                    @Override // vd
                                    public final void u(de deVar2, int i72) {
                                        byte b22 = b3;
                                        yca ycaVar2 = ycaVar;
                                        switch (b22) {
                                            case 0:
                                                ycaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ycaVar2.dismiss();
                                                    T22.presentFragment(new lkc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                ycaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                ycaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(ycaVar.a2);
                                r1c.X(textView4, i7, null);
                                textView4.setTextSize(1, 16.0f);
                                nu9.q(textView4, (wi6.a0 ? (byte) 5 : (byte) 3) | 48, null, 2131751254);
                                linearLayout.addView(textView4, n6f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b4 = 3;
                                alertDialog$Builder2.g(wi6.M0(2131747424, null), new vd() { // from class: pca
                                    @Override // vd
                                    public final void u(de deVar2, int i72) {
                                        byte b22 = b4;
                                        yca ycaVar2 = ycaVar;
                                        switch (b22) {
                                            case 0:
                                                ycaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ycaVar2.dismiss();
                                                    T22.presentFragment(new lkc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                ycaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                ycaVar2.Y1.setLoading(false);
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
                    be beVar = ycaVar.Q1;
                    if (beVar != null) {
                        beVar.run();
                    }
                    ycaVar.dismiss();
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 3:
                pia piaVar = (pia) this.b;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList7 = (ArrayList) this.c;
                zfb zfbVar = (zfb) this.h;
                kia kiaVar = new kia(piaVar);
                kiaVar.f = str2;
                kiaVar.e = str3;
                kiaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList7.size();
                for (int i8 = 0; i8 < size; i8++) {
                    iia iiaVar = (iia) arrayList7.get(i8);
                    File file = new File(iiaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            kiaVar.h += length;
                            kiaVar.d.add(iiaVar);
                            kiaVar.a.put(iiaVar.a, iiaVar);
                            hashMap.put(iiaVar.a, kiaVar);
                        }
                    }
                    if (i8 == 0) {
                        bm.g3(new gx9(zfbVar, (byte) 29));
                        break;
                    }
                }
                bm.g3(new ht7((Object) piaVar, (Object) kiaVar, (Object) hashMap, (Object) str3, (Object) zfbVar, (byte) 24));
                break;
            case 4:
                pia piaVar2 = (pia) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                fc7 fc7Var2 = (fc7) this.d;
                File file2 = (File) this.e;
                bia biaVar = (bia) this.f;
                String str5 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = fc7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(fc7Var2.k);
                    piaVar2.getMessagesStorage().n1(arrayList8, false, true, false, 0, false, fc7Var2.r1 ? 1 : 0, 0L);
                    piaVar2.getNotificationCenter().k(51, fc7Var2.k);
                    biaVar.g = (TLRPC.PhotoSize) o40.h(1, tL_photo.sizes);
                    biaVar.h = tL_photo;
                    biaVar.l = null;
                    if (biaVar.e == 4) {
                        biaVar.p = true;
                        piaVar2.L(biaVar, biaVar.x.indexOf(fc7Var2));
                        break;
                    } else {
                        piaVar2.L(biaVar, -1);
                        break;
                    }
                } else {
                    if (l21.a) {
                        StringBuilder p = vu8.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        zf4.d(p.toString());
                    }
                    biaVar.c();
                    break;
                }
            case 5:
                pia piaVar3 = (pia) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                bia biaVar2 = (bia) this.e;
                String str6 = (String) this.f;
                fc7 fc7Var3 = (fc7) this.h;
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
                    biaVar2.j = null;
                    biaVar2.i = null;
                    HashMap hashMap2 = biaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = biaVar2.x.indexOf(fc7Var3);
                    ArrayList arrayList9 = biaVar2.A;
                    if (arrayList9 != null && indexOf >= 0 && indexOf < arrayList9.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) biaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = biaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) biaVar2.E.get(str6 + "_t");
                        }
                    }
                    biaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        biaVar2.p = true;
                        piaVar3.L(biaVar2, indexOf);
                        break;
                    } else {
                        piaVar3.s0(biaVar2, false);
                        break;
                    }
                } else {
                    biaVar2.c();
                    break;
                }
            case 6:
                final o6b o6bVar = (o6b) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                o6bVar.getClass();
                if (tLObject3 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList10 = paymentForm.invoice.prices;
                    int size2 = arrayList10.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList10.get(i9);
                        i9++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(o6bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    TextView b5 = sef.b(o6bVar.getContext(), 16.0f, p0c.d5, false, null);
                    b5.setText(wi6.M0(2131749952, null));
                    linearLayout4.addView(b5, n6f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    vvb vvbVar = new vvb(o6bVar.getContext(), o6bVar.H0);
                    tvb b6 = vvbVar.b(charSequence);
                    b6.setFilled(true);
                    j1b j1bVar = (j1b) b6.getChildAt(0);
                    j1bVar.setTextSize(1, 12.0f);
                    j1bVar.setGravity(17);
                    linearLayout4.addView(vvbVar, n6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                    alertDialog$Builder3.a.S = wi6.M0(2131749951, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(fbb.U0(wi6.a0(null, null, 2131749953, Integer.valueOf((int) j))), new vd() { // from class: c4b
                        @Override // vd
                        public final void u(de deVar2, int i10) {
                            o6b o6bVar2 = o6b.this;
                            o6bVar2.getClass();
                            r11 h = deVar2.h(-1, true, true);
                            h.d();
                            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tLMethod_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(o6bVar2.a).sendRequest(tLMethod_payments_sendStarsForm, new kk3(o6bVar2, h, deVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    o6bVar.j().g0(tL_error2, false);
                    break;
                }
                break;
            case 7:
                o6b o6bVar2 = (o6b) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                e35[] e35VarArr = (e35[]) this.d;
                Long l = (Long) this.e;
                dra draVar = (dra) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    pk7.u1(o6bVar2.a).m4(tL_users_userFull.users, false);
                    pk7.u1(o6bVar2.a).f4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        o40.w(wi6.a0(null, null, 2131743219, qi3.s(l.longValue())), new j41(e35VarArr[0].c, o6bVar2.H0), R.raw.error, 36);
                        break;
                    } else {
                        draVar.run();
                        break;
                    }
                } else {
                    b41 Z = o6bVar2.j().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 8:
                a9b a9bVar = (a9b) this.b;
                List list = (List) this.c;
                xg2 xg2Var = (xg2) this.d;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.e;
                pj0 pj0Var = (pj0) this.f;
                Activity activity2 = (Activity) this.h;
                if (list.isEmpty()) {
                    bm.g3(new u7b(xg2Var, null == true ? 1 : 0));
                    break;
                } else {
                    jz8 jz8Var = (jz8) list.get(0);
                    if (jz8Var.a() == null) {
                        bm.g3(new u7b(xg2Var, b));
                        break;
                    } else {
                        TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                        tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(a9bVar.a).sendRequest(tLMethod_payments_canPurchaseStore, new to0(jz8Var, pj0Var, (vpc) xg2Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 6));
                        break;
                    }
                }
            case 9:
                a9b a9bVar2 = (a9b) this.b;
                boolean[] zArr = (boolean[]) this.c;
                fc7 fc7Var4 = (fc7) this.d;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.f;
                cqc cqcVar = (cqc) this.h;
                zArr[0] = true;
                a9bVar2.Y(fc7Var4, inputInvoice, tL_payments_paymentFormStars, new b82(cqcVar, r9));
                break;
            case 10:
                a9b a9bVar3 = (a9b) this.b;
                Runnable runnable = (Runnable) this.c;
                fc7 fc7Var5 = (fc7) this.d;
                TLRPC.InputInvoice inputInvoice2 = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = (TLRPC.TL_payments_paymentFormStars) this.f;
                cqc cqcVar2 = (cqc) this.h;
                if (a9bVar3.e) {
                    a9bVar3.X(fc7Var5, inputInvoice2, tL_payments_paymentFormStars2, runnable, cqcVar2);
                    break;
                } else {
                    a9b.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 11:
                a9b a9bVar4 = (a9b) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                fc7 fc7Var6 = (fc7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                ep1 ep1Var = (ep1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    a9bVar4.X(fc7Var6, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, ep1Var, null);
                } else {
                    a9b.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                ep1Var.run();
                break;
            case 12:
                q8b q8bVar = (q8b) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                r8b r8bVar = (r8b) this.e;
                cqc cqcVar3 = (cqc) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = q8bVar.b;
                int i10 = q8bVar.a;
                HashMap hashMap4 = q8bVar.h;
                ArrayList arrayList11 = q8bVar.e;
                q8bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList11.remove(tL_starGiftCollection);
                    arrayList11.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i11 = tL_starGiftCollection2.collection_id;
                    r8bVar.d = i11;
                    hashMap4.put(Integer.valueOf(i11), r8bVar);
                    q8bVar.j();
                    xw7.f(i10).k(xw7.N3, Long.valueOf(j4), q8bVar);
                    cqcVar3.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (T = LaunchActivity.T()) != null) {
                        j41.b0(T).g0(tL_error5, false);
                    }
                    arrayList11.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    q8bVar.j();
                    xw7.f(i10).k(xw7.N3, Long.valueOf(j4), q8bVar);
                    break;
                }
            case 13:
                ngb ngbVar = (ngb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if (!(tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) || (str = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) == null) {
                    b = 0;
                } else {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    ngbVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), bm.M(4.0f), 0, 0);
                if (b == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 14:
                rhb rhbVar = (rhb) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                ArrayList arrayList14 = (ArrayList) this.e;
                ArrayList arrayList15 = (ArrayList) this.f;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) rhbVar.e);
                sb.append("{");
                sb.append(rhbVar.d);
                sb.append("} preloadCache {");
                sb.append(yhb.k0(arrayList12));
                nu9.s("}", sb);
                ArrayList arrayList16 = rhbVar.g;
                arrayList16.clear();
                arrayList16.addAll(arrayList13);
                rhbVar.t = false;
                int i12 = rhbVar.c;
                pk7.u1(i12).m4(arrayList14, true);
                pk7.u1(i12).f4(arrayList15, true);
                if (rhbVar.v) {
                    rhbVar.v = false;
                    rhbVar.y = null;
                    rhbVar.j();
                    break;
                } else {
                    rhbVar.m.addAll(hashSet);
                    rhbVar.k.clear();
                    for (int i13 = 0; i13 < arrayList12.size(); i13++) {
                        rhbVar.t((fc7) arrayList12.get(i13), true);
                    }
                    rhbVar.d(false);
                    qhb qhbVar = rhbVar.y;
                    if (qhbVar != null) {
                        qhbVar.a(0);
                        rhbVar.y = null;
                    }
                    xw7.f(i12).k(xw7.F5, rhbVar);
                    break;
                }
            case 15:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                break;
            case 16:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (ob5) this.d, (String) this.e, (ob5) this.f, (vpc) this.h);
                break;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (vpc) this.h);
                break;
            default:
                int[] iArr2 = (int[]) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                pk7 pk7Var = (pk7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                dbd dbdVar = (dbd) this.f;
                o62 o62Var = (o62) this.h;
                iArr2[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    pk7Var.m4(tL_contacts_resolvedPeer.users, false);
                    pk7Var.f4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User Z1 = pk7Var.Z1(Long.valueOf(qi3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = Z1;
                    if (Z1 != null) {
                        dbdVar.run();
                        break;
                    }
                }
                o62Var.a(null);
                break;
        }
    }

    public /* synthetic */ f4a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
