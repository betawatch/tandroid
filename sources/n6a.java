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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ n6a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        TLRPC.DisallowedGiftsSettings disallowedGiftsSettings;
        e S;
        String str;
        byte b = this.a;
        byte b2 = 5;
        TLRPC.PhotoSize photoSize = null;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        Object obj6 = this.b;
        byte b3 = 1;
        switch (b) {
            case 0:
                final x6a x6aVar = (x6a) obj6;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) obj;
                if (tL_error != null) {
                    if (x6aVar.a2 != null) {
                        byte b4 = 3;
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x6aVar.a2);
                                String M0 = ue6.M0(ae2.V(x6aVar.O1) ? 2131751279 : 2131751272, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = gl.T2(ue6.a0(null, null, 2131751249, x6aVar.O1.title, rgc.k(user, true)));
                                alertDialog$Builder.j(ue6.M0(2131751253, null), new u1a(x6aVar, user, b4));
                                String M02 = ue6.M0(2131752562, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M02, new ed() { // from class: o6a
                                    @Override // ed
                                    public final void r(hd hdVar2, int i2) {
                                        byte b5 = objArr;
                                        x6a x6aVar2 = x6aVar;
                                        switch (b5) {
                                            case 0:
                                                x6aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    x6aVar2.dismiss();
                                                    S2.presentFragment(new ucc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                x6aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                x6aVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(x6aVar.a).sendRequest(new TL_account.getPassword(), new es8(x6aVar, twoStepVerificationActivity, user, (byte) 7), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (x6aVar.a2 != null && !dgc.h(k5.a(x6aVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new o76(5, x6aVar.a, null, x6aVar.a2, S2);
                                        break;
                                    }
                                } else {
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        x6aVar.dismiss();
                                        S3.presentFragment(new h2c(1));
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
                                    ij.e0(tL_error, S4, ae2.V(x6aVar.O1), ae2.Y(x6aVar.O1), tL_channels_editCreator);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.t0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(x6aVar.a2);
                            alertDialog$Builder2.a.S = ue6.M0(2131751254, null);
                            LinearLayout linearLayout = new LinearLayout(x6aVar.a2);
                            linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(x6aVar.a2);
                            int i2 = etb.j5;
                            cub.X(textView, i2, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((ue6.a0 ? 5 : 3) | 48);
                            if (ae2.V(x6aVar.O1)) {
                                nm9.q(null, null, 2131751240, new Object[]{rgc.k(user, true)}, textView);
                            } else {
                                nm9.q(null, null, 2131751258, new Object[]{rgc.k(user, true)}, textView);
                            }
                            linearLayout.addView(textView, vxe.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(x6aVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, vxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(x6aVar.a2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(ue6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), ue6.a0 ? 0 : gl.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            cub.s(imageView, i2, null, mode);
                            TextView textView2 = new TextView(x6aVar.a2);
                            cub.X(textView2, i2, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((ue6.a0 ? 5 : 3) | 48);
                            textView2.setText(gl.T2(ue6.M0(2131751257, null)));
                            if (ue6.a0) {
                                linearLayout2.addView(textView2, vxe.o(-1, -2));
                                linearLayout2.addView(imageView, vxe.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, vxe.o(-2, -2));
                                linearLayout2.addView(textView2, vxe.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(x6aVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, vxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(x6aVar.a2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(ue6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), ue6.a0 ? 0 : gl.M(11.0f), 0);
                            cub.s(imageView2, i2, null, mode);
                            TextView textView3 = new TextView(x6aVar.a2);
                            cub.X(textView3, i2, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((ue6.a0 ? 5 : 3) | 48);
                            textView3.setText(gl.T2(ue6.M0(2131751256, null)));
                            if (ue6.a0) {
                                linearLayout3.addView(textView3, vxe.o(-1, -2));
                                i = 5;
                                linearLayout3.addView(imageView2, vxe.r(-2, -2, 5));
                            } else {
                                i = 5;
                                linearLayout3.addView(imageView2, vxe.o(-2, -2));
                                linearLayout3.addView(textView3, vxe.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b5 = 1;
                                alertDialog$Builder2.j(ue6.M0(2131751248, null), new ed() { // from class: o6a
                                    @Override // ed
                                    public final void r(hd hdVar2, int i22) {
                                        byte b52 = b5;
                                        x6a x6aVar2 = x6aVar;
                                        switch (b52) {
                                            case 0:
                                                x6aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    x6aVar2.dismiss();
                                                    S22.presentFragment(new ucc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                x6aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                x6aVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b6 = 2;
                                alertDialog$Builder2.g(ue6.M0(2131752562, null), new ed() { // from class: o6a
                                    @Override // ed
                                    public final void r(hd hdVar2, int i22) {
                                        byte b52 = b6;
                                        x6a x6aVar2 = x6aVar;
                                        switch (b52) {
                                            case 0:
                                                x6aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    x6aVar2.dismiss();
                                                    S22.presentFragment(new ucc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                x6aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                x6aVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(x6aVar.a2);
                                cub.X(textView4, i2, null);
                                textView4.setTextSize(1, 16.0f);
                                nm9.p(textView4, (ue6.a0 ? i : 3) | 48, null, 2131751255);
                                linearLayout.addView(textView4, vxe.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b7 = 3;
                                alertDialog$Builder2.g(ue6.M0(2131747545, null), new ed() { // from class: o6a
                                    @Override // ed
                                    public final void r(hd hdVar2, int i22) {
                                        byte b52 = b7;
                                        x6a x6aVar2 = x6aVar;
                                        switch (b52) {
                                            case 0:
                                                x6aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    x6aVar2.dismiss();
                                                    S22.presentFragment(new ucc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                x6aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                x6aVar2.Y1.setLoading(false);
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
                    yd ydVar = x6aVar.Q1;
                    if (ydVar != null) {
                        ydVar.run();
                    }
                    x6aVar.dismiss();
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 1:
                oca ocaVar = (oca) obj6;
                String str2 = (String) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                f9b f9bVar = (f9b) obj;
                jca jcaVar = new jca(ocaVar);
                jcaVar.f = (String) obj5;
                jcaVar.e = str2;
                jcaVar.g = (String) obj3;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    hca hcaVar = (hca) arrayList.get(i3);
                    File file = new File(hcaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            jcaVar.h += length;
                            jcaVar.d.add(hcaVar);
                            jcaVar.a.put(hcaVar.a, hcaVar);
                            hashMap.put(hcaVar.a, jcaVar);
                        }
                    }
                    if (i3 == 0) {
                        gl.d3(new n0a(f9bVar, (byte) 19));
                        break;
                    }
                }
                gl.d3(new jt7(ocaVar, jcaVar, hashMap, str2, f9bVar, (byte) 22));
                break;
            case 2:
                oca ocaVar2 = (oca) obj6;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) obj5;
                z77 z77Var = (z77) obj4;
                File file2 = (File) obj3;
                aca acaVar = (aca) obj2;
                String str3 = (String) obj;
                if (tL_photo != null) {
                    TLRPC.Message message = z77Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(z77Var.k);
                    ocaVar2.getMessagesStorage().k1(arrayList2, false, true, false, 0, false, z77Var.r1 ? 1 : 0, 0L);
                    ocaVar2.getNotificationCenter().k(49, z77Var.k);
                    acaVar.g = (TLRPC.PhotoSize) m00.g(1, tL_photo.sizes);
                    acaVar.h = tL_photo;
                    acaVar.l = null;
                    if (acaVar.e == 4) {
                        acaVar.p = true;
                        ocaVar2.L(acaVar, acaVar.x.indexOf(z77Var));
                        break;
                    } else {
                        ocaVar2.L(acaVar, -1);
                        break;
                    }
                } else {
                    if (r11.a) {
                        StringBuilder p = zo8.p("can't load image ", str3, " to file ");
                        p.append(file2.toString());
                        zd4.d(p.toString());
                    }
                    acaVar.c();
                    break;
                }
            case 3:
                oca ocaVar3 = (oca) obj6;
                TLObject tLObject = (TLObject) obj5;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) obj4;
                aca acaVar2 = (aca) obj3;
                String str4 = (String) obj2;
                z77 z77Var2 = (z77) obj;
                if (tLObject instanceof TLRPC.TL_messageMediaPhoto) {
                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject).photo;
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
                    acaVar2.j = null;
                    acaVar2.i = null;
                    HashMap hashMap2 = acaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str4 + "_ct");
                    }
                    int indexOf = acaVar2.x.indexOf(z77Var2);
                    ArrayList arrayList3 = acaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) acaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = acaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str4 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) acaVar2.E.get(str4 + "_t");
                        }
                    }
                    acaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        acaVar2.p = true;
                        ocaVar3.L(acaVar2, indexOf);
                        break;
                    } else {
                        ocaVar3.s0(acaVar2, false);
                        break;
                    }
                } else {
                    acaVar2.c();
                    break;
                }
            case 4:
                final xza xzaVar = (xza) obj6;
                TLObject tLObject2 = (TLObject) obj4;
                final CharSequence charSequence = (CharSequence) obj3;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                xzaVar.getClass();
                if (tLObject2 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                    ArrayList<TLRPC.TL_labeledPrice> arrayList4 = paymentForm.invoice.prices;
                    int size2 = arrayList4.size();
                    int i4 = 0;
                    final long j = 0;
                    while (i4 < size2) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList4.get(i4);
                        i4++;
                        j += tL_labeledPrice.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(xzaVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(gl.M(23.0f), 0, gl.M(23.0f), 0);
                    TextView b8 = v5f.b(xzaVar.getContext(), 16.0f, etb.j5, false, null);
                    b8.setText(ue6.M0(2131749991, null));
                    linearLayout4.addView(b8, vxe.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    lob lobVar = new lob(xzaVar.getContext(), xzaVar.H0);
                    job b9 = lobVar.b(charSequence);
                    b9.setFilled(true);
                    sua suaVar = (sua) b9.getChildAt(0);
                    suaVar.setTextSize(1, 12.0f);
                    suaVar.setGravity(17);
                    linearLayout4.addView(lobVar, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, xzaVar.H0, xzaVar.getContext());
                    alertDialog$Builder3.a.S = ue6.M0(2131749990, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(ue6.M0(2131752562, null), null);
                    alertDialog$Builder3.j(m4b.T0(ue6.a0(null, null, 2131749992, Integer.valueOf((int) j))), new ed() { // from class: lxa
                        @Override // ed
                        public final void r(hd hdVar2, int i5) {
                            xza xzaVar2 = xza.this;
                            xzaVar2.getClass();
                            x01 g = hdVar2.g(-1, true, true);
                            g.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(xzaVar2.a).sendRequest(tL_payments_sendStarsForm, new vi3(xzaVar2, g, hdVar2, tL_starGiftUnique, j, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    xzaVar.j().g0(tL_error2, false);
                    break;
                }
                break;
            case 5:
                xza xzaVar2 = (xza) obj6;
                TLObject tLObject3 = (TLObject) obj4;
                pz4[] pz4VarArr = (pz4[]) obj3;
                Long l = (Long) obj2;
                sr9 sr9Var = (sr9) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj5;
                if (tLObject3 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject3;
                    fg7.s1(xzaVar2.a).j4(tL_users_userFull.users, false);
                    fg7.s1(xzaVar2.a).c4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        m00.v(ue6.a0(null, null, 2131743384, bh3.s(l.longValue())), new p31(pz4VarArr[0].c, xzaVar2.H0), R.raw.error, 36);
                        break;
                    } else {
                        sr9Var.run();
                        break;
                    }
                } else {
                    h31 Z = xzaVar2.j().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 6:
                j2b j2bVar = (j2b) obj6;
                List list = (List) obj5;
                tf2 tf2Var = (tf2) obj4;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj3;
                ri0 ri0Var = (ri0) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    gl.d3(new c1b(tf2Var, null == true ? 1 : 0));
                    break;
                } else {
                    pt8 pt8Var = (pt8) list.get(0);
                    if (pt8Var.a() == null) {
                        gl.d3(new c1b(tf2Var, b3));
                        break;
                    } else {
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(j2bVar.a).sendRequest(tL_payments_canPurchaseStore, new xn0(pt8Var, ri0Var, (ohc) tf2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                        break;
                    }
                }
            case 7:
                ((boolean[]) obj5)[0] = true;
                ((j2b) obj6).Y((z77) obj4, (TLRPC.InputInvoice) obj3, (TLRPC.TL_payments_paymentFormStars) obj2, new n72((vhc) obj, b2));
                break;
            case 8:
                j2b j2bVar2 = (j2b) obj6;
                Runnable runnable = (Runnable) obj5;
                z77 z77Var3 = (z77) obj4;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj3;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) obj2;
                vhc vhcVar = (vhc) obj;
                if (j2bVar2.e) {
                    j2bVar2.X(z77Var3, inputInvoice, tL_payments_paymentFormStars, runnable, vhcVar);
                    break;
                } else {
                    j2b.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 9:
                j2b j2bVar3 = (j2b) obj6;
                TLObject tLObject4 = (TLObject) obj4;
                z77 z77Var4 = (z77) obj3;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) obj2;
                no1 no1Var = (no1) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                if (tLObject4 instanceof TLRPC.TL_payments_paymentFormStars) {
                    j2bVar3.X(z77Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject4, no1Var, null);
                } else {
                    j2b.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                no1Var.run();
                break;
            case 10:
                z1b z1bVar = (z1b) obj6;
                TLObject tLObject5 = (TLObject) obj4;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                a2b a2bVar = (a2b) obj2;
                vhc vhcVar2 = (vhc) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj5;
                long j2 = z1bVar.b;
                int i5 = z1bVar.a;
                HashMap hashMap4 = z1bVar.h;
                ArrayList arrayList5 = z1bVar.e;
                z1bVar.k = false;
                if (tLObject5 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject5;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i6 = tL_starGiftCollection2.collection_id;
                    a2bVar.d = i6;
                    hashMap4.put(Integer.valueOf(i6), a2bVar);
                    z1bVar.j();
                    or7.f(i5).k(or7.I3, Long.valueOf(j2), z1bVar);
                    vhcVar2.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                        p31.b0(S).g0(tL_error5, false);
                    }
                    arrayList5.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    z1bVar.j();
                    or7.f(i5).k(or7.I3, Long.valueOf(j2), z1bVar);
                    break;
                }
                break;
            case 11:
                u9b u9bVar = (u9b) obj6;
                TLObject tLObject6 = (TLObject) obj5;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) obj4;
                TextView textView5 = (TextView) obj3;
                TextView textView6 = (TextView) obj2;
                int[] iArr = (int[]) obj;
                if (!(tLObject6 instanceof TLRPC.TL_stickers_suggestedShortName) || (str = ((TLRPC.TL_stickers_suggestedShortName) tLObject6).short_name) == null) {
                    b3 = 0;
                } else {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    u9bVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), gl.M(4.0f), 0, 0);
                if (b3 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 12:
                xab xabVar = (xab) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                HashSet hashSet = (HashSet) obj;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) xabVar.e);
                sb.append("{");
                sb.append(xabVar.d);
                sb.append("} preloadCache {");
                sb.append(ebb.k0(arrayList6));
                nm9.r("}", sb);
                ArrayList arrayList7 = xabVar.g;
                arrayList7.clear();
                arrayList7.addAll((ArrayList) obj4);
                xabVar.t = false;
                int i7 = xabVar.c;
                fg7.s1(i7).j4((ArrayList) obj3, true);
                fg7.s1(i7).c4((ArrayList) obj2, true);
                if (xabVar.v) {
                    xabVar.v = false;
                    xabVar.y = null;
                    xabVar.j();
                    break;
                } else {
                    xabVar.m.addAll(hashSet);
                    xabVar.k.clear();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        xabVar.t((z77) arrayList6.get(i8), true);
                    }
                    xabVar.d(false);
                    wab wabVar = xabVar.y;
                    if (wabVar != null) {
                        wabVar.a(0);
                        xabVar.y = null;
                    }
                    or7.f(i7).k(or7.A5, xabVar);
                    break;
                }
            case 13:
                ((VideoSource) obj6).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) obj5, (Integer) obj4, (VideoSource.AspectRatio) obj3, (Integer) obj2, (Integer) obj);
                break;
            case 14:
                ((WalletEngine2) obj6).lambda$prepareTonConnectTransferPair$8((byte[]) obj5, (w75) obj4, (String) obj3, (w75) obj2, (ohc) obj);
                break;
            case 15:
                ((WalletEngine2) obj6).lambda$prepareSendNFT$29((String) obj5, (String) obj4, (String) obj3, (byte[]) obj2, (ohc) obj);
                break;
            default:
                TLObject tLObject7 = (TLObject) obj5;
                fg7 fg7Var = (fg7) obj4;
                TLRPC.User[] userArr = (TLRPC.User[]) obj3;
                i2d i2dVar = (i2d) obj2;
                b62 b62Var = (b62) obj;
                ((int[]) obj6)[0] = 0;
                if (tLObject7 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject7;
                    fg7Var.j4(tL_contacts_resolvedPeer.users, false);
                    fg7Var.c4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = fg7Var.X1(Long.valueOf(bh3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        i2dVar.run();
                        break;
                    }
                }
                b62Var.a(null);
                break;
        }
    }

    public /* synthetic */ n6a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
        this.c = tL_error;
    }
}
