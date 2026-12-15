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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class m6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ m6a(WalletEngine2 walletEngine2, byte[] bArr, bb5 bb5Var, String str, bb5 bb5Var2, jmc jmcVar) {
        this.a = (byte) 15;
        this.c = walletEngine2;
        this.h = bArr;
        this.d = bb5Var;
        this.e = str;
        this.f = bb5Var2;
        this.b = jmcVar;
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
                p6a p6aVar = (p6a) this.c;
                Activity activity = (Activity) this.d;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                byte[] bArr = (byte[]) this.h;
                TLRPC.User user = (TLRPC.User) this.b;
                p6aVar.n = false;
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
                p6aVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = ri3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = p6aVar.getConnectionsManager().getCurrentTime();
                p6aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                p6aVar.getMessagesController().y.add(tL_dialog);
                p6aVar.getMessagesController().i5(null);
                wl7 messagesStorage = p6aVar.getMessagesStorage();
                messagesStorage.a.b(new u37(messagesStorage, encryptedChat, user, tL_dialog, (byte) 11));
                p6aVar.getNotificationCenter().k(3, new Object[0]);
                p6aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new fv9(p6aVar, (byte) 16));
                break;
            case 1:
                final xaa xaaVar = (xaa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.e;
                TLRPC.User user2 = (TLRPC.User) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
                if (tL_error != null) {
                    if (xaaVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xaaVar.a2);
                                alertDialog$Builder.a.S = fi6.M0(bf2.V(xaaVar.O1) ? 2131751281 : 2131751274, null);
                                alertDialog$Builder.a.U = bm.V2(fi6.a0(null, null, 2131751251, xaaVar.O1.title, klc.k(user2, true)));
                                alertDialog$Builder.j(fi6.M0(2131751255, null), new u0a(xaaVar, user2, b));
                                alertDialog$Builder.g(fi6.M0(2131752564, null), new vd() { // from class: oaa
                                    @Override // vd
                                    public final void o(de deVar2, int i3) {
                                        byte b6 = b5;
                                        xaa xaaVar2 = xaaVar;
                                        switch (b6) {
                                            case 0:
                                                xaaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    xaaVar2.dismiss();
                                                    S2.presentFragment(new mhc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                xaaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                xaaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(xaaVar.a).sendRequest(new TL_account.getPassword(), new ew8(xaaVar, twoStepVerificationActivity, user2, b3), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (xaaVar.a2 != null && !wkc.h(k5.a(xaaVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new za6(5, xaaVar.a, null, xaaVar.a2, S2);
                                        break;
                                    }
                                } else {
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        xaaVar.dismiss();
                                        S3.presentFragment(new c7c(1));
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
                                    dk.e0(tL_error, S4, bf2.V(xaaVar.O1), bf2.Y(xaaVar.O1), tL_channels_editCreator);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.u0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(xaaVar.a2);
                            alertDialog$Builder2.a.S = fi6.M0(2131751256, null);
                            LinearLayout linearLayout = new LinearLayout(xaaVar.a2);
                            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(xaaVar.a2);
                            int i3 = vxb.d5;
                            xyb.X(textView, i3, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((fi6.a0 ? 5 : 3) | 48);
                            if (bf2.V(xaaVar.O1)) {
                                ms9.q(null, null, 2131751242, new Object[]{klc.k(user2, true)}, textView);
                            } else {
                                ms9.q(null, null, 2131751260, new Object[]{klc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, x2f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(xaaVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, x2f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(xaaVar.a2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(fi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), fi6.a0 ? 0 : bm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            xyb.s(imageView, i3, null, mode);
                            TextView textView2 = new TextView(xaaVar.a2);
                            xyb.X(textView2, i3, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((fi6.a0 ? 5 : 3) | 48);
                            textView2.setText(bm.V2(fi6.M0(2131751259, null)));
                            if (fi6.a0) {
                                linearLayout2.addView(textView2, x2f.o(-1, -2));
                                linearLayout2.addView(imageView, x2f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, x2f.o(-2, -2));
                                linearLayout2.addView(textView2, x2f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(xaaVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, x2f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(xaaVar.a2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(fi6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), fi6.a0 ? 0 : bm.M(11.0f), 0);
                            xyb.s(imageView2, i3, null, mode);
                            TextView textView3 = new TextView(xaaVar.a2);
                            xyb.X(textView3, i3, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((fi6.a0 ? 5 : 3) | 48);
                            textView3.setText(bm.V2(fi6.M0(2131751258, null)));
                            if (fi6.a0) {
                                linearLayout3.addView(textView3, x2f.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, x2f.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, x2f.o(-2, -2));
                                linearLayout3.addView(textView3, x2f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b6 = 1;
                                alertDialog$Builder2.j(fi6.M0(2131751250, null), new vd() { // from class: oaa
                                    @Override // vd
                                    public final void o(de deVar2, int i32) {
                                        byte b62 = b6;
                                        xaa xaaVar2 = xaaVar;
                                        switch (b62) {
                                            case 0:
                                                xaaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    xaaVar2.dismiss();
                                                    S22.presentFragment(new mhc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                xaaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                xaaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b7 = 2;
                                alertDialog$Builder2.g(fi6.M0(2131752564, null), new vd() { // from class: oaa
                                    @Override // vd
                                    public final void o(de deVar2, int i32) {
                                        byte b62 = b7;
                                        xaa xaaVar2 = xaaVar;
                                        switch (b62) {
                                            case 0:
                                                xaaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    xaaVar2.dismiss();
                                                    S22.presentFragment(new mhc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                xaaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                xaaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(xaaVar.a2);
                                xyb.X(textView4, i3, null);
                                textView4.setTextSize(1, 16.0f);
                                ms9.p(textView4, (fi6.a0 ? i2 : 3) | 48, null, 2131751257);
                                linearLayout.addView(textView4, x2f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b8 = 3;
                                alertDialog$Builder2.g(fi6.M0(2131747473, null), new vd() { // from class: oaa
                                    @Override // vd
                                    public final void o(de deVar2, int i32) {
                                        byte b62 = b8;
                                        xaa xaaVar2 = xaaVar;
                                        switch (b62) {
                                            case 0:
                                                xaaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    xaaVar2.dismiss();
                                                    S22.presentFragment(new mhc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                xaaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                xaaVar2.Y1.setLoading(false);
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
                    be beVar = xaaVar.Q1;
                    if (beVar != null) {
                        beVar.run();
                    }
                    xaaVar.dismiss();
                    twoStepVerificationActivity.u0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 2:
                nga ngaVar = (nga) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                ydb ydbVar = (ydb) this.b;
                iga igaVar = new iga(ngaVar);
                igaVar.f = str2;
                igaVar.e = str3;
                igaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    gga ggaVar = (gga) arrayList.get(i4);
                    File file = new File(ggaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            igaVar.h += length;
                            igaVar.d.add(ggaVar);
                            igaVar.a.put(ggaVar.a, ggaVar);
                            hashMap.put(ggaVar.a, igaVar);
                            i4++;
                            j = 0;
                        }
                    }
                    if (i4 == 0) {
                        bm.f3(new wea(ydbVar, b5));
                        break;
                    } else {
                        i4++;
                        j = 0;
                    }
                }
                bm.f3(new y88((Object) ngaVar, (Object) igaVar, (Object) hashMap, (Object) str3, (Object) ydbVar, (byte) 22));
                break;
            case 3:
                nga ngaVar2 = (nga) this.c;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.d;
                xa7 xa7Var = (xa7) this.e;
                File file2 = (File) this.f;
                zfa zfaVar = (zfa) this.h;
                String str5 = (String) this.b;
                if (tL_photo != null) {
                    TLRPC.Message message = xa7Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(xa7Var.k);
                    ngaVar2.getMessagesStorage().m1(arrayList2, false, true, false, 0, false, xa7Var.r1 ? 1 : 0, 0L);
                    ngaVar2.getNotificationCenter().k(51, xa7Var.k);
                    zfaVar.g = (TLRPC.PhotoSize) o40.h(1, tL_photo.sizes);
                    zfaVar.h = tL_photo;
                    zfaVar.l = null;
                    if (zfaVar.e == 4) {
                        zfaVar.p = true;
                        ngaVar2.L(zfaVar, zfaVar.x.indexOf(xa7Var));
                        break;
                    } else {
                        ngaVar2.L(zfaVar, -1);
                        break;
                    }
                } else {
                    if (o21.a) {
                        StringBuilder p = zs8.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        zf4.d(p.toString());
                    }
                    zfaVar.c();
                    break;
                }
            case 4:
                nga ngaVar3 = (nga) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                zfa zfaVar2 = (zfa) this.e;
                String str6 = (String) this.h;
                xa7 xa7Var2 = (xa7) this.b;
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
                    zfaVar2.j = null;
                    zfaVar2.i = null;
                    HashMap hashMap2 = zfaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = zfaVar2.x.indexOf(xa7Var2);
                    ArrayList arrayList3 = zfaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) zfaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = zfaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) zfaVar2.E.get(str6 + "_t");
                        }
                    }
                    zfaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        zfaVar2.p = true;
                        ngaVar3.L(zfaVar2, indexOf);
                        break;
                    } else {
                        ngaVar3.s0(zfaVar2, false);
                        break;
                    }
                } else {
                    zfaVar2.c();
                    break;
                }
            case 5:
                final p4b p4bVar = (p4b) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.h;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                p4bVar.getClass();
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
                    LinearLayout linearLayout4 = new LinearLayout(p4bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    TextView b9 = abf.b(p4bVar.getContext(), 16.0f, vxb.d5, false, null);
                    b9.setText(fi6.M0(2131749989, null));
                    linearLayout4.addView(b9, x2f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    ctb ctbVar = new ctb(p4bVar.getContext(), p4bVar.H0);
                    atb b10 = ctbVar.b(charSequence);
                    b10.setFilled(true);
                    hza hzaVar = (hza) b10.getChildAt(0);
                    hzaVar.setTextSize(1, 12.0f);
                    hzaVar.setGravity(17);
                    linearLayout4.addView(ctbVar, x2f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, p4bVar.H0, p4bVar.getContext());
                    alertDialog$Builder3.a.S = fi6.M0(2131749988, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(fi6.M0(2131752564, null), null);
                    final long j2 = j;
                    alertDialog$Builder3.j(g9b.U0(fi6.a0(null, null, 2131749990, Integer.valueOf((int) j))), new vd() { // from class: a2b
                        @Override // vd
                        public final void o(de deVar2, int i6) {
                            p4b p4bVar2 = p4b.this;
                            p4bVar2.getClass();
                            u11 h = deVar2.h(-1, true, true);
                            h.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(p4bVar2.a).sendRequest(tL_payments_sendStarsForm, new kk3(p4bVar2, h, deVar2, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    p4bVar.j().g0(tL_error2, false);
                    break;
                }
                break;
            case 6:
                p4b p4bVar2 = (p4b) this.c;
                TLObject tLObject4 = (TLObject) this.f;
                r25[] r25VarArr = (r25[]) this.d;
                Long l = (Long) this.e;
                gza gzaVar = (gza) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    ij7.s1(p4bVar2.a).k4(tL_users_userFull.users, false);
                    ij7.s1(p4bVar2.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        o40.w(fi6.a0(null, null, 2131743300, ri3.s(l.longValue())), new m41(r25VarArr[0].c, p4bVar2.H0), R.raw.error, 36);
                        break;
                    } else {
                        gzaVar.run();
                        break;
                    }
                } else {
                    e41 Z = p4bVar2.j().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 7:
                a7b a7bVar = (a7b) this.c;
                List list = (List) this.e;
                xg2 xg2Var = (xg2) this.f;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.h;
                qj0 qj0Var = (qj0) this.b;
                Activity activity2 = (Activity) this.d;
                if (list.isEmpty()) {
                    bm.f3(new u5b(xg2Var, b5));
                    break;
                } else {
                    ox8 ox8Var = (ox8) list.get(0);
                    if (ox8Var.a() == null) {
                        bm.f3(new u5b(xg2Var, b4));
                        break;
                    } else {
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(a7bVar.a).sendRequest(tL_payments_canPurchaseStore, new vo0(ox8Var, qj0Var, (jmc) xg2Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                        break;
                    }
                }
            case 8:
                a7b a7bVar2 = (a7b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                xa7 xa7Var3 = (xa7) this.e;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.h;
                qmc qmcVar = (qmc) this.b;
                zArr[0] = true;
                a7bVar2.Y(xa7Var3, inputInvoice, tL_payments_paymentFormStars, new g82(qmcVar, b2));
                break;
            case 9:
                a7b a7bVar3 = (a7b) this.c;
                Runnable runnable = (Runnable) this.d;
                xa7 xa7Var4 = (xa7) this.e;
                TLRPC.InputInvoice inputInvoice2 = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = (TLRPC.TL_payments_paymentFormStars) this.h;
                qmc qmcVar2 = (qmc) this.b;
                if (a7bVar3.e) {
                    a7bVar3.X(xa7Var4, inputInvoice2, tL_payments_paymentFormStars2, runnable, qmcVar2);
                    break;
                } else {
                    a7b.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 10:
                a7b a7bVar4 = (a7b) this.c;
                TLObject tLObject5 = (TLObject) this.f;
                xa7 xa7Var5 = (xa7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                hp1 hp1Var = (hp1) this.h;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    a7bVar4.X(xa7Var5, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, hp1Var, null);
                } else {
                    a7b.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                hp1Var.run();
                break;
            case 11:
                q6b q6bVar = (q6b) this.c;
                TLObject tLObject6 = (TLObject) this.f;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                r6b r6bVar = (r6b) this.e;
                qmc qmcVar3 = (qmc) this.h;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                long j3 = q6bVar.b;
                int i6 = q6bVar.a;
                HashMap hashMap4 = q6bVar.h;
                ArrayList arrayList5 = q6bVar.e;
                q6bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i7 = tL_starGiftCollection2.collection_id;
                    r6bVar.d = i7;
                    hashMap4.put(Integer.valueOf(i7), r6bVar);
                    q6bVar.j();
                    ov7.f(i6).k(ov7.K3, Long.valueOf(j3), q6bVar);
                    qmcVar3.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                        m41.b0(S).g0(tL_error5, false);
                    }
                    arrayList5.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    q6bVar.j();
                    ov7.f(i6).k(ov7.K3, Long.valueOf(j3), q6bVar);
                    break;
                }
                break;
            case 12:
                meb mebVar = (meb) this.c;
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
                    mebVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), bm.M(4.0f), 0, 0);
                if (b4 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 13:
                rfb rfbVar = (rfb) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                ArrayList arrayList9 = (ArrayList) this.h;
                HashSet hashSet = (HashSet) this.b;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) rfbVar.e);
                sb.append("{");
                sb.append(rfbVar.d);
                sb.append("} preloadCache {");
                sb.append(yfb.k0(arrayList6));
                ms9.r("}", sb);
                ArrayList arrayList10 = rfbVar.g;
                arrayList10.clear();
                arrayList10.addAll(arrayList7);
                rfbVar.t = false;
                int i8 = rfbVar.c;
                ij7.s1(i8).k4(arrayList8, true);
                ij7.s1(i8).d4(arrayList9, true);
                if (rfbVar.v) {
                    rfbVar.v = false;
                    rfbVar.y = null;
                    rfbVar.j();
                    break;
                } else {
                    rfbVar.m.addAll(hashSet);
                    rfbVar.k.clear();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        rfbVar.t((xa7) arrayList6.get(i9), true);
                    }
                    rfbVar.d(false);
                    qfb qfbVar = rfbVar.y;
                    if (qfbVar != null) {
                        qfbVar.a(0);
                        rfbVar.y = null;
                    }
                    ov7.f(i8).k(ov7.C5, rfbVar);
                    break;
                }
            case 14:
                ((VideoSource) this.c).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.d, (Integer) this.e, (VideoSource.AspectRatio) this.f, (Integer) this.h, (Integer) this.b);
                break;
            case 15:
                ((WalletEngine2) this.c).lambda$prepareTonConnectTransferPair$8((byte[]) this.h, (bb5) this.d, (String) this.e, (bb5) this.f, (jmc) this.b);
                break;
            case 16:
                ((WalletEngine2) this.c).lambda$prepareSendNFT$29((String) this.d, (String) this.e, (String) this.f, (byte[]) this.h, (jmc) this.b);
                break;
            default:
                int[] iArr2 = (int[]) this.c;
                TLObject tLObject8 = (TLObject) this.f;
                ij7 ij7Var = (ij7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                i7d i7dVar = (i7d) this.h;
                u62 u62Var = (u62) this.b;
                iArr2[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    ij7Var.k4(tL_contacts_resolvedPeer.users, false);
                    ij7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = ij7Var.X1(Long.valueOf(ri3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        i7dVar.run();
                        break;
                    }
                }
                u62Var.a(null);
                break;
        }
    }

    public /* synthetic */ m6a(a7b a7bVar, List list, xg2 xg2Var, TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, qj0 qj0Var, Activity activity) {
        this.a = (byte) 7;
        this.c = a7bVar;
        this.e = list;
        this.f = xg2Var;
        this.h = tL_inputStorePaymentStarsGiveaway;
        this.b = qj0Var;
        this.d = activity;
    }

    public /* synthetic */ m6a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = obj6;
    }

    public /* synthetic */ m6a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.f = tLObject;
        this.d = obj2;
        this.e = obj3;
        this.h = obj4;
        this.b = obj5;
    }

    public /* synthetic */ m6a(xaa xaaVar, TLRPC.TL_error tL_error, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TLRPC.User user, TwoStepVerificationActivity twoStepVerificationActivity, TLRPC.TL_channels_editCreator tL_channels_editCreator) {
        this.a = (byte) 1;
        this.c = xaaVar;
        this.d = tL_error;
        this.e = tL_inputCheckPasswordSRP;
        this.b = user;
        this.f = twoStepVerificationActivity;
        this.h = tL_channels_editCreator;
    }
}
