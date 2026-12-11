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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class i5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ i5a(WalletEngine2 walletEngine2, byte[] bArr, ka5 ka5Var, String str, ka5 ka5Var2, qkc qkcVar) {
        this.a = (byte) 15;
        this.c = walletEngine2;
        this.h = bArr;
        this.d = ka5Var;
        this.e = str;
        this.f = ka5Var2;
        this.b = qkcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        e S;
        String str;
        long j = 0;
        byte b = 5;
        byte b2 = 8;
        byte b3 = 3;
        TLRPC.PhotoSize photoSize = null;
        byte b4 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                l5a l5aVar = (l5a) this.c;
                Activity activity = (Activity) this.d;
                ce ceVar = (ce) this.e;
                TLObject tLObject = (TLObject) this.f;
                byte[] bArr = (byte[]) this.h;
                TLRPC.User user = (TLRPC.User) this.b;
                l5aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        ceVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        lf4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                l5aVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = fi3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = l5aVar.getConnectionsManager().getCurrentTime();
                l5aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                l5aVar.getMessagesController().y.add(tL_dialog);
                l5aVar.getMessagesController().i5(null);
                zk7 messagesStorage = l5aVar.getMessagesStorage();
                messagesStorage.a.b(new u37(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
                l5aVar.getNotificationCenter().k(3, new Object[0]);
                l5aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new mw9(l5aVar, (byte) 13));
                break;
            case 1:
                final s9a s9aVar = (s9a) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.e;
                TLRPC.User user2 = (TLRPC.User) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
                if (tL_error != null) {
                    if (s9aVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(s9aVar.a2);
                                alertDialog$Builder.a.S = jh6.M0(ve2.V(s9aVar.O1) ? 2131751281 : 2131751274, null);
                                alertDialog$Builder.a.U = am.V2(jh6.a0(null, null, 2131751251, s9aVar.O1.title, rjc.k(user2, true)));
                                alertDialog$Builder.j(jh6.M0(2131751255, null), new n4a(s9aVar, user2, b3));
                                String M0 = jh6.M0(2131752564, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M0, new ud() { // from class: j9a
                                    @Override // ud
                                    public final void p(ce ceVar2, int i4) {
                                        byte b5 = objArr;
                                        s9a s9aVar2 = s9aVar;
                                        switch (b5) {
                                            case 0:
                                                s9aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    s9aVar2.dismiss();
                                                    S2.presentFragment(new tfc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                s9aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                s9aVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(s9aVar.a).sendRequest(new TL_account.getPassword(), new fv8(s9aVar, twoStepVerificationActivity, user2, b2), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (s9aVar.a2 != null && !djc.h(k5.a(s9aVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new da6(5, s9aVar.a, null, s9aVar.a2, S2);
                                        break;
                                    }
                                } else {
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        s9aVar.dismiss();
                                        S3.presentFragment(new j5c(1));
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
                                    ck.e0(tL_error, S4, ve2.V(s9aVar.O1), ve2.Y(s9aVar.O1), tL_channels_editCreator);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.u0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(s9aVar.a2);
                            alertDialog$Builder2.a.S = jh6.M0(2131751256, null);
                            LinearLayout linearLayout = new LinearLayout(s9aVar.a2);
                            linearLayout.setPadding(am.M(24.0f), am.M(2.0f), am.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(s9aVar.a2);
                            int i4 = jwb.j5;
                            hxb.X(textView, i4, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((jh6.a0 ? 5 : 3) | 48);
                            if (ve2.V(s9aVar.O1)) {
                                gp9.r(null, null, 2131751242, new Object[]{rjc.k(user2, true)}, textView);
                            } else {
                                gp9.r(null, null, 2131751260, new Object[]{rjc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, b1f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(s9aVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(s9aVar.a2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(jh6.a0 ? am.M(11.0f) : 0, am.M(9.0f), jh6.a0 ? 0 : am.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            hxb.s(imageView, i4, null, mode);
                            TextView textView2 = new TextView(s9aVar.a2);
                            hxb.X(textView2, i4, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((jh6.a0 ? 5 : 3) | 48);
                            textView2.setText(am.V2(jh6.M0(2131751259, null)));
                            if (jh6.a0) {
                                linearLayout2.addView(textView2, b1f.o(-1, -2));
                                linearLayout2.addView(imageView, b1f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, b1f.o(-2, -2));
                                linearLayout2.addView(textView2, b1f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(s9aVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(s9aVar.a2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(jh6.a0 ? am.M(11.0f) : 0, am.M(9.0f), jh6.a0 ? 0 : am.M(11.0f), 0);
                            hxb.s(imageView2, i4, null, mode);
                            TextView textView3 = new TextView(s9aVar.a2);
                            hxb.X(textView3, i4, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((jh6.a0 ? 5 : 3) | 48);
                            textView3.setText(am.V2(jh6.M0(2131751258, null)));
                            if (jh6.a0) {
                                linearLayout3.addView(textView3, b1f.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, b1f.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, b1f.o(-2, -2));
                                linearLayout3.addView(textView3, b1f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b5 = 1;
                                alertDialog$Builder2.j(jh6.M0(2131751250, null), new ud() { // from class: j9a
                                    @Override // ud
                                    public final void p(ce ceVar2, int i42) {
                                        byte b52 = b5;
                                        s9a s9aVar2 = s9aVar;
                                        switch (b52) {
                                            case 0:
                                                s9aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    s9aVar2.dismiss();
                                                    S22.presentFragment(new tfc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                s9aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                s9aVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b6 = 2;
                                alertDialog$Builder2.g(jh6.M0(2131752564, null), new ud() { // from class: j9a
                                    @Override // ud
                                    public final void p(ce ceVar2, int i42) {
                                        byte b52 = b6;
                                        s9a s9aVar2 = s9aVar;
                                        switch (b52) {
                                            case 0:
                                                s9aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    s9aVar2.dismiss();
                                                    S22.presentFragment(new tfc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                s9aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                s9aVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(s9aVar.a2);
                                hxb.X(textView4, i4, null);
                                textView4.setTextSize(1, 16.0f);
                                gp9.q(textView4, (jh6.a0 ? i2 : 3) | 48, null, 2131751257);
                                linearLayout.addView(textView4, b1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b7 = 3;
                                alertDialog$Builder2.g(jh6.M0(2131747489, null), new ud() { // from class: j9a
                                    @Override // ud
                                    public final void p(ce ceVar2, int i42) {
                                        byte b52 = b7;
                                        s9a s9aVar2 = s9aVar;
                                        switch (b52) {
                                            case 0:
                                                s9aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    s9aVar2.dismiss();
                                                    S22.presentFragment(new tfc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                s9aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                s9aVar2.Y1.setLoading(false);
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
                    ae aeVar = s9aVar.Q1;
                    if (aeVar != null) {
                        aeVar.run();
                    }
                    s9aVar.dismiss();
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 2:
                ifa ifaVar = (ifa) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                lcb lcbVar = (lcb) this.b;
                dfa dfaVar = new dfa(ifaVar);
                dfaVar.f = str2;
                dfaVar.e = str3;
                dfaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                while (i3 < size) {
                    bfa bfaVar = (bfa) arrayList.get(i3);
                    File file = new File(bfaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            dfaVar.h += length;
                            dfaVar.d.add(bfaVar);
                            dfaVar.a.put(bfaVar.a, bfaVar);
                            hashMap.put(bfaVar.a, dfaVar);
                            i3++;
                            j = 0;
                        }
                    }
                    if (i3 == 0) {
                        am.f3(new mw9(lcbVar, (byte) 27));
                        break;
                    } else {
                        i3++;
                        j = 0;
                    }
                }
                am.f3(new w78((Object) ifaVar, (Object) dfaVar, (Object) hashMap, (Object) str3, (Object) lcbVar, (byte) 22));
                break;
            case 3:
                ifa ifaVar2 = (ifa) this.c;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.d;
                ca7 ca7Var = (ca7) this.e;
                File file2 = (File) this.f;
                uea ueaVar = (uea) this.h;
                String str5 = (String) this.b;
                if (tL_photo != null) {
                    TLRPC.Message message = ca7Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(ca7Var.k);
                    ifaVar2.getMessagesStorage().l1(arrayList2, false, true, false, 0, false, ca7Var.r1 ? 1 : 0, 0L);
                    ifaVar2.getNotificationCenter().k(51, ca7Var.k);
                    ueaVar.g = (TLRPC.PhotoSize) j10.g(1, tL_photo.sizes);
                    ueaVar.h = tL_photo;
                    ueaVar.l = null;
                    if (ueaVar.e == 4) {
                        ueaVar.p = true;
                        ifaVar2.L(ueaVar, ueaVar.x.indexOf(ca7Var));
                        break;
                    } else {
                        ifaVar2.L(ueaVar, -1);
                        break;
                    }
                } else {
                    if (o21.a) {
                        StringBuilder p = zr8.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        lf4.d(p.toString());
                    }
                    ueaVar.c();
                    break;
                }
            case 4:
                ifa ifaVar3 = (ifa) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                uea ueaVar2 = (uea) this.e;
                String str6 = (String) this.h;
                ca7 ca7Var2 = (ca7) this.b;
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
                    ueaVar2.j = null;
                    ueaVar2.i = null;
                    HashMap hashMap2 = ueaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = ueaVar2.x.indexOf(ca7Var2);
                    ArrayList arrayList3 = ueaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) ueaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = ueaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) ueaVar2.E.get(str6 + "_t");
                        }
                    }
                    ueaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        ueaVar2.p = true;
                        ifaVar3.L(ueaVar2, indexOf);
                        break;
                    } else {
                        ifaVar3.s0(ueaVar2, false);
                        break;
                    }
                } else {
                    ueaVar2.c();
                    break;
                }
            case 5:
                final d3b d3bVar = (d3b) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.h;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                d3bVar.getClass();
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
                    LinearLayout linearLayout4 = new LinearLayout(d3bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(am.M(23.0f), 0, am.M(23.0f), 0);
                    TextView b8 = e9f.b(d3bVar.getContext(), 16.0f, jwb.j5, false, null);
                    b8.setText(jh6.M0(2131749993, null));
                    linearLayout4.addView(b8, b1f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    qrb qrbVar = new qrb(d3bVar.getContext(), d3bVar.H0);
                    orb b9 = qrbVar.b(charSequence);
                    b9.setFilled(true);
                    xxa xxaVar = (xxa) b9.getChildAt(0);
                    xxaVar.setTextSize(1, 12.0f);
                    xxaVar.setGravity(17);
                    linearLayout4.addView(qrbVar, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, d3bVar.H0, d3bVar.getContext());
                    alertDialog$Builder3.a.S = jh6.M0(2131749992, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(jh6.M0(2131752564, null), null);
                    final long j2 = j;
                    alertDialog$Builder3.j(t7b.U0(jh6.a0(null, null, 2131749994, Integer.valueOf((int) j))), new ud() { // from class: o0b
                        @Override // ud
                        public final void p(ce ceVar2, int i6) {
                            d3b d3bVar2 = d3b.this;
                            d3bVar2.getClass();
                            u11 h = ceVar2.h(-1, true, true);
                            h.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(d3bVar2.a).sendRequest(tL_payments_sendStarsForm, new xj3(d3bVar2, h, ceVar2, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    d3bVar.j().g0(tL_error2, false);
                    break;
                }
                break;
            case 6:
                d3b d3bVar2 = (d3b) this.c;
                TLObject tLObject4 = (TLObject) this.f;
                d25[] d25VarArr = (d25[]) this.d;
                Long l = (Long) this.e;
                ep9 ep9Var = (ep9) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    li7.s1(d3bVar2.a).k4(tL_users_userFull.users, false);
                    li7.s1(d3bVar2.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        j10.v(jh6.a0(null, null, 2131743316, fi3.s(l.longValue())), new m41(d25VarArr[0].c, d3bVar2.H0), R.raw.error, 36);
                        break;
                    } else {
                        ep9Var.run();
                        break;
                    }
                } else {
                    e41 Z = d3bVar2.j().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 7:
                o5b o5bVar = (o5b) this.c;
                List list = (List) this.e;
                og2 og2Var = (og2) this.f;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.h;
                qj0 qj0Var = (qj0) this.b;
                Activity activity2 = (Activity) this.d;
                if (list.isEmpty()) {
                    am.f3(new i4b(og2Var, null == true ? 1 : 0));
                    break;
                } else {
                    ow8 ow8Var = (ow8) list.get(0);
                    if (ow8Var.a() == null) {
                        am.f3(new i4b(og2Var, b4));
                        break;
                    } else {
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(o5bVar.a).sendRequest(tL_payments_canPurchaseStore, new vo0(ow8Var, qj0Var, (qkc) og2Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                        break;
                    }
                }
            case 8:
                o5b o5bVar2 = (o5b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                ca7 ca7Var3 = (ca7) this.e;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.h;
                xkc xkcVar = (xkc) this.b;
                zArr[0] = true;
                o5bVar2.Y(ca7Var3, inputInvoice, tL_payments_paymentFormStars, new g82(xkcVar, b));
                break;
            case 9:
                o5b o5bVar3 = (o5b) this.c;
                Runnable runnable = (Runnable) this.d;
                ca7 ca7Var4 = (ca7) this.e;
                TLRPC.InputInvoice inputInvoice2 = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = (TLRPC.TL_payments_paymentFormStars) this.h;
                xkc xkcVar2 = (xkc) this.b;
                if (o5bVar3.e) {
                    o5bVar3.X(ca7Var4, inputInvoice2, tL_payments_paymentFormStars2, runnable, xkcVar2);
                    break;
                } else {
                    o5b.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 10:
                o5b o5bVar4 = (o5b) this.c;
                TLObject tLObject5 = (TLObject) this.f;
                ca7 ca7Var5 = (ca7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                jp1 jp1Var = (jp1) this.h;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    o5bVar4.X(ca7Var5, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, jp1Var, null);
                } else {
                    o5b.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                jp1Var.run();
                break;
            case 11:
                e5b e5bVar = (e5b) this.c;
                TLObject tLObject6 = (TLObject) this.f;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                f5b f5bVar = (f5b) this.e;
                xkc xkcVar3 = (xkc) this.h;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                long j3 = e5bVar.b;
                int i6 = e5bVar.a;
                HashMap hashMap4 = e5bVar.h;
                ArrayList arrayList5 = e5bVar.e;
                e5bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i7 = tL_starGiftCollection2.collection_id;
                    f5bVar.d = i7;
                    hashMap4.put(Integer.valueOf(i7), f5bVar);
                    e5bVar.j();
                    ru7.f(i6).k(ru7.K3, Long.valueOf(j3), e5bVar);
                    xkcVar3.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                        m41.b0(S).g0(tL_error5, false);
                    }
                    arrayList5.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    e5bVar.j();
                    ru7.f(i6).k(ru7.K3, Long.valueOf(j3), e5bVar);
                    break;
                }
                break;
            case 12:
                adb adbVar = (adb) this.c;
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
                    adbVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), am.M(4.0f), 0, 0);
                if (b4 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 13:
                feb febVar = (feb) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                ArrayList arrayList9 = (ArrayList) this.h;
                HashSet hashSet = (HashSet) this.b;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) febVar.e);
                sb.append("{");
                sb.append(febVar.d);
                sb.append("} preloadCache {");
                sb.append(meb.k0(arrayList6));
                gp9.s("}", sb);
                ArrayList arrayList10 = febVar.g;
                arrayList10.clear();
                arrayList10.addAll(arrayList7);
                febVar.t = false;
                int i8 = febVar.c;
                li7.s1(i8).k4(arrayList8, true);
                li7.s1(i8).d4(arrayList9, true);
                if (febVar.v) {
                    febVar.v = false;
                    febVar.y = null;
                    febVar.j();
                    break;
                } else {
                    febVar.m.addAll(hashSet);
                    febVar.k.clear();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        febVar.t((ca7) arrayList6.get(i9), true);
                    }
                    febVar.d(false);
                    eeb eebVar = febVar.y;
                    if (eebVar != null) {
                        eebVar.a(0);
                        febVar.y = null;
                    }
                    ru7.f(i8).k(ru7.C5, febVar);
                    break;
                }
            case 14:
                ((VideoSource) this.c).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.d, (Integer) this.e, (VideoSource.AspectRatio) this.f, (Integer) this.h, (Integer) this.b);
                break;
            case 15:
                ((WalletEngine2) this.c).lambda$prepareTonConnectTransferPair$8((byte[]) this.h, (ka5) this.d, (String) this.e, (ka5) this.f, (qkc) this.b);
                break;
            case 16:
                ((WalletEngine2) this.c).lambda$prepareSendNFT$29((String) this.d, (String) this.e, (String) this.f, (byte[]) this.h, (qkc) this.b);
                break;
            default:
                int[] iArr2 = (int[]) this.c;
                TLObject tLObject8 = (TLObject) this.f;
                li7 li7Var = (li7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                o5d o5dVar = (o5d) this.h;
                u62 u62Var = (u62) this.b;
                iArr2[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    li7Var.k4(tL_contacts_resolvedPeer.users, false);
                    li7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = li7Var.X1(Long.valueOf(fi3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        o5dVar.run();
                        break;
                    }
                }
                u62Var.a(null);
                break;
        }
    }

    public /* synthetic */ i5a(o5b o5bVar, List list, og2 og2Var, TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, qj0 qj0Var, Activity activity) {
        this.a = (byte) 7;
        this.c = o5bVar;
        this.e = list;
        this.f = og2Var;
        this.h = tL_inputStorePaymentStarsGiveaway;
        this.b = qj0Var;
        this.d = activity;
    }

    public /* synthetic */ i5a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = obj6;
    }

    public /* synthetic */ i5a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.f = tLObject;
        this.d = obj2;
        this.e = obj3;
        this.h = obj4;
        this.b = obj5;
    }

    public /* synthetic */ i5a(s9a s9aVar, TLRPC.TL_error tL_error, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TLRPC.User user, TwoStepVerificationActivity twoStepVerificationActivity, TLRPC.TL_channels_editCreator tL_channels_editCreator) {
        this.a = (byte) 1;
        this.c = s9aVar;
        this.d = tL_error;
        this.e = tL_inputCheckPasswordSRP;
        this.b = user;
        this.f = twoStepVerificationActivity;
        this.h = tL_channels_editCreator;
    }
}
