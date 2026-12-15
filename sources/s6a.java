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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class s6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ s6a(WalletEngine2 walletEngine2, byte[] bArr, hb5 hb5Var, String str, hb5 hb5Var2, vmc vmcVar) {
        this.a = (byte) 15;
        this.c = walletEngine2;
        this.h = bArr;
        this.d = hb5Var;
        this.e = str;
        this.f = hb5Var2;
        this.b = vmcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        e S;
        String str;
        byte b = 4;
        byte b2 = 17;
        byte b3 = 5;
        byte b4 = 8;
        TLRPC.PhotoSize photoSize = null;
        byte b5 = 1;
        switch (this.a) {
            case 0:
                v6a v6aVar = (v6a) this.c;
                Activity activity = (Activity) this.d;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                byte[] bArr = (byte[]) this.h;
                TLRPC.User user = (TLRPC.User) this.b;
                v6aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        cg4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                v6aVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = si3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = v6aVar.getConnectionsManager().getCurrentTime();
                v6aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                v6aVar.getMessagesController().y.add(tL_dialog);
                v6aVar.getMessagesController().i5(null);
                cm7 messagesStorage = v6aVar.getMessagesStorage();
                messagesStorage.a.b(new a47(messagesStorage, encryptedChat, user, tL_dialog, (byte) 11));
                v6aVar.getNotificationCenter().k(3, new Object[0]);
                v6aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new du9(v6aVar, b2));
                break;
            case 1:
                final dba dbaVar = (dba) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.e;
                TLRPC.User user2 = (TLRPC.User) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
                if (tL_error != null) {
                    if (dbaVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dbaVar.a2);
                                alertDialog$Builder.a.S = ki6.M0(bf2.V(dbaVar.O1) ? 2131751281 : 2131751274, null);
                                alertDialog$Builder.a.U = bm.V2(ki6.a0(null, null, 2131751251, dbaVar.O1.title, wlc.k(user2, true)));
                                alertDialog$Builder.j(ki6.M0(2131751255, null), new a1a(dbaVar, user2, b));
                                String M0 = ki6.M0(2131752564, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M0, new vd() { // from class: uaa
                                    @Override // vd
                                    public final void o(de deVar2, int i3) {
                                        byte b6 = objArr;
                                        dba dbaVar2 = dbaVar;
                                        switch (b6) {
                                            case 0:
                                                dbaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    dbaVar2.dismiss();
                                                    S2.presentFragment(new xhc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                dbaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                dbaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(dbaVar.a).sendRequest(new TL_account.getPassword(), new kw8(dbaVar, twoStepVerificationActivity, user2, b4), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (dbaVar.a2 != null && !ilc.h(k5.a(dbaVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new eb6(5, dbaVar.a, null, dbaVar.a2, S2);
                                        break;
                                    }
                                } else {
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        dbaVar.dismiss();
                                        S3.presentFragment(new n7c(1));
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
                                    dk.e0(tL_error, S4, bf2.V(dbaVar.O1), bf2.Y(dbaVar.O1), tL_channels_editCreator);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.u0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(dbaVar.a2);
                            alertDialog$Builder2.a.S = ki6.M0(2131751256, null);
                            LinearLayout linearLayout = new LinearLayout(dbaVar.a2);
                            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(dbaVar.a2);
                            int i3 = gyb.d5;
                            izb.X(textView, i3, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((ki6.a0 ? 5 : 3) | 48);
                            if (bf2.V(dbaVar.O1)) {
                                ss9.q(null, null, 2131751242, new Object[]{wlc.k(user2, true)}, textView);
                            } else {
                                ss9.q(null, null, 2131751260, new Object[]{wlc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, l3f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(dbaVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(dbaVar.a2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(ki6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), ki6.a0 ? 0 : bm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            izb.s(imageView, i3, null, mode);
                            TextView textView2 = new TextView(dbaVar.a2);
                            izb.X(textView2, i3, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((ki6.a0 ? 5 : 3) | 48);
                            textView2.setText(bm.V2(ki6.M0(2131751259, null)));
                            if (ki6.a0) {
                                linearLayout2.addView(textView2, l3f.o(-1, -2));
                                linearLayout2.addView(imageView, l3f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, l3f.o(-2, -2));
                                linearLayout2.addView(textView2, l3f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(dbaVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(dbaVar.a2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(ki6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), ki6.a0 ? 0 : bm.M(11.0f), 0);
                            izb.s(imageView2, i3, null, mode);
                            TextView textView3 = new TextView(dbaVar.a2);
                            izb.X(textView3, i3, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((ki6.a0 ? 5 : 3) | 48);
                            textView3.setText(bm.V2(ki6.M0(2131751258, null)));
                            if (ki6.a0) {
                                linearLayout3.addView(textView3, l3f.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, l3f.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, l3f.o(-2, -2));
                                linearLayout3.addView(textView3, l3f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b6 = 1;
                                alertDialog$Builder2.j(ki6.M0(2131751250, null), new vd() { // from class: uaa
                                    @Override // vd
                                    public final void o(de deVar2, int i32) {
                                        byte b62 = b6;
                                        dba dbaVar2 = dbaVar;
                                        switch (b62) {
                                            case 0:
                                                dbaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    dbaVar2.dismiss();
                                                    S22.presentFragment(new xhc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                dbaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                dbaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b7 = 2;
                                alertDialog$Builder2.g(ki6.M0(2131752564, null), new vd() { // from class: uaa
                                    @Override // vd
                                    public final void o(de deVar2, int i32) {
                                        byte b62 = b7;
                                        dba dbaVar2 = dbaVar;
                                        switch (b62) {
                                            case 0:
                                                dbaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    dbaVar2.dismiss();
                                                    S22.presentFragment(new xhc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                dbaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                dbaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(dbaVar.a2);
                                izb.X(textView4, i3, null);
                                textView4.setTextSize(1, 16.0f);
                                ss9.p(textView4, (ki6.a0 ? i2 : 3) | 48, null, 2131751257);
                                linearLayout.addView(textView4, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b8 = 3;
                                alertDialog$Builder2.g(ki6.M0(2131747473, null), new vd() { // from class: uaa
                                    @Override // vd
                                    public final void o(de deVar2, int i32) {
                                        byte b62 = b8;
                                        dba dbaVar2 = dbaVar;
                                        switch (b62) {
                                            case 0:
                                                dbaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    dbaVar2.dismiss();
                                                    S22.presentFragment(new xhc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                dbaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                dbaVar2.Y1.setLoading(false);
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
                    be beVar = dbaVar.Q1;
                    if (beVar != null) {
                        beVar.run();
                    }
                    dbaVar.dismiss();
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 2:
                tga tgaVar = (tga) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                eeb eebVar = (eeb) this.b;
                oga ogaVar = new oga(tgaVar);
                ogaVar.f = str2;
                ogaVar.e = str3;
                ogaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    mga mgaVar = (mga) arrayList.get(i4);
                    File file = new File(mgaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            ogaVar.h += length;
                            ogaVar.d.add(mgaVar);
                            ogaVar.a.put(mgaVar.a, mgaVar);
                            hashMap.put(mgaVar.a, ogaVar);
                        }
                    }
                    if (i4 == 0) {
                        bm.f3(new bfa(eebVar, (byte) 1));
                        break;
                    }
                }
                bm.f3(new e98((Object) tgaVar, (Object) ogaVar, (Object) hashMap, (Object) str3, (Object) eebVar, (byte) 22));
                break;
            case 3:
                tga tgaVar2 = (tga) this.c;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.d;
                db7 db7Var = (db7) this.e;
                File file2 = (File) this.f;
                fga fgaVar = (fga) this.h;
                String str5 = (String) this.b;
                if (tL_photo != null) {
                    TLRPC.Message message = db7Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(db7Var.k);
                    tgaVar2.getMessagesStorage().n1(arrayList2, false, true, false, 0, false, db7Var.r1 ? 1 : 0, 0L);
                    tgaVar2.getNotificationCenter().k(51, db7Var.k);
                    fgaVar.g = (TLRPC.PhotoSize) o40.h(1, tL_photo.sizes);
                    fgaVar.h = tL_photo;
                    fgaVar.l = null;
                    if (fgaVar.e == 4) {
                        fgaVar.p = true;
                        tgaVar2.L(fgaVar, fgaVar.x.indexOf(db7Var));
                        break;
                    } else {
                        tgaVar2.L(fgaVar, -1);
                        break;
                    }
                } else {
                    if (o21.a) {
                        StringBuilder p = ft8.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        cg4.d(p.toString());
                    }
                    fgaVar.c();
                    break;
                }
            case 4:
                tga tgaVar3 = (tga) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                fga fgaVar2 = (fga) this.e;
                String str6 = (String) this.h;
                db7 db7Var2 = (db7) this.b;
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
                    fgaVar2.j = null;
                    fgaVar2.i = null;
                    HashMap hashMap2 = fgaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = fgaVar2.x.indexOf(db7Var2);
                    ArrayList arrayList3 = fgaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) fgaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = fgaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) fgaVar2.E.get(str6 + "_t");
                        }
                    }
                    fgaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        fgaVar2.p = true;
                        tgaVar3.L(fgaVar2, indexOf);
                        break;
                    } else {
                        tgaVar3.s0(fgaVar2, false);
                        break;
                    }
                } else {
                    fgaVar2.c();
                    break;
                }
            case 5:
                final v4b v4bVar = (v4b) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.h;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                v4bVar.getClass();
                if (tLObject3 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject3;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList4 = paymentForm.invoice.prices;
                    int size2 = arrayList4.size();
                    int i5 = 0;
                    long j = 0;
                    while (i5 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList4.get(i5);
                        i5++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(v4bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    TextView b9 = obf.b(v4bVar.getContext(), 16.0f, gyb.d5, false, null);
                    b9.setText(ki6.M0(2131749989, null));
                    linearLayout4.addView(b9, l3f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    ptb ptbVar = new ptb(v4bVar.getContext(), v4bVar.H0);
                    ntb b10 = ptbVar.b(charSequence);
                    b10.setFilled(true);
                    nza nzaVar = (nza) b10.getChildAt(0);
                    nzaVar.setTextSize(1, 12.0f);
                    nzaVar.setGravity(17);
                    linearLayout4.addView(ptbVar, l3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, v4bVar.H0, v4bVar.getContext());
                    alertDialog$Builder3.a.S = ki6.M0(2131749988, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(ki6.M0(2131752564, null), null);
                    final long j2 = j;
                    alertDialog$Builder3.j(m9b.U0(ki6.a0(null, null, 2131749990, Integer.valueOf((int) j))), new vd() { // from class: g2b
                        @Override // vd
                        public final void o(de deVar2, int i6) {
                            v4b v4bVar2 = v4b.this;
                            v4bVar2.getClass();
                            u11 h = deVar2.h(-1, true, true);
                            h.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(v4bVar2.a).sendRequest(tL_payments_sendStarsForm, new lk3(v4bVar2, h, deVar2, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    v4bVar.j().g0(tL_error2, false);
                    break;
                }
                break;
            case 6:
                v4b v4bVar2 = (v4b) this.c;
                TLObject tLObject4 = (TLObject) this.f;
                w25[] w25VarArr = (w25[]) this.d;
                Long l = (Long) this.e;
                mza mzaVar = (mza) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    oj7.s1(v4bVar2.a).k4(tL_users_userFull.users, false);
                    oj7.s1(v4bVar2.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        o40.w(ki6.a0(null, null, 2131743300, si3.s(l.longValue())), new m41(w25VarArr[0].c, v4bVar2.H0), R.raw.error, 36);
                        break;
                    } else {
                        mzaVar.run();
                        break;
                    }
                } else {
                    e41 Z = v4bVar2.j().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 7:
                g7b g7bVar = (g7b) this.c;
                List list = (List) this.e;
                xg2 xg2Var = (xg2) this.f;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.h;
                qj0 qj0Var = (qj0) this.b;
                Activity activity2 = (Activity) this.d;
                if (list.isEmpty()) {
                    bm.f3(new a6b(xg2Var, null == true ? 1 : 0));
                    break;
                } else {
                    ux8 ux8Var = (ux8) list.get(0);
                    if (ux8Var.a() == null) {
                        bm.f3(new a6b(xg2Var, b5));
                        break;
                    } else {
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(g7bVar.a).sendRequest(tL_payments_canPurchaseStore, new vo0(ux8Var, qj0Var, (vmc) xg2Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                        break;
                    }
                }
            case 8:
                g7b g7bVar2 = (g7b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                db7 db7Var3 = (db7) this.e;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.h;
                cnc cncVar = (cnc) this.b;
                zArr[0] = true;
                g7bVar2.Y(db7Var3, inputInvoice, tL_payments_paymentFormStars, new g82(cncVar, b3));
                break;
            case 9:
                g7b g7bVar3 = (g7b) this.c;
                Runnable runnable = (Runnable) this.d;
                db7 db7Var4 = (db7) this.e;
                TLRPC.InputInvoice inputInvoice2 = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = (TLRPC.TL_payments_paymentFormStars) this.h;
                cnc cncVar2 = (cnc) this.b;
                if (g7bVar3.e) {
                    g7bVar3.X(db7Var4, inputInvoice2, tL_payments_paymentFormStars2, runnable, cncVar2);
                    break;
                } else {
                    g7b.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 10:
                g7b g7bVar4 = (g7b) this.c;
                TLObject tLObject5 = (TLObject) this.f;
                db7 db7Var5 = (db7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                hp1 hp1Var = (hp1) this.h;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    g7bVar4.X(db7Var5, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, hp1Var, null);
                } else {
                    g7b.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                hp1Var.run();
                break;
            case 11:
                w6b w6bVar = (w6b) this.c;
                TLObject tLObject6 = (TLObject) this.f;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                x6b x6bVar = (x6b) this.e;
                cnc cncVar3 = (cnc) this.h;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                long j3 = w6bVar.b;
                int i6 = w6bVar.a;
                HashMap hashMap4 = w6bVar.h;
                ArrayList arrayList5 = w6bVar.e;
                w6bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i7 = tL_starGiftCollection2.collection_id;
                    x6bVar.d = i7;
                    hashMap4.put(Integer.valueOf(i7), x6bVar);
                    w6bVar.j();
                    uv7.f(i6).k(uv7.K3, Long.valueOf(j3), w6bVar);
                    cncVar3.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                        m41.b0(S).g0(tL_error5, false);
                    }
                    arrayList5.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    w6bVar.j();
                    uv7.f(i6).k(uv7.K3, Long.valueOf(j3), w6bVar);
                    break;
                }
                break;
            case 12:
                seb sebVar = (seb) this.c;
                TLObject tLObject7 = (TLObject) this.f;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.h;
                int[] iArr = (int[]) this.b;
                if (!(tLObject7 instanceof TLRPC.TL_stickers_suggestedShortName) || (str = ((TLRPC.TL_stickers_suggestedShortName) tLObject7).short_name) == null) {
                    b5 = 0;
                } else {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    sebVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), bm.M(4.0f), 0, 0);
                if (b5 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 13:
                xfb xfbVar = (xfb) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                ArrayList arrayList9 = (ArrayList) this.h;
                HashSet hashSet = (HashSet) this.b;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) xfbVar.e);
                sb.append("{");
                sb.append(xfbVar.d);
                sb.append("} preloadCache {");
                sb.append(egb.k0(arrayList6));
                ss9.r("}", sb);
                ArrayList arrayList10 = xfbVar.g;
                arrayList10.clear();
                arrayList10.addAll(arrayList7);
                xfbVar.t = false;
                int i8 = xfbVar.c;
                oj7.s1(i8).k4(arrayList8, true);
                oj7.s1(i8).d4(arrayList9, true);
                if (xfbVar.v) {
                    xfbVar.v = false;
                    xfbVar.y = null;
                    xfbVar.j();
                    break;
                } else {
                    xfbVar.m.addAll(hashSet);
                    xfbVar.k.clear();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        xfbVar.t((db7) arrayList6.get(i9), true);
                    }
                    xfbVar.d(false);
                    wfb wfbVar = xfbVar.y;
                    if (wfbVar != null) {
                        wfbVar.a(0);
                        xfbVar.y = null;
                    }
                    uv7.f(i8).k(uv7.C5, xfbVar);
                    break;
                }
            case 14:
                ((VideoSource) this.c).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.d, (Integer) this.e, (VideoSource.AspectRatio) this.f, (Integer) this.h, (Integer) this.b);
                break;
            case 15:
                ((WalletEngine2) this.c).lambda$prepareTonConnectTransferPair$8((byte[]) this.h, (hb5) this.d, (String) this.e, (hb5) this.f, (vmc) this.b);
                break;
            case 16:
                ((WalletEngine2) this.c).lambda$prepareSendNFT$29((String) this.d, (String) this.e, (String) this.f, (byte[]) this.h, (vmc) this.b);
                break;
            default:
                int[] iArr2 = (int[]) this.c;
                TLObject tLObject8 = (TLObject) this.f;
                oj7 oj7Var = (oj7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                w7d w7dVar = (w7d) this.h;
                u62 u62Var = (u62) this.b;
                iArr2[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    oj7Var.k4(tL_contacts_resolvedPeer.users, false);
                    oj7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = oj7Var.X1(Long.valueOf(si3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        w7dVar.run();
                        break;
                    }
                }
                u62Var.a(null);
                break;
        }
    }

    public /* synthetic */ s6a(g7b g7bVar, List list, xg2 xg2Var, TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, qj0 qj0Var, Activity activity) {
        this.a = (byte) 7;
        this.c = g7bVar;
        this.e = list;
        this.f = xg2Var;
        this.h = tL_inputStorePaymentStarsGiveaway;
        this.b = qj0Var;
        this.d = activity;
    }

    public /* synthetic */ s6a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = obj6;
    }

    public /* synthetic */ s6a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.f = tLObject;
        this.d = obj2;
        this.e = obj3;
        this.h = obj4;
        this.b = obj5;
    }

    public /* synthetic */ s6a(dba dbaVar, TLRPC.TL_error tL_error, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TLRPC.User user, TwoStepVerificationActivity twoStepVerificationActivity, TLRPC.TL_channels_editCreator tL_channels_editCreator) {
        this.a = (byte) 1;
        this.c = dbaVar;
        this.d = tL_error;
        this.e = tL_inputCheckPasswordSRP;
        this.b = user;
        this.f = twoStepVerificationActivity;
        this.h = tL_channels_editCreator;
    }
}
