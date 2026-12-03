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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class d7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ d7a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
                final n7a n7aVar = (n7a) obj6;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) obj;
                if (tL_error != null) {
                    if (n7aVar.a2 != null) {
                        byte b4 = 3;
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (tL_inputCheckPasswordSRP == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(n7aVar.a2);
                                String M0 = pf6.M0(ne2.V(n7aVar.O1) ? 2131751279 : 2131751272, null);
                                pd pdVar = alertDialog$Builder.a;
                                pdVar.S = M0;
                                pdVar.U = ol.T2(pf6.a0(null, null, 2131751249, n7aVar.O1.title, mhc.k(user, true)));
                                alertDialog$Builder.j(pf6.M0(2131751253, null), new k2a(n7aVar, user, b4));
                                String M02 = pf6.M0(2131752562, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M02, new md() { // from class: e7a
                                    @Override // md
                                    public final void n(pd pdVar2, int i2) {
                                        byte b5 = objArr;
                                        n7a n7aVar2 = n7aVar;
                                        switch (b5) {
                                            case 0:
                                                n7aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S2 = LaunchActivity.S();
                                                if (S2 != null) {
                                                    n7aVar2.dismiss();
                                                    S2.presentFragment(new pdc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                n7aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                n7aVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(n7aVar.a).sendRequest(new TL_account.getPassword(), new ts8(n7aVar, twoStepVerificationActivity, user, (byte) 7), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (n7aVar.a2 != null && !ygc.h(k5.a(n7aVar.a).a).p()) {
                                    e S2 = LaunchActivity.S();
                                    if (S2 != null) {
                                        new j86(5, n7aVar.a, null, n7aVar.a2, S2);
                                        break;
                                    }
                                } else {
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        n7aVar.dismiss();
                                        S3.presentFragment(new a3c(1));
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
                                    qj.e0(tL_error, S4, ne2.V(n7aVar.O1), ne2.Y(n7aVar.O1), tL_channels_editCreator);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.t0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(n7aVar.a2);
                            alertDialog$Builder2.a.S = pf6.M0(2131751254, null);
                            LinearLayout linearLayout = new LinearLayout(n7aVar.a2);
                            linearLayout.setPadding(ol.M(24.0f), ol.M(2.0f), ol.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(n7aVar.a2);
                            int i2 = xtb.j5;
                            vub.X(textView, i2, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((pf6.a0 ? 5 : 3) | 48);
                            if (ne2.V(n7aVar.O1)) {
                                dn9.r(null, null, 2131751240, new Object[]{mhc.k(user, true)}, textView);
                            } else {
                                dn9.r(null, null, 2131751258, new Object[]{mhc.k(user, true)}, textView);
                            }
                            linearLayout.addView(textView, tye.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(n7aVar.a2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, tye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(n7aVar.a2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(pf6.a0 ? ol.M(11.0f) : 0, ol.M(9.0f), pf6.a0 ? 0 : ol.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            vub.s(imageView, i2, null, mode);
                            TextView textView2 = new TextView(n7aVar.a2);
                            vub.X(textView2, i2, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((pf6.a0 ? 5 : 3) | 48);
                            textView2.setText(ol.T2(pf6.M0(2131751257, null)));
                            if (pf6.a0) {
                                linearLayout2.addView(textView2, tye.o(-1, -2));
                                linearLayout2.addView(imageView, tye.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, tye.o(-2, -2));
                                linearLayout2.addView(textView2, tye.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(n7aVar.a2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, tye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(n7aVar.a2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(pf6.a0 ? ol.M(11.0f) : 0, ol.M(9.0f), pf6.a0 ? 0 : ol.M(11.0f), 0);
                            vub.s(imageView2, i2, null, mode);
                            TextView textView3 = new TextView(n7aVar.a2);
                            vub.X(textView3, i2, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((pf6.a0 ? 5 : 3) | 48);
                            textView3.setText(ol.T2(pf6.M0(2131751256, null)));
                            if (pf6.a0) {
                                linearLayout3.addView(textView3, tye.o(-1, -2));
                                i = 5;
                                linearLayout3.addView(imageView2, tye.r(-2, -2, 5));
                            } else {
                                i = 5;
                                linearLayout3.addView(imageView2, tye.o(-2, -2));
                                linearLayout3.addView(textView3, tye.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b5 = 1;
                                alertDialog$Builder2.j(pf6.M0(2131751248, null), new md() { // from class: e7a
                                    @Override // md
                                    public final void n(pd pdVar2, int i22) {
                                        byte b52 = b5;
                                        n7a n7aVar2 = n7aVar;
                                        switch (b52) {
                                            case 0:
                                                n7aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    n7aVar2.dismiss();
                                                    S22.presentFragment(new pdc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                n7aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                n7aVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b6 = 2;
                                alertDialog$Builder2.g(pf6.M0(2131752562, null), new md() { // from class: e7a
                                    @Override // md
                                    public final void n(pd pdVar2, int i22) {
                                        byte b52 = b6;
                                        n7a n7aVar2 = n7aVar;
                                        switch (b52) {
                                            case 0:
                                                n7aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    n7aVar2.dismiss();
                                                    S22.presentFragment(new pdc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                n7aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                n7aVar2.Y1.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(n7aVar.a2);
                                vub.X(textView4, i2, null);
                                textView4.setTextSize(1, 16.0f);
                                dn9.q(textView4, (pf6.a0 ? i : 3) | 48, null, 2131751255);
                                linearLayout.addView(textView4, tye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b7 = 3;
                                alertDialog$Builder2.g(pf6.M0(2131747545, null), new md() { // from class: e7a
                                    @Override // md
                                    public final void n(pd pdVar2, int i22) {
                                        byte b52 = b7;
                                        n7a n7aVar2 = n7aVar;
                                        switch (b52) {
                                            case 0:
                                                n7aVar2.Y1.setLoading(false);
                                                break;
                                            case 1:
                                                e S22 = LaunchActivity.S();
                                                if (S22 != null) {
                                                    n7aVar2.dismiss();
                                                    S22.presentFragment(new pdc(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                n7aVar2.Y1.setLoading(false);
                                                break;
                                            default:
                                                n7aVar2.Y1.setLoading(false);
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
                    ge geVar = n7aVar.Q1;
                    if (geVar != null) {
                        geVar.run();
                    }
                    n7aVar.dismiss();
                    twoStepVerificationActivity.t0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 1:
                dda ddaVar = (dda) obj6;
                String str2 = (String) obj4;
                ArrayList arrayList = (ArrayList) obj2;
                y9b y9bVar = (y9b) obj;
                yca ycaVar = new yca(ddaVar);
                ycaVar.f = (String) obj5;
                ycaVar.e = str2;
                ycaVar.g = (String) obj3;
                HashMap hashMap = new HashMap();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    wca wcaVar = (wca) arrayList.get(i3);
                    File file = new File(wcaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            ycaVar.h += length;
                            ycaVar.d.add(wcaVar);
                            ycaVar.a.put(wcaVar.a, wcaVar);
                            hashMap.put(wcaVar.a, ycaVar);
                        }
                    }
                    if (i3 == 0) {
                        ol.d3(new f1a(y9bVar, (byte) 18));
                        break;
                    }
                }
                ol.d3(new zt7(ddaVar, ycaVar, hashMap, str2, y9bVar, (byte) 22));
                break;
            case 2:
                dda ddaVar2 = (dda) obj6;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) obj5;
                t87 t87Var = (t87) obj4;
                File file2 = (File) obj3;
                pca pcaVar = (pca) obj2;
                String str3 = (String) obj;
                if (tL_photo != null) {
                    TLRPC.Message message = t87Var.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(t87Var.k);
                    ddaVar2.getMessagesStorage().k1(arrayList2, false, true, false, 0, false, t87Var.r1 ? 1 : 0, 0L);
                    ddaVar2.getNotificationCenter().k(49, t87Var.k);
                    pcaVar.g = (TLRPC.PhotoSize) z00.g(1, tL_photo.sizes);
                    pcaVar.h = tL_photo;
                    pcaVar.l = null;
                    if (pcaVar.e == 4) {
                        pcaVar.p = true;
                        ddaVar2.L(pcaVar, pcaVar.x.indexOf(t87Var));
                        break;
                    } else {
                        ddaVar2.L(pcaVar, -1);
                        break;
                    }
                } else {
                    if (d21.a) {
                        StringBuilder p = op8.p("can't load image ", str3, " to file ");
                        p.append(file2.toString());
                        ve4.d(p.toString());
                    }
                    pcaVar.c();
                    break;
                }
            case 3:
                dda ddaVar3 = (dda) obj6;
                TLObject tLObject = (TLObject) obj5;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) obj4;
                pca pcaVar2 = (pca) obj3;
                String str4 = (String) obj2;
                t87 t87Var2 = (t87) obj;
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
                    pcaVar2.j = null;
                    pcaVar2.i = null;
                    HashMap hashMap2 = pcaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str4 + "_ct");
                    }
                    int indexOf = pcaVar2.x.indexOf(t87Var2);
                    ArrayList arrayList3 = pcaVar2.A;
                    if (arrayList3 != null && indexOf >= 0 && indexOf < arrayList3.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) pcaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = tL_inputPhoto;
                        }
                    }
                    HashMap hashMap3 = pcaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str4 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) pcaVar2.E.get(str4 + "_t");
                        }
                    }
                    pcaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        pcaVar2.p = true;
                        ddaVar3.L(pcaVar2, indexOf);
                        break;
                    } else {
                        ddaVar3.s0(pcaVar2, false);
                        break;
                    }
                } else {
                    pcaVar2.c();
                    break;
                }
            case 4:
                final q0b q0bVar = (q0b) obj6;
                TLObject tLObject2 = (TLObject) obj4;
                final CharSequence charSequence = (CharSequence) obj3;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj2;
                final TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = (TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj5;
                q0bVar.getClass();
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
                    LinearLayout linearLayout4 = new LinearLayout(q0bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(ol.M(23.0f), 0, ol.M(23.0f), 0);
                    TextView b8 = u6f.b(q0bVar.getContext(), 16.0f, xtb.j5, false, null);
                    b8.setText(pf6.M0(2131749991, null));
                    linearLayout4.addView(b8, tye.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    epb epbVar = new epb(q0bVar.getContext(), q0bVar.H0);
                    cpb b9 = epbVar.b(charSequence);
                    b9.setFilled(true);
                    lva lvaVar = (lva) b9.getChildAt(0);
                    lvaVar.setTextSize(1, 12.0f);
                    lvaVar.setGravity(17);
                    linearLayout4.addView(epbVar, tye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, q0bVar.H0, q0bVar.getContext());
                    alertDialog$Builder3.a.S = pf6.M0(2131749990, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(pf6.M0(2131752562, null), null);
                    alertDialog$Builder3.j(f5b.T0(pf6.a0(null, null, 2131749992, Integer.valueOf((int) j))), new md() { // from class: eya
                        @Override // md
                        public final void n(pd pdVar2, int i5) {
                            q0b q0bVar2 = q0b.this;
                            q0bVar2.getClass();
                            j11 g = pdVar2.g(-1, true, true);
                            g.d();
                            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
                            tL_payments_sendStarsForm.form_id = paymentForm.form_id;
                            tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
                            ConnectionsManager.getInstance(q0bVar2.a).sendRequest(tL_payments_sendStarsForm, new oj3(q0bVar2, g, pdVar2, tL_starGiftUnique, j, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    q0bVar.j().g0(tL_error2, false);
                    break;
                }
                break;
            case 5:
                q0b q0bVar2 = (q0b) obj6;
                TLObject tLObject3 = (TLObject) obj4;
                k05[] k05VarArr = (k05[]) obj3;
                Long l = (Long) obj2;
                is9 is9Var = (is9) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj5;
                if (tLObject3 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject3;
                    zg7.s1(q0bVar2.a).i4(tL_users_userFull.users, false);
                    zg7.s1(q0bVar2.a).b4(tL_users_userFull.chats, false);
                    TLRPC.UserFull userFull = tL_users_userFull.full_user;
                    if (userFull != null && (disallowedGiftsSettings = userFull.disallowed_stargifts) != null && disallowedGiftsSettings.disallow_unique_stargifts) {
                        z00.v(pf6.a0(null, null, 2131743383, uh3.s(l.longValue())), new b41(k05VarArr[0].c, q0bVar2.H0), R.raw.error, 36);
                        break;
                    } else {
                        is9Var.run();
                        break;
                    }
                } else {
                    t31 Z = q0bVar2.j().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 6:
                c3b c3bVar = (c3b) obj6;
                List list = (List) obj5;
                gg2 gg2Var = (gg2) obj4;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj3;
                ej0 ej0Var = (ej0) obj2;
                Activity activity = (Activity) obj;
                if (list.isEmpty()) {
                    ol.d3(new v1b(gg2Var, null == true ? 1 : 0));
                    break;
                } else {
                    gu8 gu8Var = (gu8) list.get(0);
                    if (gu8Var.a() == null) {
                        ol.d3(new v1b(gg2Var, b3));
                        break;
                    } else {
                        TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = new TLRPC.TL_payments_canPurchaseStore();
                        tL_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGiveaway;
                        ConnectionsManager.getInstance(c3bVar.a).sendRequest(tL_payments_canPurchaseStore, new jo0(gu8Var, ej0Var, (jic) gg2Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGiveaway, list, (byte) 5));
                        break;
                    }
                }
            case 7:
                ((boolean[]) obj5)[0] = true;
                ((c3b) obj6).Y((t87) obj4, (TLRPC.InputInvoice) obj3, (TLRPC.TL_payments_paymentFormStars) obj2, new a82((qic) obj, b2));
                break;
            case 8:
                c3b c3bVar2 = (c3b) obj6;
                Runnable runnable = (Runnable) obj5;
                t87 t87Var3 = (t87) obj4;
                TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) obj3;
                TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = (TLRPC.TL_payments_paymentFormStars) obj2;
                qic qicVar = (qic) obj;
                if (c3bVar2.e) {
                    c3bVar2.X(t87Var3, inputInvoice, tL_payments_paymentFormStars, runnable, qicVar);
                    break;
                } else {
                    c3b.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 9:
                c3b c3bVar3 = (c3b) obj6;
                TLObject tLObject4 = (TLObject) obj4;
                t87 t87Var4 = (t87) obj3;
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = (TLRPC.TL_inputInvoiceMessage) obj2;
                ap1 ap1Var = (ap1) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj5;
                if (tLObject4 instanceof TLRPC.TL_payments_paymentFormStars) {
                    c3bVar3.X(t87Var4, tL_inputInvoiceMessage, (TLRPC.TL_payments_paymentFormStars) tLObject4, ap1Var, null);
                } else {
                    c3b.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                ap1Var.run();
                break;
            case 10:
                s2b s2bVar = (s2b) obj6;
                TLObject tLObject5 = (TLObject) obj4;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj3;
                t2b t2bVar = (t2b) obj2;
                qic qicVar2 = (qic) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj5;
                long j2 = s2bVar.b;
                int i5 = s2bVar.a;
                HashMap hashMap4 = s2bVar.h;
                ArrayList arrayList5 = s2bVar.e;
                s2bVar.k = false;
                if (tLObject5 instanceof TL_stars.TL_starGiftCollection) {
                    TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) tLObject5;
                    arrayList5.remove(tL_starGiftCollection);
                    arrayList5.add(tL_starGiftCollection2);
                    hashMap4.remove(-1);
                    int i6 = tL_starGiftCollection2.collection_id;
                    t2bVar.d = i6;
                    hashMap4.put(Integer.valueOf(i6), t2bVar);
                    s2bVar.j();
                    es7.f(i5).k(es7.I3, Long.valueOf(j2), s2bVar);
                    qicVar2.a(tL_starGiftCollection2);
                    break;
                } else {
                    if (tL_error5 != null && (S = LaunchActivity.S()) != null) {
                        b41.b0(S).g0(tL_error5, false);
                    }
                    arrayList5.remove(tL_starGiftCollection);
                    hashMap4.remove(-1);
                    s2bVar.j();
                    es7.f(i5).k(es7.I3, Long.valueOf(j2), s2bVar);
                    break;
                }
                break;
            case 11:
                nab nabVar = (nab) obj6;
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
                    nabVar.z0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), ol.M(4.0f), 0, 0);
                if (b3 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 12:
                qbb qbbVar = (qbb) obj6;
                ArrayList arrayList6 = (ArrayList) obj5;
                HashSet hashSet = (HashSet) obj;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) qbbVar.e);
                sb.append("{");
                sb.append(qbbVar.d);
                sb.append("} preloadCache {");
                sb.append(xbb.k0(arrayList6));
                dn9.s("}", sb);
                ArrayList arrayList7 = qbbVar.g;
                arrayList7.clear();
                arrayList7.addAll((ArrayList) obj4);
                qbbVar.t = false;
                int i7 = qbbVar.c;
                zg7.s1(i7).i4((ArrayList) obj3, true);
                zg7.s1(i7).b4((ArrayList) obj2, true);
                if (qbbVar.v) {
                    qbbVar.v = false;
                    qbbVar.y = null;
                    qbbVar.j();
                    break;
                } else {
                    qbbVar.m.addAll(hashSet);
                    qbbVar.k.clear();
                    for (int i8 = 0; i8 < arrayList6.size(); i8++) {
                        qbbVar.t((t87) arrayList6.get(i8), true);
                    }
                    qbbVar.d(false);
                    pbb pbbVar = qbbVar.y;
                    if (pbbVar != null) {
                        pbbVar.a(0);
                        qbbVar.y = null;
                    }
                    es7.f(i7).k(es7.A5, qbbVar);
                    break;
                }
            case 13:
                ((VideoSource) obj6).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) obj5, (Integer) obj4, (VideoSource.AspectRatio) obj3, (Integer) obj2, (Integer) obj);
                break;
            case 14:
                ((WalletEngine2) obj6).lambda$prepareTonConnectTransferPair$8((byte[]) obj5, (r85) obj4, (String) obj3, (r85) obj2, (jic) obj);
                break;
            case 15:
                ((WalletEngine2) obj6).lambda$prepareSendNFT$29((String) obj5, (String) obj4, (String) obj3, (byte[]) obj2, (jic) obj);
                break;
            default:
                TLObject tLObject7 = (TLObject) obj5;
                zg7 zg7Var = (zg7) obj4;
                TLRPC.User[] userArr = (TLRPC.User[]) obj3;
                h3d h3dVar = (h3d) obj2;
                o62 o62Var = (o62) obj;
                ((int[]) obj6)[0] = 0;
                if (tLObject7 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject7;
                    zg7Var.i4(tL_contacts_resolvedPeer.users, false);
                    zg7Var.b4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = zg7Var.X1(Long.valueOf(uh3.n(tL_contacts_resolvedPeer.peer)));
                    userArr[0] = X1;
                    if (X1 != null) {
                        h3dVar.run();
                        break;
                    }
                }
                o62Var.a(null);
                break;
        }
    }

    public /* synthetic */ d7a(Object obj, TLObject tLObject, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
        this.c = tL_error;
    }
}
