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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class p6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ p6a(WalletEngine2 walletEngine2, byte[] bArr, db5 db5Var, String str, db5 db5Var2, qmc qmcVar) {
        this.a = (byte) 15;
        this.c = walletEngine2;
        this.h = bArr;
        this.d = db5Var;
        this.e = str;
        this.f = db5Var2;
        this.b = qmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        e S;
        String str;
        byte b = 4;
        long j = 0;
        byte b2 = 5;
        byte b3 = 8;
        TLRPC.PhotoSize photoSize = null;
        byte b4 = 1;
        final byte b5 = 0;
        switch (this.a) {
            case 0:
                s6a s6aVar = (s6a) this.c;
                Activity activity = (Activity) this.d;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                byte[] bArr = (byte[]) this.h;
                TLRPC.User user = (TLRPC.User) this.b;
                s6aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        bg4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                s6aVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = si3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = s6aVar.getConnectionsManager().getCurrentTime();
                s6aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                s6aVar.getMessagesController().y.add(tL_dialog);
                s6aVar.getMessagesController().i5(null);
                zl7 messagesStorage = s6aVar.getMessagesStorage();
                messagesStorage.a.b(new x37(messagesStorage, encryptedChat, user, tL_dialog, (byte) 11));
                s6aVar.getNotificationCenter().k(3, new Object[0]);
                s6aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new iv9(s6aVar, (byte) 16));
                break;
            case 1:
                final aba abaVar = (aba) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.e;
                TLRPC.User user2 = (TLRPC.User) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
                if (tL_error != null) {
                    if (abaVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(abaVar.a2);
                                alertDialog$Builder.a.S = hi6.M0(bf2.V(abaVar.O1) ? 2131751281 : 2131751274, null);
                                alertDialog$Builder.a.U = bm.V2(hi6.a0(null, null, 2131751251, abaVar.O1.title, rlc.k(user2, true)));
                                alertDialog$Builder.j(hi6.M0(2131751255, null), new x0a(abaVar, user2, b));
                                alertDialog$Builder.g(hi6.M0(2131752564, null), new vd() { // from class: raa
                                    @Override // vd
                                    public final void o(de deVar2, int i3) {
                                        byte b6 = b5;
                                        aba abaVar2 = abaVar;
                                        switch (b6) {
                                            case 0:
                                                abaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    abaVar2.dismiss();
                                                    S2.presentFragment(new thc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                abaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                abaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(abaVar.a).sendRequest(new TL_account.getPassword(), new hw8(abaVar, twoStepVerificationActivity, user2, b3), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (abaVar.a2 != null && !dlc.h(k5.a(abaVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new bb6(5, abaVar.a, null, abaVar.a2, S2);
                                        break;
                                    }
                                } else {
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        abaVar.dismiss();
                                        S3.presentFragment(new j7c(1));
                                        break;
                                    }
                                }
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.u0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    dk.e0(tL_error, S4, bf2.V(abaVar.O1), bf2.Y(abaVar.O1), tL_channels_editCreator);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.u0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(abaVar.a2);
                            alertDialog$Builder2.a.S = hi6.M0(2131751256, null);
                            LinearLayout linearLayout = new LinearLayout(abaVar.a2);
                            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(abaVar.a2);
                            int i3 = cyb.d5;
                            ezb.X(textView, i3, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((hi6.a0 ? 5 : 3) | 48);
                            if (bf2.V(abaVar.O1)) {
                                ps9.q(null, null, 2131751242, new Object[]{rlc.k(user2, true)}, textView);
                            } else {
                                ps9.q(null, null, 2131751260, new Object[]{rlc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, h3f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(abaVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(abaVar.a2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(hi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), hi6.a0 ? 0 : bm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            ezb.s(imageView, i3, null, mode);
                            TextView textView2 = new TextView(abaVar.a2);
                            ezb.X(textView2, i3, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((hi6.a0 ? 5 : 3) | 48);
                            textView2.setText(bm.V2(hi6.M0(2131751259, null)));
                            if (hi6.a0) {
                                linearLayout2.addView(textView2, h3f.o(-1, -2));
                                linearLayout2.addView(imageView, h3f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, h3f.o(-2, -2));
                                linearLayout2.addView(textView2, h3f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(abaVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(abaVar.a2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(hi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), hi6.a0 ? 0 : bm.M(11.0f), 0);
                            ezb.s(imageView2, i3, null, mode);
                            TextView textView3 = new TextView(abaVar.a2);
                            ezb.X(textView3, i3, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((hi6.a0 ? 5 : 3) | 48);
                            textView3.setText(bm.V2(hi6.M0(2131751258, null)));
                            if (hi6.a0) {
                                linearLayout3.addView(textView3, h3f.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, h3f.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, h3f.o(-2, -2));
                                linearLayout3.addView(textView3, h3f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b6 = 1;
                                alertDialog$Builder2.j(hi6.M0(2131751250, null), new vd() { // from class: raa
                                    @Override // vd
                                    public final void o(de deVar2, int i32) {
                                        byte b62 = b6;
                                        aba abaVar2 = abaVar;
                                        switch (b62) {
                                            case 0:
                                                abaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    abaVar2.dismiss();
                                                    S22.presentFragment(new thc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                abaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                abaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b7 = 2;
                                alertDialog$Builder2.g(hi6.M0(2131752564, null), new vd() { // from class: raa
                                    @Override // vd
                                    public final void o(de deVar2, int i32) {
                                        byte b62 = b7;
                                        aba abaVar2 = abaVar;
                                        switch (b62) {
                                            case 0:
                                                abaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    abaVar2.dismiss();
                                                    S22.presentFragment(new thc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                abaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                abaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(abaVar.a2);
                                ezb.X(textView4, i3, null);
                                textView4.setTextSize(1, 16.0f);
                                ps9.p(textView4, (hi6.a0 ? i2 : 3) | 48, null, 2131751257);
                                linearLayout.addView(textView4, h3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b8 = 3;
                                alertDialog$Builder2.g(hi6.M0(2131747473, null), new vd() { // from class: raa
                                    @Override // vd
                                    public final void o(de deVar2, int i32) {
                                        byte b62 = b8;
                                        aba abaVar2 = abaVar;
                                        switch (b62) {
                                            case 0:
                                                abaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    abaVar2.dismiss();
                                                    S22.presentFragment(new thc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                abaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                abaVar2.Y1.setLoading(false);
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
                    be beVar = abaVar.Q1;
                    if (beVar != null) {
                        beVar.run();
                    }
                    abaVar.dismiss();
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 2:
                qga qgaVar = (qga) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                beb bebVar = (beb) this.b;
                lga lgaVar = new lga(qgaVar);
                lgaVar.f = str2;
                lgaVar.e = str3;
                lgaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    jga jgaVar = (jga) arrayList.get(i4);
                    File file = new File(jgaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            lgaVar.h += length;
                            lgaVar.d.add(jgaVar);
                            lgaVar.a.put(jgaVar.a, jgaVar);
                            hashMap.put(jgaVar.a, lgaVar);
                            i4++;
                            j = 0;
                        }
                    }
                    if (i4 == 0) {
                        bm.f3(new zea(bebVar, b5));
                        break;
                    } else {
                        i4++;
                        j = 0;
                    }
                }
                bm.f3(new b98((Object) qgaVar, (Object) lgaVar, (Object) hashMap, (Object) str3, (Object) bebVar, (byte) 22));
                break;
            case 3:
                qga qgaVar2 = (qga) this.c;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.d;
                ab7 ab7Var = (ab7) this.e;
                File file2 = (File) this.f;
                cga cgaVar = (cga) this.h;
                String str5 = (String) this.b;
                if (tL_photo != null) {
                    TLRPC.Message message = ab7Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ab7Var.k);
                    qgaVar2.getMessagesStorage().n1(arrayList2, false, true, false, 0, false, ab7Var.r1 ? 1 : 0, 0L);
                    qgaVar2.getNotificationCenter().k(51, ab7Var.k);
                    cgaVar.g = (TLRPC.PhotoSize) o40.h(1, tL_photo.sizes);
                    cgaVar.h = tL_photo;
                    cgaVar.l = null;
                    if (cgaVar.e == 4) {
                        cgaVar.p = true;
                        qgaVar2.L(cgaVar, cgaVar.x.indexOf(ab7Var));
                        break;
                    } else {
                        qgaVar2.L(cgaVar, -1);
                        break;
                    }
                } else {
                    if (o21.a) {
                        StringBuilder p = ct8.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        bg4.d(p.toString());
                    }
                    cgaVar.c();
                    break;
                }
            case 4:
                qga qgaVar3 = (qga) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                cga cgaVar2 = (cga) this.e;
                String str6 = (String) this.h;
                ab7 ab7Var2 = (ab7) this.b;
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
                    cgaVar2.j = null;
                    cgaVar2.i = null;
                    HashMap hashMap2 = cgaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = cgaVar2.x.indexOf(ab7Var2);
                    ArrayList arrayList3 = cgaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) cgaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = cgaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) cgaVar2.E.get(str6 + "_t");
                        }
                    }
                    cgaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        cgaVar2.p = true;
                        qgaVar3.L(cgaVar2, indexOf);
                        break;
                    } else {
                        qgaVar3.s0(cgaVar2, false);
                        break;
                    }
                } else {
                    cgaVar2.c();
                    break;
                }
            case 5:
                final s4b s4bVar = (s4b) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.h;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                s4bVar.getClass();
                if (tLObject3 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList4 = paymentForm.invoice.prices;
                    int size2 = arrayList4.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList4.get(i5);
                        i5++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(s4bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    TextView b9 = kbf.b(s4bVar.getContext(), 16.0f, cyb.d5, false, null);
                    b9.setText(hi6.M0(2131749989, null));
                    linearLayout4.addView(b9, h3f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    jtb jtbVar = new jtb(s4bVar.getContext(), s4bVar.H0);
                    htb b10 = jtbVar.b(charSequence);
                    b10.setFilled(true);
                    kza kzaVar = (kza) b10.getChildAt(0);
                    kzaVar.setTextSize(1, 12.0f);
                    kzaVar.setGravity(17);
                    linearLayout4.addView(jtbVar, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, s4bVar.H0, s4bVar.getContext());
                    alertDialog$Builder3.a.S = hi6.M0(2131749988, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(hi6.M0(2131752564, null), null);
                    final long j2 = j;
                    alertDialog$Builder3.j(j9b.U0(hi6.a0(null, null, 2131749990, Integer.valueOf((int) j))), new vd() { // from class: d2b
                        @Override // vd
                        public final void o(de deVar2, int i6) {
                            s4b s4bVar2 = s4b.this;
                            s4bVar2.getClass();
                            u11 h = deVar2.h(-1, true, true);
                            h.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(s4bVar2.a).sendRequest(tL_payments_sendStarsForm, new lk3(s4bVar2, h, deVar2, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    s4bVar.j().g0(tL_error2, false);
                    break;
                }
                break;
            case 6:
                s4b s4bVar2 = (s4b) this.c;
                TLObject tLObject4 = (TLObject) this.f;
                t25[] t25VarArr = (t25[]) this.d;
                Long l = (Long) this.e;
                jza jzaVar = (jza) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    lj7.s1(s4bVar2.a).k4(tL_users_userFull.users, false);
                    lj7.s1(s4bVar2.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        o40.w(hi6.a0(null, null, 2131743300, si3.s(l.longValue())), new m41(t25VarArr[0].c, s4bVar2.H0), R.raw.error, 36);
                        break;
                    } else {
                        jzaVar.run();
                        break;
                    }
                } else {
                    e41 Z = s4bVar2.j().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 7:
                d7b d7bVar = (d7b) this.c;
                List list = (List) this.e;
                xg2 xg2Var = (xg2) this.f;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.h;
                qj0 qj0Var = (qj0) this.b;
                Activity activity2 = (Activity) this.d;
                if (list.isEmpty()) {
                    bm.f3(new x5b(xg2Var, b5));
                    break;
                } else {
                    rx8 rx8Var = (rx8) list.get(0);
                    if (rx8Var.a() == null) {
                        bm.f3(new x5b(xg2Var, b4));
                        break;
                    } else {
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(d7bVar.a).sendRequest(tL_payments_canPurchaseStore, new vo0(rx8Var, qj0Var, (qmc) xg2Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                        break;
                    }
                }
            case 8:
                d7b d7bVar2 = (d7b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                ab7 ab7Var3 = (ab7) this.e;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.h;
                xmc xmcVar = (xmc) this.b;
                zArr[0] = true;
                d7bVar2.Y(ab7Var3, inputInvoice, tL_payments_paymentFormStars, new g82(xmcVar, b2));
                break;
            case 9:
                d7b d7bVar3 = (d7b) this.c;
                Runnable runnable = (Runnable) this.d;
                ab7 ab7Var4 = (ab7) this.e;
                TLRPC.InputInvoice inputInvoice2 = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = (TLRPC.TL_payments_paymentFormStars) this.h;
                xmc xmcVar2 = (xmc) this.b;
                if (d7bVar3.e) {
                    d7bVar3.X(ab7Var4, inputInvoice2, tL_payments_paymentFormStars2, runnable, xmcVar2);
                    break;
                } else {
                    d7b.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 10:
                d7b d7bVar4 = (d7b) this.c;
                TLObject tLObject5 = (TLObject) this.f;
                ab7 ab7Var5 = (ab7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                hp1 hp1Var = (hp1) this.h;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    d7bVar4.X(ab7Var5, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, hp1Var, null);
                } else {
                    d7b.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                hp1Var.run();
                break;
            case 11:
                t6b t6bVar = (t6b) this.c;
                TLObject tLObject6 = (TLObject) this.f;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                u6b u6bVar = (u6b) this.e;
                xmc xmcVar3 = (xmc) this.h;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                long j3 = t6bVar.b;
                int i6 = t6bVar.a;
                HashMap hashMap4 = t6bVar.h;
                ArrayList arrayList5 = t6bVar.e;
                t6bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i7 = tL_starGiftCollection2.collection_id;
                    u6bVar.d = i7;
                    hashMap4.put(Integer.valueOf(i7), u6bVar);
                    t6bVar.j();
                    rv7.f(i6).k(rv7.K3, Long.valueOf(j3), t6bVar);
                    xmcVar3.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                        m41.b0(S).g0(tL_error5, false);
                    }
                    arrayList5.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    t6bVar.j();
                    rv7.f(i6).k(rv7.K3, Long.valueOf(j3), t6bVar);
                    break;
                }
                break;
            case 12:
                peb pebVar = (peb) this.c;
                TLObject tLObject7 = (TLObject) this.f;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.h;
                int[] iArr = (int[]) this.b;
                if (!(tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) || (str = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) == null) {
                    b4 = 0;
                } else {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    pebVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), bm.M(4.0f), 0, 0);
                if (b4 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 13:
                ufb ufbVar = (ufb) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                ArrayList arrayList9 = (ArrayList) this.h;
                HashSet hashSet = (HashSet) this.b;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) ufbVar.e);
                sb.append("{");
                sb.append(ufbVar.d);
                sb.append("} preloadCache {");
                sb.append(bgb.k0(arrayList6));
                ps9.r("}", sb);
                ArrayList arrayList10 = ufbVar.g;
                arrayList10.clear();
                arrayList10.addAll(arrayList7);
                ufbVar.t = false;
                int i8 = ufbVar.c;
                lj7.s1(i8).k4(arrayList8, true);
                lj7.s1(i8).d4(arrayList9, true);
                if (ufbVar.v) {
                    ufbVar.v = false;
                    ufbVar.y = null;
                    ufbVar.j();
                    break;
                } else {
                    ufbVar.m.addAll(hashSet);
                    ufbVar.k.clear();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        ufbVar.t((ab7) arrayList6.get(i9), true);
                    }
                    ufbVar.d(false);
                    tfb tfbVar = ufbVar.y;
                    if (tfbVar != null) {
                        tfbVar.a(0);
                        ufbVar.y = null;
                    }
                    rv7.f(i8).k(rv7.C5, ufbVar);
                    break;
                }
            case 14:
                ((VideoSource) this.c).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.d, (Integer) this.e, (VideoSource.AspectRatio) this.f, (Integer) this.h, (Integer) this.b);
                break;
            case 15:
                ((WalletEngine2) this.c).lambda$prepareTonConnectTransferPair$8((byte[]) this.h, (db5) this.d, (String) this.e, (db5) this.f, (qmc) this.b);
                break;
            case 16:
                ((WalletEngine2) this.c).lambda$prepareSendNFT$29((String) this.d, (String) this.e, (String) this.f, (byte[]) this.h, (qmc) this.b);
                break;
            default:
                int[] iArr2 = (int[]) this.c;
                TLObject tLObject8 = (TLObject) this.f;
                lj7 lj7Var = (lj7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                s7d s7dVar = (s7d) this.h;
                u62 u62Var = (u62) this.b;
                iArr2[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    lj7Var.k4(tL_contacts_resolvedPeer.users, false);
                    lj7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = lj7Var.X1(Long.valueOf(si3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        s7dVar.run();
                        break;
                    }
                }
                u62Var.a(null);
                break;
        }
    }

    public /* synthetic */ p6a(d7b d7bVar, List list, xg2 xg2Var, TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, qj0 qj0Var, Activity activity) {
        this.a = (byte) 7;
        this.c = d7bVar;
        this.e = list;
        this.f = xg2Var;
        this.h = tL_inputStorePaymentStarsGiveaway;
        this.b = qj0Var;
        this.d = activity;
    }

    public /* synthetic */ p6a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = obj6;
    }

    public /* synthetic */ p6a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.f = tLObject;
        this.d = obj2;
        this.e = obj3;
        this.h = obj4;
        this.b = obj5;
    }

    public /* synthetic */ p6a(aba abaVar, TLRPC.TL_error tL_error, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TLRPC.User user, TwoStepVerificationActivity twoStepVerificationActivity, TLRPC.TL_channels_editCreator tL_channels_editCreator) {
        this.a = (byte) 1;
        this.c = abaVar;
        this.d = tL_error;
        this.e = tL_inputCheckPasswordSRP;
        this.b = user;
        this.f = twoStepVerificationActivity;
        this.h = tL_channels_editCreator;
    }
}
