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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class naa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ naa(epa epaVar, String str, String str2, String str3, ArrayList arrayList, vmb vmbVar) {
        this.a = (byte) 4;
        this.b = epaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = vmbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        e T;
        String str;
        long j = 0;
        byte b = 5;
        byte b2 = 8;
        TLRPC.PhotoSize photoSize = null;
        byte b3 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                qaa qaaVar = (qaa) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                oaa oaaVar = (oaa) this.h;
                qaaVar.k = false;
                qaaVar.l = true;
                int i4 = qaaVar.a;
                cq7.w1(i4).p4(arrayList, true);
                cq7.w1(i4).i4(arrayList2, true);
                rn.g(i4).d(arrayList3);
                ArrayList arrayList5 = qaaVar.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                qaaVar.l();
                if (!qaaVar.m) {
                    oaaVar.run();
                    break;
                }
                break;
            case 1:
                qaa qaaVar2 = (qaa) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                ArrayList arrayList9 = (ArrayList) this.f;
                jv6 jv6Var = (jv6) this.h;
                ArrayList arrayList10 = qaaVar2.c;
                ArrayList arrayList11 = qaaVar2.i;
                int i5 = qaaVar2.a;
                cq7.w1(i5).p4(arrayList6, true);
                cq7.w1(i5).i4(arrayList7, true);
                rn.g(i5).d(arrayList8);
                for (int i6 = 0; i6 < arrayList9.size(); i6++) {
                    qaaVar2.i(((Long) arrayList9.get(i6)).longValue());
                }
                for (int i7 = 0; i7 < jv6Var.m(); i7++) {
                    long j2 = jv6Var.j(i7);
                    qh7 qh7Var = new qh7(qaaVar2.a, (TLRPC.Message) jv6Var.n(i7), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i8 = 0; i8 < arrayList11.size(); i8++) {
                        paa paaVar = (paa) arrayList11.get(i8);
                        if (paaVar.a == j2) {
                            paaVar.c = qh7Var.i1();
                            paaVar.d = qh7Var;
                        }
                    }
                    for (int i9 = 0; i9 < arrayList10.size(); i9++) {
                        paa paaVar2 = (paa) arrayList10.get(i9);
                        if (paaVar2.a == j2) {
                            paaVar2.c = qh7Var.i1();
                            paaVar2.d = qh7Var;
                        }
                    }
                }
                qaaVar2.k();
                break;
            case 2:
                bfa bfaVar = (bfa) this.b;
                Activity activity = (Activity) this.c;
                ef efVar = (ef) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                TLRPC.User user = (TLRPC.User) this.h;
                bfaVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        efVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        rk4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                bfaVar.getMessagesController().l4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = im3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = bfaVar.getConnectionsManager().getCurrentTime();
                bfaVar.getMessagesController().W.k(tL_dialog.id, tL_dialog);
                bfaVar.getMessagesController().y.add(tL_dialog);
                bfaVar.getMessagesController().n5(null);
                qs7 messagesStorage = bfaVar.getMessagesStorage();
                messagesStorage.a.b(new jb7(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
                bfaVar.getNotificationCenter().k(3, new Object[0]);
                bfaVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new ov9(bfaVar, (byte) 24));
                break;
            case 3:
                final mja mjaVar = (mja) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLMethod_channels_editCreator_layer222 tLMethod_channels_editCreator_layer222 = (TLMethod_channels_editCreator_layer222) this.h;
                if (tL_error != null) {
                    if (mjaVar.d2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mjaVar.d2);
                                alertDialog$Builder.a.V = uo6.M0(fh2.V(mjaVar.R1) ? 2131751245 : 2131751238, null);
                                alertDialog$Builder.a.X = cn.W2(uo6.a0(null, null, 2131751215, mjaVar.R1.title, lvc.k(user2, true)));
                                alertDialog$Builder.j(uo6.M0(2131751219, null), new l8a((Object) mjaVar, (Object) user2, (byte) 6));
                                String M0 = uo6.M0(2131752532, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M0, new we() { // from class: dja
                                    @Override // we
                                    public final void y(ef efVar2, int i10) {
                                        byte b4 = objArr;
                                        mja mjaVar2 = mjaVar;
                                        switch (b4) {
                                            case 0:
                                                mjaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    mjaVar2.dismiss();
                                                    T2.presentFragment(new lrc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                mjaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                mjaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(mjaVar.a).sendRequest(new TLMethod_account_getPassword(), new q39(mjaVar, twoStepVerificationActivity, user2, b2), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (mjaVar.d2 != null && !yuc.h(k5.a(mjaVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new ph6(5, mjaVar.a, null, mjaVar.d2, T2);
                                        break;
                                    }
                                } else {
                                    e T3 = LaunchActivity.T();
                                    if (T3 != null) {
                                        mjaVar.dismiss();
                                        T3.presentFragment(new qgc(1));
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
                                    el.e0(tL_error, T4, fh2.V(mjaVar.R1), fh2.Y(mjaVar.R1), tLMethod_channels_editCreator_layer222);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mjaVar.d2);
                            alertDialog$Builder2.a.V = uo6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(mjaVar.d2);
                            linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(mjaVar.d2);
                            int i10 = d7c.d5;
                            f8c.X(textView, i10, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((uo6.a0 ? 5 : 3) | 48);
                            if (fh2.V(mjaVar.R1)) {
                                hd9.q(null, null, 2131751206, new Object[]{lvc.k(user2, true)}, textView);
                            } else {
                                hd9.q(null, null, 2131751224, new Object[]{lvc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, eff.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(mjaVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(mjaVar.d2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(uo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), uo6.a0 ? 0 : cn.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            f8c.s(imageView, i10, null, mode);
                            TextView textView2 = new TextView(mjaVar.d2);
                            f8c.X(textView2, i10, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((uo6.a0 ? 5 : 3) | 48);
                            textView2.setText(cn.W2(uo6.M0(2131751223, null)));
                            if (uo6.a0) {
                                linearLayout2.addView(textView2, eff.o(-1, -2));
                                linearLayout2.addView(imageView, eff.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, eff.o(-2, -2));
                                linearLayout2.addView(textView2, eff.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(mjaVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(mjaVar.d2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(uo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), uo6.a0 ? 0 : cn.M(11.0f), 0);
                            f8c.s(imageView2, i10, null, mode);
                            TextView textView3 = new TextView(mjaVar.d2);
                            f8c.X(textView3, i10, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((uo6.a0 ? 5 : 3) | 48);
                            textView3.setText(cn.W2(uo6.M0(2131751222, null)));
                            if (uo6.a0) {
                                linearLayout3.addView(textView3, eff.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, eff.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, eff.o(-2, -2));
                                linearLayout3.addView(textView3, eff.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b4 = 1;
                                alertDialog$Builder2.j(uo6.M0(2131751214, null), new we() { // from class: dja
                                    @Override // we
                                    public final void y(ef efVar2, int i102) {
                                        byte b42 = b4;
                                        mja mjaVar2 = mjaVar;
                                        switch (b42) {
                                            case 0:
                                                mjaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    mjaVar2.dismiss();
                                                    T22.presentFragment(new lrc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                mjaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                mjaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b5 = 2;
                                alertDialog$Builder2.g(uo6.M0(2131752532, null), new we() { // from class: dja
                                    @Override // we
                                    public final void y(ef efVar2, int i102) {
                                        byte b42 = b5;
                                        mja mjaVar2 = mjaVar;
                                        switch (b42) {
                                            case 0:
                                                mjaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    mjaVar2.dismiss();
                                                    T22.presentFragment(new lrc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                mjaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                mjaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(mjaVar.d2);
                                f8c.X(textView4, i10, null);
                                textView4.setTextSize(1, 16.0f);
                                hd9.p(textView4, (uo6.a0 ? i2 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, eff.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b6 = 3;
                                alertDialog$Builder2.g(uo6.M0(2131747396, null), new we() { // from class: dja
                                    @Override // we
                                    public final void y(ef efVar2, int i102) {
                                        byte b42 = b6;
                                        mja mjaVar2 = mjaVar;
                                        switch (b42) {
                                            case 0:
                                                mjaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    mjaVar2.dismiss();
                                                    T22.presentFragment(new lrc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                mjaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                mjaVar2.b2.setLoading(false);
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
                    cf cfVar = mjaVar.T1;
                    if (cfVar != null) {
                        cfVar.run();
                    }
                    mjaVar.dismiss();
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 4:
                epa epaVar = (epa) this.b;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList12 = (ArrayList) this.c;
                vmb vmbVar = (vmb) this.h;
                zoa zoaVar = new zoa(epaVar);
                zoaVar.f = str2;
                zoaVar.e = str3;
                zoaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList12.size();
                while (i3 < size) {
                    xoa xoaVar = (xoa) arrayList12.get(i3);
                    File file = new File(xoaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            zoaVar.h += length;
                            zoaVar.d.add(xoaVar);
                            zoaVar.a.put(xoaVar.a, xoaVar);
                            hashMap.put(xoaVar.a, zoaVar);
                            i3++;
                            j = 0;
                        }
                    }
                    if (i3 == 0) {
                        cn.g3(new kia(vmbVar, b2));
                        break;
                    } else {
                        i3++;
                        j = 0;
                    }
                }
                cn.g3(new fz7((Object) epaVar, (Object) zoaVar, (Object) hashMap, (Object) str3, (Object) vmbVar, (byte) 24));
                break;
            case 5:
                epa epaVar2 = (epa) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                qh7 qh7Var2 = (qh7) this.d;
                File file2 = (File) this.e;
                qoa qoaVar = (qoa) this.f;
                String str5 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = qh7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList13 = new ArrayList();
                    arrayList13.add(qh7Var2.k);
                    epaVar2.getMessagesStorage().n1(arrayList13, false, true, false, 0, false, qh7Var2.r1 ? 1 : 0, 0L);
                    epaVar2.getNotificationCenter().k(51, qh7Var2.k);
                    qoaVar.g = (TLRPC.PhotoSize) y50.g(1, tL_photo.sizes);
                    qoaVar.h = tL_photo;
                    qoaVar.l = null;
                    if (qoaVar.e == 4) {
                        qoaVar.p = true;
                        epaVar2.L(qoaVar, qoaVar.x.indexOf(qh7Var2));
                        break;
                    } else {
                        epaVar2.L(qoaVar, -1);
                        break;
                    }
                } else {
                    if (e41.a) {
                        StringBuilder p = k09.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        rk4.d(p.toString());
                    }
                    qoaVar.c();
                    break;
                }
            case 6:
                epa epaVar3 = (epa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                qoa qoaVar2 = (qoa) this.e;
                String str6 = (String) this.f;
                qh7 qh7Var3 = (qh7) this.h;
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
                    qoaVar2.j = null;
                    qoaVar2.i = null;
                    HashMap hashMap2 = qoaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = qoaVar2.x.indexOf(qh7Var3);
                    ArrayList arrayList14 = qoaVar2.A;
                    if (arrayList14 != null && indexOf >= 0 && indexOf < arrayList14.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) qoaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = qoaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) qoaVar2.E.get(str6 + "_t");
                        }
                    }
                    qoaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        qoaVar2.p = true;
                        epaVar3.L(qoaVar2, indexOf);
                        break;
                    } else {
                        epaVar3.s0(qoaVar2, false);
                        break;
                    }
                } else {
                    qoaVar2.c();
                    break;
                }
            case 7:
                final ndb ndbVar = (ndb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                ndbVar.getClass();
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
                    LinearLayout linearLayout4 = new LinearLayout(ndbVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
                    TextView b7 = eof.b(ndbVar.getContext(), 16.0f, d7c.d5, false, null);
                    b7.setText(uo6.M0(2131749918, null));
                    linearLayout4.addView(b7, eff.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    l2c l2cVar = new l2c(ndbVar.getContext(), ndbVar.K0);
                    j2c b8 = l2cVar.b(charSequence);
                    b8.setFilled(true);
                    f8b f8bVar = (f8b) b8.getChildAt(0);
                    f8bVar.setTextSize(1, 12.0f);
                    f8bVar.setGravity(17);
                    linearLayout4.addView(l2cVar, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, ndbVar.K0, ndbVar.getContext());
                    alertDialog$Builder3.a.V = uo6.M0(2131749917, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(uo6.M0(2131752532, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(eib.b1(uo6.a0(null, null, 2131749919, Integer.valueOf((int) j))), new we() { // from class: abb
                        @Override // we
                        public final void y(ef efVar2, int i12) {
                            ndb ndbVar2 = ndb.this;
                            ndbVar2.getClass();
                            j31 h = efVar2.h(-1, true, true);
                            h.d();
                            TLMethod_payments_sendStarsForm tLMethod_payments_sendStarsForm = new TLMethod_payments_sendStarsForm();
                            tLMethod_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tLMethod_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(ndbVar2.a).sendRequest(tLMethod_payments_sendStarsForm, new bo3(ndbVar2, h, efVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    ndbVar.j().g0(tL_error2, false);
                    break;
                }
                break;
            case 8:
                ndb ndbVar2 = (ndb) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                e85[] e85VarArr = (e85[]) this.d;
                Long l = (Long) this.e;
                pxa pxaVar = (pxa) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (tLObject4 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject4;
                    cq7.w1(ndbVar2.a).p4(tL_users_userFull.users, false);
                    cq7.w1(ndbVar2.a).i4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        y50.w(uo6.a0(null, null, 2131743191, im3.s(l.longValue())), new b61(e85VarArr[0].c, ndbVar2.K0), R.raw.error, 36);
                        break;
                    } else {
                        pxaVar.run();
                        break;
                    }
                } else {
                    u51 Z = ndbVar2.j().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 9:
                zfb zfbVar = (zfb) this.b;
                List list = (List) this.c;
                cj2 cj2Var = (cj2) this.d;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.e;
                bl0 bl0Var = (bl0) this.f;
                Activity activity2 = (Activity) this.h;
                if (list.isEmpty()) {
                    cn.g3(new seb(cj2Var, null == true ? 1 : 0));
                    break;
                } else {
                    c59 c59Var = (c59) list.get(0);
                    if (c59Var.a() == null) {
                        cn.g3(new seb(cj2Var, b3));
                        break;
                    } else {
                        TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
                        tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(zfbVar.a).sendRequest(tLMethod_payments_canPurchaseStore, new kq0(c59Var, bl0Var, (vwc) cj2Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 6));
                        break;
                    }
                }
            case 10:
                zfb zfbVar2 = (zfb) this.b;
                boolean[] zArr = (boolean[]) this.c;
                qh7 qh7Var4 = (qh7) this.d;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.f;
                cxc cxcVar = (cxc) this.h;
                zArr[0] = true;
                zfbVar2.Y(qh7Var4, inputInvoice, tL_payments_paymentFormStars, new ea2(cxcVar, b));
                break;
            case 11:
                zfb zfbVar3 = (zfb) this.b;
                Runnable runnable = (Runnable) this.c;
                qh7 qh7Var5 = (qh7) this.d;
                TLRPC.InputInvoice inputInvoice2 = (TLRPC.InputInvoice) this.e;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = (TLRPC.TL_payments_paymentFormStars) this.f;
                cxc cxcVar2 = (cxc) this.h;
                if (zfbVar3.e) {
                    zfbVar3.X(qh7Var5, inputInvoice2, tL_payments_paymentFormStars2, runnable, cxcVar2);
                    break;
                } else {
                    zfb.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 12:
                zfb zfbVar4 = (zfb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                qh7 qh7Var6 = (qh7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                xq1 xq1Var = (xq1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    zfbVar4.X(qh7Var6, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, xq1Var, null);
                } else {
                    zfb.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                xq1Var.run();
                break;
            case 13:
                pfb pfbVar = (pfb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                qfb qfbVar = (qfb) this.e;
                cxc cxcVar3 = (cxc) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = pfbVar.b;
                int i12 = pfbVar.a;
                HashMap hashMap4 = pfbVar.h;
                ArrayList arrayList16 = pfbVar.e;
                pfbVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList16.remove(tL_starGiftCollection);
                    arrayList16.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i13 = tL_starGiftCollection2.collection_id;
                    qfbVar.d = i13;
                    hashMap4.put(Integer.valueOf(i13), qfbVar);
                    pfbVar.j();
                    v28.f(i12).k(v28.N3, Long.valueOf(j4), pfbVar);
                    cxcVar3.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (T = LaunchActivity.T()) != null) {
                        b61.b0(T).g0(tL_error5, false);
                    }
                    arrayList16.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    pfbVar.j();
                    v28.f(i12).k(v28.N3, Long.valueOf(j4), pfbVar);
                    break;
                }
                break;
            case 14:
                jnb jnbVar = (jnb) this.b;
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
                    jnbVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), cn.M(4.0f), 0, 0);
                if (b3 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 15:
                nob nobVar = (nob) this.b;
                ArrayList arrayList17 = (ArrayList) this.c;
                ArrayList arrayList18 = (ArrayList) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                ArrayList arrayList20 = (ArrayList) this.f;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) nobVar.e);
                sb.append("{");
                sb.append(nobVar.d);
                sb.append("} preloadCache {");
                sb.append(uob.k0(arrayList17));
                hd9.r("}", sb);
                ArrayList arrayList21 = nobVar.g;
                arrayList21.clear();
                arrayList21.addAll(arrayList18);
                nobVar.t = false;
                int i14 = nobVar.c;
                cq7.w1(i14).p4(arrayList19, true);
                cq7.w1(i14).i4(arrayList20, true);
                if (nobVar.v) {
                    nobVar.v = false;
                    nobVar.y = null;
                    nobVar.j();
                    break;
                } else {
                    nobVar.m.addAll(hashSet);
                    nobVar.k.clear();
                    for (int i15 = 0; i15 < arrayList17.size(); i15++) {
                        nobVar.t((qh7) arrayList17.get(i15), true);
                    }
                    nobVar.d(false);
                    mob mobVar = nobVar.y;
                    if (mobVar != null) {
                        mobVar.a(0);
                        nobVar.y = null;
                    }
                    v28.f(i14).k(v28.G5, nobVar);
                    break;
                }
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                break;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (ah5) this.d, (String) this.e, (ah5) this.f, (vwc) this.h);
                break;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (vwc) this.h);
                break;
            default:
                int[] iArr2 = (int[]) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                cq7 cq7Var = (cq7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                ijd ijdVar = (ijd) this.f;
                r82 r82Var = (r82) this.h;
                iArr2[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    cq7Var.p4(tL_contacts_resolvedPeer.users, false);
                    cq7Var.i4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User b22 = cq7Var.b2(Long.valueOf(im3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = b22;
                    if (b22 != null) {
                        ijdVar.run();
                        break;
                    }
                }
                r82Var.a(null);
                break;
        }
    }

    public /* synthetic */ naa(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
