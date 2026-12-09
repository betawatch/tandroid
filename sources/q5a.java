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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class q5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ q5a(WalletEngine2 walletEngine2, byte[] bArr, la5 la5Var, String str, la5 la5Var2, zkc zkcVar) {
        this.a = (byte) 15;
        this.c = walletEngine2;
        this.h = bArr;
        this.d = la5Var;
        this.e = str;
        this.f = la5Var2;
        this.b = zkcVar;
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
        byte b3 = 2;
        TLRPC.PhotoSize photoSize = null;
        byte b4 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                t5a t5aVar = (t5a) this.c;
                Activity activity = (Activity) this.d;
                de deVar = (de) this.e;
                TLObject tLObject = (TLObject) this.f;
                byte[] bArr = (byte[]) this.h;
                TLRPC.User user = (TLRPC.User) this.b;
                t5aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        mf4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                t5aVar.getMessagesController().g4(encryptedChat, false);
                TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                tL_dialog.id = gi3.E(encryptedChat.id);
                tL_dialog.unread_count = 0;
                tL_dialog.top_message = 0;
                tL_dialog.last_message_date = t5aVar.getConnectionsManager().getCurrentTime();
                t5aVar.getMessagesController().T.k(tL_dialog.id, tL_dialog);
                t5aVar.getMessagesController().y.add(tL_dialog);
                t5aVar.getMessagesController().i5(null);
                ml7 messagesStorage = t5aVar.getMessagesStorage();
                messagesStorage.a.b(new g47(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
                t5aVar.getNotificationCenter().k(3, new Object[0]);
                t5aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new ku9(t5aVar, (byte) 15));
                break;
            case 1:
                final aaa aaaVar = (aaa) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.e;
                TLRPC.User user2 = (TLRPC.User) this.b;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
                if (tL_error != null) {
                    if (aaaVar.a2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(aaaVar.a2);
                                alertDialog$Builder.a.S = kh6.M0(we2.V(aaaVar.O1) ? 2131751280 : 2131751273, null);
                                alertDialog$Builder.a.U = bm.V2(kh6.a0(null, null, 2131751250, aaaVar.O1.title, bkc.k(user2, true)));
                                alertDialog$Builder.j(kh6.M0(2131751254, null), new v7a(aaaVar, user2, b3));
                                String M0 = kh6.M0(2131752563, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M0, new vd() { // from class: r9a
                                    @Override // vd
                                    public final void m(de deVar2, int i4) {
                                        byte b5 = objArr;
                                        aaa aaaVar2 = aaaVar;
                                        switch (b5) {
                                            case 0:
                                                aaaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    aaaVar2.dismiss();
                                                    S2.presentFragment(new fgc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                aaaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                aaaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(aaaVar.a).sendRequest(new TL_account.getPassword(), new ov8(aaaVar, twoStepVerificationActivity, user2, b2), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (aaaVar.a2 != null && !njc.h(k5.a(aaaVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new fa6(5, aaaVar.a, null, aaaVar.a2, S2);
                                        break;
                                    }
                                } else {
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        aaaVar.dismiss();
                                        S3.presentFragment(new p5c(1));
                                        break;
                                    }
                                }
                            } else {
                                if (twoStepVerificationActivity != null) {
                                    twoStepVerificationActivity.t0();
                                    twoStepVerificationActivity.finishFragment();
                                }
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    dk.e0(tL_error, S4, we2.V(aaaVar.O1), we2.Y(aaaVar.O1), tL_channels_editCreator);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.t0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(aaaVar.a2);
                            alertDialog$Builder2.a.S = kh6.M0(2131751255, null);
                            LinearLayout linearLayout = new LinearLayout(aaaVar.a2);
                            linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(aaaVar.a2);
                            int i4 = nwb.j5;
                            lxb.X(textView, i4, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((kh6.a0 ? 5 : 3) | 48);
                            if (we2.V(aaaVar.O1)) {
                                op9.r(null, null, 2131751241, new Object[]{bkc.k(user2, true)}, textView);
                            } else {
                                op9.r(null, null, 2131751259, new Object[]{bkc.k(user2, true)}, textView);
                            }
                            linearLayout.addView(textView, k1f.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(aaaVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(aaaVar.a2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(kh6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), kh6.a0 ? 0 : bm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            lxb.s(imageView, i4, null, mode);
                            TextView textView2 = new TextView(aaaVar.a2);
                            lxb.X(textView2, i4, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((kh6.a0 ? 5 : 3) | 48);
                            textView2.setText(bm.V2(kh6.M0(2131751258, null)));
                            if (kh6.a0) {
                                linearLayout2.addView(textView2, k1f.o(-1, -2));
                                linearLayout2.addView(imageView, k1f.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, k1f.o(-2, -2));
                                linearLayout2.addView(textView2, k1f.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(aaaVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(aaaVar.a2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(kh6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), kh6.a0 ? 0 : bm.M(11.0f), 0);
                            lxb.s(imageView2, i4, null, mode);
                            TextView textView3 = new TextView(aaaVar.a2);
                            lxb.X(textView3, i4, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((kh6.a0 ? 5 : 3) | 48);
                            textView3.setText(bm.V2(kh6.M0(2131751257, null)));
                            if (kh6.a0) {
                                linearLayout3.addView(textView3, k1f.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, k1f.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, k1f.o(-2, -2));
                                linearLayout3.addView(textView3, k1f.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b5 = 1;
                                alertDialog$Builder2.j(kh6.M0(2131751249, null), new vd() { // from class: r9a
                                    @Override // vd
                                    public final void m(de deVar2, int i42) {
                                        byte b52 = b5;
                                        aaa aaaVar2 = aaaVar;
                                        switch (b52) {
                                            case 0:
                                                aaaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    aaaVar2.dismiss();
                                                    S22.presentFragment(new fgc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                aaaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                aaaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b6 = 2;
                                alertDialog$Builder2.g(kh6.M0(2131752563, null), new vd() { // from class: r9a
                                    @Override // vd
                                    public final void m(de deVar2, int i42) {
                                        byte b52 = b6;
                                        aaa aaaVar2 = aaaVar;
                                        switch (b52) {
                                            case 0:
                                                aaaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    aaaVar2.dismiss();
                                                    S22.presentFragment(new fgc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                aaaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                aaaVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(aaaVar.a2);
                                lxb.X(textView4, i4, null);
                                textView4.setTextSize(1, 16.0f);
                                op9.q(textView4, (kh6.a0 ? i2 : 3) | 48, null, 2131751256);
                                linearLayout.addView(textView4, k1f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b7 = 3;
                                alertDialog$Builder2.g(kh6.M0(2131747497, null), new vd() { // from class: r9a
                                    @Override // vd
                                    public final void m(de deVar2, int i42) {
                                        byte b52 = b7;
                                        aaa aaaVar2 = aaaVar;
                                        switch (b52) {
                                            case 0:
                                                aaaVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    aaaVar2.dismiss();
                                                    S22.presentFragment(new fgc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                aaaVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                aaaVar2.Y1.setLoading(false);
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
                    be beVar = aaaVar.Q1;
                    if (beVar != null) {
                        beVar.run();
                    }
                    aaaVar.dismiss();
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 2:
                qfa qfaVar = (qfa) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList = (ArrayList) this.h;
                pcb pcbVar = (pcb) this.b;
                lfa lfaVar = new lfa(qfaVar);
                lfaVar.f = str2;
                lfaVar.e = str3;
                lfaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                while (i3 < size) {
                    jfa jfaVar = (jfa) arrayList.get(i3);
                    File file = new File(jfaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            lfaVar.h += length;
                            lfaVar.d.add(jfaVar);
                            lfaVar.a.put(jfaVar.a, jfaVar);
                            hashMap.put(jfaVar.a, lfaVar);
                            i3++;
                            j = 0;
                        }
                    }
                    if (i3 == 0) {
                        bm.f3(new ku9(pcbVar, (byte) 29));
                        break;
                    } else {
                        i3++;
                        j = 0;
                    }
                }
                bm.f3(new ww7(qfaVar, lfaVar, hashMap, str3, pcbVar, (byte) 24));
                break;
            case 3:
                qfa qfaVar2 = (qfa) this.c;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.d;
                pa7 pa7Var = (pa7) this.e;
                File file2 = (File) this.f;
                cfa cfaVar = (cfa) this.h;
                String str5 = (String) this.b;
                if (tL_photo != null) {
                    TLRPC.Message message = pa7Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(pa7Var.k);
                    qfaVar2.getMessagesStorage().l1(arrayList2, false, true, false, 0, false, pa7Var.r1 ? 1 : 0, 0L);
                    qfaVar2.getNotificationCenter().k(51, pa7Var.k);
                    cfaVar.g = (TLRPC.PhotoSize) k10.g(1, tL_photo.sizes);
                    cfaVar.h = tL_photo;
                    cfaVar.l = null;
                    if (cfaVar.e == 4) {
                        cfaVar.p = true;
                        qfaVar2.L(cfaVar, cfaVar.x.indexOf(pa7Var));
                        break;
                    } else {
                        qfaVar2.L(cfaVar, -1);
                        break;
                    }
                } else {
                    if (o21.a) {
                        StringBuilder p = js8.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        mf4.d(p.toString());
                    }
                    cfaVar.c();
                    break;
                }
            case 4:
                qfa qfaVar3 = (qfa) this.c;
                TLObject tLObject2 = (TLObject) this.f;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                cfa cfaVar2 = (cfa) this.e;
                String str6 = (String) this.h;
                pa7 pa7Var2 = (pa7) this.b;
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
                    cfaVar2.j = null;
                    cfaVar2.i = null;
                    HashMap hashMap2 = cfaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = cfaVar2.x.indexOf(pa7Var2);
                    ArrayList arrayList3 = cfaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) cfaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = cfaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) cfaVar2.E.get(str6 + "_t");
                        }
                    }
                    cfaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        cfaVar2.p = true;
                        qfaVar3.L(cfaVar2, indexOf);
                        break;
                    } else {
                        qfaVar3.s0(cfaVar2, false);
                        break;
                    }
                } else {
                    cfaVar2.c();
                    break;
                }
            case 5:
                h3b h3bVar = (h3b) this.c;
                TLObject tLObject3 = (TLObject) this.f;
                d25[] d25VarArr = (d25[]) this.d;
                Long l = (Long) this.e;
                zt9 zt9Var = (zt9) this.h;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                if (tLObject3 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject3;
                    xi7.s1(h3bVar.a).k4(tL_users_userFull.users, false);
                    xi7.s1(h3bVar.a).d4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        k10.v(kh6.a0(null, null, 2131743330, gi3.s(l.longValue())), new m41(d25VarArr[0].c, h3bVar.H0), R.raw.error, 36);
                        break;
                    } else {
                        zt9Var.run();
                        break;
                    }
                } else {
                    e41 Z = h3bVar.j().Z(tL_error2);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 6:
                final h3b h3bVar2 = (h3b) this.c;
                TLObject tLObject4 = (TLObject) this.f;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                h3bVar2.getClass();
                if (tLObject4 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject4;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList4 = paymentForm.invoice.prices;
                    int size2 = arrayList4.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList4.get(i5);
                        i5++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(h3bVar2.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(bm.M(23.0f), 0, bm.M(23.0f), 0);
                    TextView b8 = n9f.b(h3bVar2.getContext(), 16.0f, nwb.j5, false, null);
                    b8.setText(kh6.M0(2131749992, null));
                    linearLayout4.addView(b8, k1f.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    urb urbVar = new urb(h3bVar2.getContext(), h3bVar2.H0);
                    srb b9 = urbVar.b(charSequence);
                    b9.setFilled(true);
                    dya dyaVar = (dya) b9.getChildAt(0);
                    dyaVar.setTextSize(1, 12.0f);
                    dyaVar.setGravity(17);
                    linearLayout4.addView(urbVar, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, h3bVar2.H0, h3bVar2.getContext());
                    alertDialog$Builder3.a.S = kh6.M0(2131749991, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(kh6.M0(2131752563, null), null);
                    final long j2 = j;
                    alertDialog$Builder3.j(y7b.T0(kh6.a0(null, null, 2131749993, Integer.valueOf((int) j))), new vd() { // from class: v0b
                        @Override // vd
                        public final void m(de deVar2, int i6) {
                            h3b h3bVar3 = h3b.this;
                            h3bVar3.getClass();
                            u11 h = deVar2.h(-1, true, true);
                            h.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(h3bVar3.a).sendRequest(tL_payments_sendStarsForm, new yj3(h3bVar3, h, deVar2, tL_starGiftUnique, j2, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error3 != null) {
                    h3bVar2.j().g0(tL_error3, false);
                    break;
                }
                break;
            case 7:
                s5b s5bVar = (s5b) this.c;
                List list = (List) this.e;
                pg2 pg2Var = (pg2) this.f;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) this.h;
                pj0 pj0Var = (pj0) this.b;
                Activity activity2 = (Activity) this.d;
                if (list.isEmpty()) {
                    bm.f3(new m4b(pg2Var, null == true ? 1 : 0));
                    break;
                } else {
                    xw8 xw8Var = (xw8) list.get(0);
                    if (xw8Var.a() == null) {
                        bm.f3(new m4b(pg2Var, b4));
                        break;
                    } else {
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(s5bVar.a).sendRequest(tL_payments_canPurchaseStore, new uo0(xw8Var, pj0Var, (zkc) pg2Var, activity2, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                        break;
                    }
                }
            case 8:
                s5b s5bVar2 = (s5b) this.c;
                boolean[] zArr = (boolean[]) this.d;
                pa7 pa7Var3 = (pa7) this.e;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) this.h;
                glc glcVar = (glc) this.b;
                zArr[0] = true;
                s5bVar2.Y(pa7Var3, inputInvoice, tL_payments_paymentFormStars, new j82(glcVar, b));
                break;
            case 9:
                s5b s5bVar3 = (s5b) this.c;
                Runnable runnable = (Runnable) this.d;
                pa7 pa7Var4 = (pa7) this.e;
                TLRPC.InputInvoice inputInvoice2 = (TLRPC.InputInvoice) this.f;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars2 = (TLRPC.TL_payments_paymentFormStars) this.h;
                glc glcVar2 = (glc) this.b;
                if (s5bVar3.e) {
                    s5bVar3.X(pa7Var4, inputInvoice2, tL_payments_paymentFormStars2, runnable, glcVar2);
                    break;
                } else {
                    s5b.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 10:
                s5b s5bVar4 = (s5b) this.c;
                TLObject tLObject5 = (TLObject) this.f;
                pa7 pa7Var5 = (pa7) this.d;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) this.e;
                wj1 wj1Var = (wj1) this.h;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                if (tLObject5 instanceof TLRPC.TL_payments_paymentFormStars) {
                    s5bVar4.X(pa7Var5, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject5, wj1Var, null);
                } else {
                    s5b.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                wj1Var.run();
                break;
            case 11:
                i5b i5bVar = (i5b) this.c;
                TLObject tLObject6 = (TLObject) this.f;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                j5b j5bVar = (j5b) this.e;
                glc glcVar3 = (glc) this.h;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                long j3 = i5bVar.b;
                int i6 = i5bVar.a;
                HashMap hashMap4 = i5bVar.h;
                ArrayList arrayList5 = i5bVar.e;
                i5bVar.k = false;
                if (tLObject6 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject6;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i7 = tL_starGiftCollection2.collection_id;
                    j5bVar.d = i7;
                    hashMap4.put(Integer.valueOf(i7), j5bVar);
                    i5bVar.j();
                    dv7.f(i6).k(dv7.K3, Long.valueOf(j3), i5bVar);
                    glcVar3.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                        m41.b0(S).g0(tL_error5, false);
                    }
                    arrayList5.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    i5bVar.j();
                    dv7.f(i6).k(dv7.K3, Long.valueOf(j3), i5bVar);
                    break;
                }
                break;
            case 12:
                fdb fdbVar = (fdb) this.c;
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
                    fdbVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), bm.M(4.0f), 0, 0);
                if (b4 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 13:
                keb kebVar = (keb) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                ArrayList arrayList8 = (ArrayList) this.f;
                ArrayList arrayList9 = (ArrayList) this.h;
                HashSet hashSet = (HashSet) this.b;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) kebVar.e);
                sb.append("{");
                sb.append(kebVar.d);
                sb.append("} preloadCache {");
                sb.append(reb.k0(arrayList6));
                op9.s("}", sb);
                ArrayList arrayList10 = kebVar.g;
                arrayList10.clear();
                arrayList10.addAll(arrayList7);
                kebVar.t = false;
                int i8 = kebVar.c;
                xi7.s1(i8).k4(arrayList8, true);
                xi7.s1(i8).d4(arrayList9, true);
                if (kebVar.v) {
                    kebVar.v = false;
                    kebVar.y = null;
                    kebVar.j();
                    break;
                } else {
                    kebVar.m.addAll(hashSet);
                    kebVar.k.clear();
                    for (int i9 = 0; i9 < arrayList6.size(); i9++) {
                        kebVar.t((pa7) arrayList6.get(i9), true);
                    }
                    kebVar.d(false);
                    jeb jebVar = kebVar.y;
                    if (jebVar != null) {
                        jebVar.a(0);
                        kebVar.y = null;
                    }
                    dv7.f(i8).k(dv7.C5, kebVar);
                    break;
                }
            case 14:
                ((VideoSource) this.c).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.d, (Integer) this.e, (VideoSource.AspectRatio) this.f, (Integer) this.h, (Integer) this.b);
                break;
            case 15:
                ((WalletEngine2) this.c).lambda$prepareTonConnectTransferPair$8((byte[]) this.h, (la5) this.d, (String) this.e, (la5) this.f, (zkc) this.b);
                break;
            case 16:
                ((WalletEngine2) this.c).lambda$prepareSendNFT$29((String) this.d, (String) this.e, (String) this.f, (byte[]) this.h, (zkc) this.b);
                break;
            default:
                int[] iArr2 = (int[]) this.c;
                TLObject tLObject8 = (TLObject) this.f;
                xi7 xi7Var = (xi7) this.d;
                TLRPC.User[] userArr = (TLRPC.User[]) this.e;
                y5d y5dVar = (y5d) this.h;
                x62 x62Var = (x62) this.b;
                iArr2[0] = 0;
                if (tLObject8 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject8;
                    xi7Var.k4(tL_contacts_resolvedPeer.users, false);
                    xi7Var.d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = xi7Var.X1(Long.valueOf(gi3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        y5dVar.run();
                        break;
                    }
                }
                x62Var.a(null);
                break;
        }
    }

    public /* synthetic */ q5a(s5b s5bVar, List list, pg2 pg2Var, TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway, pj0 pj0Var, Activity activity) {
        this.a = (byte) 7;
        this.c = s5bVar;
        this.e = list;
        this.f = pg2Var;
        this.h = tL_inputStorePaymentStarsGiveaway;
        this.b = pj0Var;
        this.d = activity;
    }

    public /* synthetic */ q5a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = obj6;
    }

    public /* synthetic */ q5a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.f = tLObject;
        this.d = obj2;
        this.e = obj3;
        this.h = obj4;
        this.b = obj5;
    }

    public /* synthetic */ q5a(aaa aaaVar, TLRPC.TL_error tL_error, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TLRPC.User user, TwoStepVerificationActivity twoStepVerificationActivity, TLRPC.TL_channels_editCreator tL_channels_editCreator) {
        this.a = (byte) 1;
        this.c = aaaVar;
        this.d = tL_error;
        this.e = tL_inputCheckPasswordSRP;
        this.b = user;
        this.f = twoStepVerificationActivity;
        this.h = tL_channels_editCreator;
    }
}
