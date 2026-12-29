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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class i3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ i3a(oha ohaVar, String str, String str2, String str3, ArrayList arrayList, ydb ydbVar) {
        this.a = (byte) 4;
        this.b = ohaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = ydbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        t0c t0cVar;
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
                n3a n3aVar = (n3a) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                j3a j3aVar = (j3a) this.h;
                n3aVar.k = false;
                n3aVar.l = true;
                int i4 = n3aVar.a;
                mk7.w1(i4).o4(arrayList, true);
                mk7.w1(i4).h4(arrayList2, true);
                cn.g(i4).d(arrayList3);
                ArrayList arrayList5 = n3aVar.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                n3aVar.l();
                if (!n3aVar.m) {
                    j3aVar.run();
                    break;
                }
                break;
            case 1:
                n3a n3aVar2 = (n3a) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                ArrayList arrayList9 = (ArrayList) this.f;
                sp6 sp6Var = (sp6) this.h;
                ArrayList arrayList10 = n3aVar2.c;
                ArrayList arrayList11 = n3aVar2.i;
                int i5 = n3aVar2.a;
                mk7.w1(i5).o4(arrayList6, true);
                mk7.w1(i5).h4(arrayList7, true);
                cn.g(i5).d(arrayList8);
                for (int i6 = 0; i6 < arrayList9.size(); i6++) {
                    n3aVar2.i(((Long) arrayList9.get(i6)).longValue());
                }
                for (int i7 = 0; i7 < sp6Var.m(); i7++) {
                    long j2 = sp6Var.j(i7);
                    dc7 dc7Var = new dc7(n3aVar2.a, (TLRPC.Message) sp6Var.n(i7), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i8 = 0; i8 < arrayList11.size(); i8++) {
                        m3a m3aVar = (m3a) arrayList11.get(i8);
                        if (m3aVar.a == j2) {
                            m3aVar.c = dc7Var.j1();
                            m3aVar.d = dc7Var;
                        }
                    }
                    for (int i9 = 0; i9 < arrayList10.size(); i9++) {
                        m3a m3aVar2 = (m3a) arrayList10.get(i9);
                        if (m3aVar2.a == j2) {
                            m3aVar2.c = dc7Var.j1();
                            m3aVar2.d = dc7Var;
                        }
                    }
                }
                n3aVar2.k();
                break;
            case 2:
                t7a t7aVar = (t7a) this.b;
                Activity activity = (Activity) this.c;
                ze zeVar = (ze) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                k2d k2dVar = (k2d) this.h;
                t7aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        zeVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        ug4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                t7aVar.getMessagesController().k4(encryptedChat, false);
                q0c q0cVar = new q0c();
                q0cVar.id = gj3.E(encryptedChat.id);
                q0cVar.unread_count = 0;
                q0cVar.top_message = 0;
                q0cVar.last_message_date = t7aVar.getConnectionsManager().getCurrentTime();
                t7aVar.getMessagesController().W.k(q0cVar.id, q0cVar);
                t7aVar.getMessagesController().y.add(q0cVar);
                t7aVar.getMessagesController().m5(null);
                cn7 messagesStorage = t7aVar.getMessagesStorage();
                messagesStorage.a.b(new f57(messagesStorage, encryptedChat, k2dVar, q0cVar, (byte) 11));
                t7aVar.getNotificationCenter().k(3, new Object[0]);
                t7aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new um9(t7aVar, (byte) 27));
                break;
            case 3:
                final yba ybaVar = (yba) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                p5c p5cVar = (p5c) this.d;
                k2d k2dVar2 = (k2d) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                htd htdVar = (htd) this.h;
                if (tL_error != null) {
                    if (ybaVar.d2 != null) {
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (p5cVar == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ybaVar.d2);
                                alertDialog$Builder.a.V = fj6.M0(qe2.V(ybaVar.R1) ? 2131751245 : 2131751238, null);
                                alertDialog$Builder.a.X = nm.X2(fj6.a0(null, null, 2131751215, ybaVar.R1.title, faf.k(k2dVar2, true)));
                                alertDialog$Builder.j(fj6.M0(2131751219, null), new hv9(ybaVar, k2dVar2, b2));
                                String M0 = fj6.M0(2131752532, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M0, new re() { // from class: vba
                                    @Override // re
                                    public final void u(ze zeVar2, int i10) {
                                        byte b4 = objArr;
                                        yba ybaVar2 = ybaVar;
                                        switch (b4) {
                                            case 0:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    ybaVar2.dismiss();
                                                    T2.presentFragment(new i6f(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(ybaVar.a).sendRequest(new rnd(), new pc8((Object) ybaVar, (Object) twoStepVerificationActivity, (Object) k2dVar2, (byte) 10), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (ybaVar.d2 != null && !t9f.h(j5.a(ybaVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new kb6(5, ybaVar.a, null, ybaVar.d2, T2);
                                        break;
                                    }
                                } else {
                                    e T3 = LaunchActivity.T();
                                    if (T3 != null) {
                                        ybaVar.dismiss();
                                        T3.presentFragment(new eve(1));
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
                                    qk.e0(tL_error, T4, qe2.V(ybaVar.R1), qe2.Y(ybaVar.R1), htdVar);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ybaVar.d2);
                            alertDialog$Builder2.a.V = fj6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(ybaVar.d2);
                            linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(ybaVar.d2);
                            int i10 = yle.d5;
                            ane.X(textView, i10, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((fj6.a0 ? 5 : 3) | 48);
                            if (qe2.V(ybaVar.R1)) {
                                y69.q(null, null, 2131751206, new Object[]{faf.k(k2dVar2, true)}, textView);
                            } else {
                                y69.q(null, null, 2131751224, new Object[]{faf.k(k2dVar2, true)}, textView);
                            }
                            linearLayout.addView(textView, euh.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(ybaVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(ybaVar.d2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            ane.s(imageView, i10, null, mode);
                            TextView textView2 = new TextView(ybaVar.d2);
                            ane.X(textView2, i10, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((fj6.a0 ? 5 : 3) | 48);
                            textView2.setText(nm.X2(fj6.M0(2131751223, null)));
                            if (fj6.a0) {
                                linearLayout2.addView(textView2, euh.o(-1, -2));
                                linearLayout2.addView(imageView, euh.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, euh.o(-2, -2));
                                linearLayout2.addView(textView2, euh.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(ybaVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(ybaVar.d2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
                            ane.s(imageView2, i10, null, mode);
                            TextView textView3 = new TextView(ybaVar.d2);
                            ane.X(textView3, i10, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((fj6.a0 ? 5 : 3) | 48);
                            textView3.setText(nm.X2(fj6.M0(2131751222, null)));
                            if (fj6.a0) {
                                linearLayout3.addView(textView3, euh.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, euh.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, euh.o(-2, -2));
                                linearLayout3.addView(textView3, euh.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b4 = 1;
                                alertDialog$Builder2.j(fj6.M0(2131751214, null), new re() { // from class: vba
                                    @Override // re
                                    public final void u(ze zeVar2, int i102) {
                                        byte b42 = b4;
                                        yba ybaVar2 = ybaVar;
                                        switch (b42) {
                                            case 0:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ybaVar2.dismiss();
                                                    T22.presentFragment(new i6f(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b5 = 2;
                                alertDialog$Builder2.g(fj6.M0(2131752532, null), new re() { // from class: vba
                                    @Override // re
                                    public final void u(ze zeVar2, int i102) {
                                        byte b42 = b5;
                                        yba ybaVar2 = ybaVar;
                                        switch (b42) {
                                            case 0:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ybaVar2.dismiss();
                                                    T22.presentFragment(new i6f(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(ybaVar.d2);
                                ane.X(textView4, i10, null);
                                textView4.setTextSize(1, 16.0f);
                                y69.p(textView4, (fj6.a0 ? i2 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b6 = 3;
                                alertDialog$Builder2.g(fj6.M0(2131747363, null), new re() { // from class: vba
                                    @Override // re
                                    public final void u(ze zeVar2, int i102) {
                                        byte b42 = b6;
                                        yba ybaVar2 = ybaVar;
                                        switch (b42) {
                                            case 0:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    ybaVar2.dismiss();
                                                    T22.presentFragment(new i6f(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                ybaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            }
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                } else if (p5cVar != null) {
                    xe xeVar = ybaVar.T1;
                    if (xeVar != null) {
                        xeVar.run();
                    }
                    ybaVar.dismiss();
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 4:
                oha ohaVar = (oha) this.b;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList12 = (ArrayList) this.c;
                ydb ydbVar = (ydb) this.h;
                jha jhaVar = new jha(ohaVar);
                jhaVar.f = str2;
                jhaVar.e = str3;
                jhaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList12.size();
                while (i3 < size) {
                    hha hhaVar = (hha) arrayList12.get(i3);
                    File file = new File(hhaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != j) {
                            jhaVar.h += length;
                            jhaVar.d.add(hhaVar);
                            jhaVar.a.put(hhaVar.a, hhaVar);
                            hashMap.put(hhaVar.a, jhaVar);
                            i3++;
                            j = 0;
                        }
                    }
                    if (i3 == 0) {
                        nm.h3(new l8a(ydbVar, (byte) 11));
                        break;
                    } else {
                        i3++;
                        j = 0;
                    }
                }
                nm.h3(new rm7(ohaVar, jhaVar, hashMap, str3, ydbVar, (byte) 24));
                break;
            case 5:
                oha ohaVar2 = (oha) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                dc7 dc7Var2 = (dc7) this.d;
                File file2 = (File) this.e;
                aha ahaVar = (aha) this.f;
                String str5 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = dc7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList13 = new ArrayList();
                    arrayList13.add(dc7Var2.k);
                    ohaVar2.getMessagesStorage().p1(arrayList13, false, true, false, 0, false, dc7Var2.r1 ? 1 : 0, 0L);
                    ohaVar2.getNotificationCenter().k(51, dc7Var2.k);
                    ahaVar.g = (TLRPC.PhotoSize) h50.g(1, tL_photo.sizes);
                    ahaVar.h = tL_photo;
                    ahaVar.l = null;
                    if (ahaVar.e == 4) {
                        ahaVar.p = true;
                        ohaVar2.L(ahaVar, ahaVar.x.indexOf(dc7Var2));
                        break;
                    } else {
                        ohaVar2.L(ahaVar, -1);
                        break;
                    }
                } else {
                    if (z21.a) {
                        StringBuilder p = nu8.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        ug4.d(p.toString());
                    }
                    ahaVar.c();
                    break;
                }
            case 6:
                oha ohaVar3 = (oha) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                aha ahaVar2 = (aha) this.e;
                String str6 = (String) this.f;
                dc7 dc7Var3 = (dc7) this.h;
                if (tLObject2 instanceof TLRPC.TL_messageMediaPhoto) {
                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo;
                    w8c w8cVar = new w8c((byte) 0);
                    w8cVar.id = photo.id;
                    w8cVar.access_hash = photo.access_hash;
                    w8cVar.file_reference = photo.file_reference;
                    if (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) {
                        inputMedia.flags |= 64;
                        inputMedia.video_cover = w8cVar;
                    } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                        inputMedia.flags |= 8;
                        inputMedia.video_cover = w8cVar;
                    }
                    ahaVar2.j = null;
                    ahaVar2.i = null;
                    HashMap hashMap2 = ahaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = ahaVar2.x.indexOf(dc7Var3);
                    ArrayList arrayList14 = ahaVar2.A;
                    if (arrayList14 != null && indexOf >= 0 && indexOf < arrayList14.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) ahaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = w8cVar;
                        }
                    }
                    HashMap hashMap3 = ahaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) ahaVar2.E.get(str6 + "_t");
                        }
                    }
                    ahaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        ahaVar2.p = true;
                        ohaVar3.L(ahaVar2, indexOf);
                        break;
                    } else {
                        ohaVar3.s0(ahaVar2, false);
                        break;
                    }
                } else {
                    ahaVar2.c();
                    break;
                }
            case 7:
                final v4b v4bVar = (v4b) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final l7c l7cVar = (l7c) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                v4bVar.getClass();
                if (tLObject3 instanceof shd) {
                    final shd shdVar = (shd) tLObject3;
                    ArrayList<ddc> arrayList15 = shdVar.invoice.prices;
                    int size2 = arrayList15.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        ddc ddcVar = arrayList15.get(i11);
                        i11++;
                        j += ddcVar.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(v4bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(nm.M(23.0f), 0, nm.M(23.0f), 0);
                    TextView b7 = s3i.b(v4bVar.getContext(), 16.0f, yle.d5, false, null);
                    b7.setText(fj6.M0(2131749918, null));
                    linearLayout4.addView(b7, euh.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    jhe jheVar = new jhe(v4bVar.getContext(), v4bVar.K0);
                    hhe b8 = jheVar.b(charSequence);
                    b8.setFilled(true);
                    qza qzaVar = (qza) b8.getChildAt(0);
                    qzaVar.setTextSize(1, 12.0f);
                    qzaVar.setGravity(17);
                    linearLayout4.addView(jheVar, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, v4bVar.K0, v4bVar.getContext());
                    alertDialog$Builder3.a.V = fj6.M0(2131749917, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(l9b.b1(fj6.a0(null, null, 2131749919, Integer.valueOf((int) j))), new re() { // from class: j2b
                        @Override // re
                        public final void u(ze zeVar2, int i12) {
                            v4b v4bVar2 = v4b.this;
                            v4bVar2.getClass();
                            e21 h = zeVar2.h(-1, true, true);
                            h.d();
                            w9e w9eVar = new w9e();
                            w9eVar.form_id = shdVar.form_id;
                            w9eVar.invoice = l7cVar;
                            ConnectionsManager.getInstance(v4bVar2.a).sendRequest(w9eVar, new zk3(v4bVar2, h, zeVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    v4bVar.i().g0(tL_error2, false);
                    break;
                }
                break;
            case 8:
                v4b v4bVar2 = (v4b) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                a45[] a45VarArr = (a45[]) this.d;
                Long l = (Long) this.e;
                uka ukaVar = (uka) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (tLObject4 instanceof pld) {
                    pld pldVar = (pld) tLObject4;
                    mk7.w1(v4bVar2.a).o4(pldVar.users, false);
                    mk7.w1(v4bVar2.a).h4(pldVar.chats, false);
                    l2d l2dVar = pldVar.full_user;
                    if (l2dVar != null && (t0cVar = l2dVar.disallowed_stargifts) != null && t0cVar.disallow_unique_stargifts) {
                        h50.w(fj6.a0(null, null, 2131743157, gj3.s(l.longValue())), new v41(a45VarArr[0].c, v4bVar2.K0), R.raw.error, 36);
                        break;
                    } else {
                        ukaVar.run();
                        break;
                    }
                } else {
                    o41 Z = v4bVar2.i().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 9:
                h7b h7bVar = (h7b) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                dc7 dc7Var4 = (dc7) this.d;
                e7c e7cVar = (e7c) this.e;
                jp1 jp1Var = (jp1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof vhd) {
                    h7bVar.X(dc7Var4, e7cVar, (vhd) tLObject5, jp1Var, null);
                } else {
                    h7b.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                jp1Var.run();
                break;
            case 10:
                h7b h7bVar2 = (h7b) this.b;
                List list = (List) this.c;
                kg2 kg2Var = (kg2) this.d;
                kbc kbcVar = (kbc) this.e;
                fk0 fk0Var = (fk0) this.f;
                Activity activity2 = (Activity) this.h;
                if (list.isEmpty()) {
                    nm.h3(new x5b(kg2Var, null == true ? 1 : 0));
                    break;
                } else {
                    zy8 zy8Var = (zy8) list.get(0);
                    if (zy8Var.a() == null) {
                        nm.h3(new x5b(kg2Var, b3));
                        break;
                    } else {
                        o7e o7eVar = new o7e();
                        o7eVar.purpose = kbcVar;
                        ConnectionsManager.getInstance(h7bVar2.a).sendRequest(o7eVar, new ip0(zy8Var, fk0Var, (nbf) kg2Var, activity2, (dbc) kbcVar, list, (byte) 5));
                        break;
                    }
                }
            case 11:
                h7b h7bVar3 = (h7b) this.b;
                boolean[] zArr = (boolean[]) this.c;
                dc7 dc7Var5 = (dc7) this.d;
                c7c c7cVar = (c7c) this.e;
                vhd vhdVar = (vhd) this.f;
                ubf ubfVar = (ubf) this.h;
                zArr[0] = true;
                h7bVar3.Y(dc7Var5, c7cVar, vhdVar, new a82(ubfVar, b));
                break;
            case 12:
                h7b h7bVar4 = (h7b) this.b;
                Runnable runnable = (Runnable) this.c;
                dc7 dc7Var6 = (dc7) this.d;
                c7c c7cVar2 = (c7c) this.e;
                vhd vhdVar2 = (vhd) this.f;
                ubf ubfVar2 = (ubf) this.h;
                if (h7bVar4.e) {
                    h7bVar4.X(dc7Var6, c7cVar2, vhdVar2, runnable, ubfVar2);
                    break;
                } else {
                    h7b.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 13:
                x6b x6bVar = (x6b) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                atc atcVar = (atc) this.d;
                y6b y6bVar = (y6b) this.e;
                ubf ubfVar3 = (ubf) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = x6bVar.b;
                int i12 = x6bVar.a;
                HashMap hashMap4 = x6bVar.h;
                ArrayList arrayList16 = x6bVar.e;
                x6bVar.k = false;
                if (tLObject6 instanceof atc) {
                    atc atcVar2 = (atc) tLObject6;
                    arrayList16.remove(atcVar);
                    arrayList16.add(atcVar2);
                    hashMap4.remove(-1);
                    int i13 = atcVar2.collection_id;
                    y6bVar.d = i13;
                    hashMap4.put(Integer.valueOf(i13), y6bVar);
                    x6bVar.j();
                    ex7.f(i12).k(ex7.N3, Long.valueOf(j4), x6bVar);
                    ubfVar3.a(atcVar2);
                    break;
                } else {
                    if (tL_error5 != null && (T = LaunchActivity.T()) != null) {
                        v41.b0(T).g0(tL_error5, false);
                    }
                    arrayList16.remove(atcVar);
                    hashMap4.remove(-1);
                    x6bVar.j();
                    ex7.f(i12).k(ex7.N3, Long.valueOf(j4), x6bVar);
                    break;
                }
                break;
            case 14:
                meb mebVar = (meb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if (!(tLObject7 instanceof dkd) || (str = ((dkd) tLObject7).short_name) == null) {
                    b3 = 0;
                } else {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    mebVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), nm.M(4.0f), 0, 0);
                if (b3 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 15:
                pfb pfbVar = (pfb) this.b;
                ArrayList arrayList17 = (ArrayList) this.c;
                ArrayList arrayList18 = (ArrayList) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                ArrayList arrayList20 = (ArrayList) this.f;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) pfbVar.e);
                sb.append("{");
                sb.append(pfbVar.d);
                sb.append("} preloadCache {");
                sb.append(xfb.k0(arrayList17));
                y69.r("}", sb);
                ArrayList arrayList21 = pfbVar.g;
                arrayList21.clear();
                arrayList21.addAll(arrayList18);
                pfbVar.t = false;
                int i14 = pfbVar.c;
                mk7.w1(i14).o4(arrayList19, true);
                mk7.w1(i14).h4(arrayList20, true);
                if (pfbVar.v) {
                    pfbVar.v = false;
                    pfbVar.y = null;
                    pfbVar.j();
                    break;
                } else {
                    pfbVar.m.addAll(hashSet);
                    pfbVar.k.clear();
                    for (int i15 = 0; i15 < arrayList17.size(); i15++) {
                        pfbVar.t((dc7) arrayList17.get(i15), true);
                    }
                    pfbVar.d(false);
                    ofb ofbVar = pfbVar.y;
                    if (ofbVar != null) {
                        ofbVar.a(0);
                        pfbVar.y = null;
                    }
                    ex7.f(i14).k(ex7.G5, pfbVar);
                    break;
                }
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                break;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (tc5) this.d, (String) this.e, (tc5) this.f, (nbf) this.h);
                break;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (nbf) this.h);
                break;
            default:
                int[] iArr2 = (int[]) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                mk7 mk7Var = (mk7) this.d;
                k2d[] k2dVarArr = (k2d[]) this.e;
                fyf fyfVar = (fyf) this.f;
                n62 n62Var = (n62) this.h;
                iArr2[0] = 0;
                if (tLObject8 instanceof fad) {
                    fad fadVar = (fad) tLObject8;
                    mk7Var.o4(fadVar.users, false);
                    mk7Var.h4(fadVar.chats, false);
                    k2d b22 = mk7Var.b2(Long.valueOf(gj3.n(fadVar.peer)));
                    k2dVarArr[0] = b22;
                    if (b22 != null) {
                        fyfVar.run();
                        break;
                    }
                }
                n62Var.a(null);
                break;
        }
    }

    public /* synthetic */ i3a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
