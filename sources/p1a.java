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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class p1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ p1a(vfa vfaVar, String str, String str2, String str3, ArrayList arrayList, fcb fcbVar) {
        this.a = (byte) 4;
        this.b = vfaVar;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.c = arrayList;
        this.h = fcbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        lyb lybVar;
        e T;
        String str;
        long j = 0;
        byte b = 5;
        TLRPC.PhotoSize photoSize = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                s1a s1aVar = (s1a) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = (ArrayList) this.f;
                q1a q1aVar = (q1a) this.h;
                s1aVar.k = false;
                s1aVar.l = true;
                int i3 = s1aVar.a;
                gj7.w1(i3).q4(arrayList, true);
                gj7.w1(i3).j4(arrayList2, true);
                cn.g(i3).d(arrayList3);
                ArrayList arrayList5 = s1aVar.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                s1aVar.l();
                if (!s1aVar.m) {
                    q1aVar.run();
                    break;
                }
                break;
            case 1:
                s1a s1aVar2 = (s1a) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                ArrayList arrayList9 = (ArrayList) this.f;
                xo6 xo6Var = (xo6) this.h;
                ArrayList arrayList10 = s1aVar2.c;
                ArrayList arrayList11 = s1aVar2.i;
                int i4 = s1aVar2.a;
                gj7.w1(i4).q4(arrayList6, true);
                gj7.w1(i4).j4(arrayList7, true);
                cn.g(i4).d(arrayList8);
                for (int i5 = 0; i5 < arrayList9.size(); i5++) {
                    s1aVar2.i(((Long) arrayList9.get(i5)).longValue());
                }
                for (int i6 = 0; i6 < xo6Var.m(); i6++) {
                    long j2 = xo6Var.j(i6);
                    xa7 xa7Var = new xa7(s1aVar2.a, (TLRPC.Message) xo6Var.n(i6), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i7 = 0; i7 < arrayList11.size(); i7++) {
                        r1a r1aVar = (r1a) arrayList11.get(i7);
                        if (r1aVar.a == j2) {
                            r1aVar.c = xa7Var.j1();
                            r1aVar.d = xa7Var;
                        }
                    }
                    for (int i8 = 0; i8 < arrayList10.size(); i8++) {
                        r1a r1aVar2 = (r1a) arrayList10.get(i8);
                        if (r1aVar2.a == j2) {
                            r1aVar2.c = xa7Var.j1();
                            r1aVar2.d = xa7Var;
                        }
                    }
                }
                s1aVar2.k();
                break;
            case 2:
                y5a y5aVar = (y5a) this.b;
                Activity activity = (Activity) this.c;
                ze zeVar = (ze) this.d;
                TLObject tLObject = (TLObject) this.e;
                byte[] bArr = (byte[]) this.f;
                qzc qzcVar = (qzc) this.h;
                y5aVar.n = false;
                if (!activity.isFinishing()) {
                    try {
                        zeVar.dismiss();
                    } catch (Exception e) {
                        i = 1;
                        tg4.g(e, true);
                    }
                }
                i = 1;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
                encryptedChat.user_id = encryptedChat.participant_id;
                encryptedChat.seq_in = -2;
                encryptedChat.seq_out = i;
                encryptedChat.a_or_b = bArr;
                y5aVar.getMessagesController().m4(encryptedChat, false);
                iyb iybVar = new iyb();
                iybVar.id = fj3.E(encryptedChat.id);
                iybVar.unread_count = 0;
                iybVar.top_message = 0;
                iybVar.last_message_date = y5aVar.getConnectionsManager().getCurrentTime();
                y5aVar.getMessagesController().W.k(iybVar.id, iybVar);
                y5aVar.getMessagesController().y.add(iybVar);
                y5aVar.getMessagesController().o5(null);
                xl7 messagesStorage = y5aVar.getMessagesStorage();
                messagesStorage.a.b(new t47(messagesStorage, encryptedChat, qzcVar, iybVar, (byte) 10));
                y5aVar.getNotificationCenter().k(3, new Object[0]);
                y5aVar.getNotificationCenter().k(40, encryptedChat);
                Utilities.d.b(new vm9(y5aVar, (byte) 25));
                break;
            case 3:
                final daa daaVar = (daa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                y2c y2cVar = (y2c) this.d;
                qzc qzcVar2 = (qzc) this.e;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
                mqd mqdVar = (mqd) this.h;
                if (tL_error != null) {
                    if (daaVar.d2 != null) {
                        byte b3 = 7;
                        if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                            if (y2cVar == null) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(daaVar.d2);
                                alertDialog$Builder.a.V = ki6.M0(pe2.V(daaVar.R1) ? 2131751245 : 2131751238, null);
                                alertDialog$Builder.a.X = nm.X2(ki6.a0(null, null, 2131751215, daaVar.R1.title, n6f.k(qzcVar2, true)));
                                alertDialog$Builder.j(ki6.M0(2131751219, null), new dx9(daaVar, qzcVar2, b3));
                                String M0 = ki6.M0(2131752532, null);
                                final Object[] objArr = null == true ? 1 : 0;
                                alertDialog$Builder.g(M0, new re() { // from class: aaa
                                    @Override // re
                                    public final void u(ze zeVar2, int i9) {
                                        byte b4 = objArr;
                                        daa daaVar2 = daaVar;
                                        switch (b4) {
                                            case 0:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T2 = LaunchActivity.T();
                                                if (T2 != null) {
                                                    daaVar2.dismiss();
                                                    T2.presentFragment(new q2f(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                alertDialog$Builder.o();
                                break;
                            }
                        } else if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                                ConnectionsManager.getInstance(daaVar.a).sendRequest(new wkd(), new zv8(daaVar, twoStepVerificationActivity, qzcVar2, b3), 8);
                                break;
                            } else if (tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                                if (daaVar.d2 != null && !b6f.h(j5.a(daaVar.a).a).p()) {
                                    e T2 = LaunchActivity.T();
                                    if (T2 != null) {
                                        new gb6(5, daaVar.a, null, daaVar.d2, T2);
                                        break;
                                    }
                                } else {
                                    e T3 = LaunchActivity.T();
                                    if (T3 != null) {
                                        daaVar.dismiss();
                                        T3.presentFragment(new dse(1));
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
                                    qk.e0(tL_error, T4, pe2.V(daaVar.R1), pe2.Y(daaVar.R1), mqdVar);
                                    break;
                                }
                            }
                        } else {
                            if (twoStepVerificationActivity != null) {
                                twoStepVerificationActivity.B0();
                            }
                            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(daaVar.d2);
                            alertDialog$Builder2.a.V = ki6.M0(2131751220, null);
                            LinearLayout linearLayout = new LinearLayout(daaVar.d2);
                            linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
                            linearLayout.setOrientation(1);
                            alertDialog$Builder2.n(linearLayout);
                            TextView textView = new TextView(daaVar.d2);
                            int i9 = aje.d5;
                            cke.X(textView, i9, null);
                            textView.setTextSize(1, 16.0f);
                            textView.setGravity((ki6.a0 ? 5 : 3) | 48);
                            if (pe2.V(daaVar.R1)) {
                                g59.q(null, null, 2131751206, new Object[]{n6f.k(qzcVar2, true)}, textView);
                            } else {
                                g59.q(null, null, 2131751224, new Object[]{n6f.k(qzcVar2, true)}, textView);
                            }
                            linearLayout.addView(textView, nqh.o(-1, -2));
                            LinearLayout linearLayout2 = new LinearLayout(daaVar.d2);
                            linearLayout2.setOrientation(0);
                            linearLayout.addView(linearLayout2, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView = new ImageView(daaVar.d2);
                            imageView.setImageResource(R.drawable.list_circle);
                            imageView.setPadding(ki6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), ki6.a0 ? 0 : nm.M(11.0f), 0);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            cke.s(imageView, i9, null, mode);
                            TextView textView2 = new TextView(daaVar.d2);
                            cke.X(textView2, i9, null);
                            textView2.setTextSize(1, 16.0f);
                            textView2.setGravity((ki6.a0 ? 5 : 3) | 48);
                            textView2.setText(nm.X2(ki6.M0(2131751223, null)));
                            if (ki6.a0) {
                                linearLayout2.addView(textView2, nqh.o(-1, -2));
                                linearLayout2.addView(imageView, nqh.r(-2, -2, 5));
                            } else {
                                linearLayout2.addView(imageView, nqh.o(-2, -2));
                                linearLayout2.addView(textView2, nqh.o(-1, -2));
                            }
                            LinearLayout linearLayout3 = new LinearLayout(daaVar.d2);
                            linearLayout3.setOrientation(0);
                            linearLayout.addView(linearLayout3, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                            ImageView imageView2 = new ImageView(daaVar.d2);
                            imageView2.setImageResource(R.drawable.list_circle);
                            imageView2.setPadding(ki6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), ki6.a0 ? 0 : nm.M(11.0f), 0);
                            cke.s(imageView2, i9, null, mode);
                            TextView textView3 = new TextView(daaVar.d2);
                            cke.X(textView3, i9, null);
                            textView3.setTextSize(1, 16.0f);
                            textView3.setGravity((ki6.a0 ? 5 : 3) | 48);
                            textView3.setText(nm.X2(ki6.M0(2131751222, null)));
                            if (ki6.a0) {
                                linearLayout3.addView(textView3, nqh.o(-1, -2));
                                i2 = 5;
                                linearLayout3.addView(imageView2, nqh.r(-2, -2, 5));
                            } else {
                                i2 = 5;
                                linearLayout3.addView(imageView2, nqh.o(-2, -2));
                                linearLayout3.addView(textView3, nqh.o(-1, -2));
                            }
                            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                                final byte b4 = 1;
                                alertDialog$Builder2.j(ki6.M0(2131751214, null), new re() { // from class: aaa
                                    @Override // re
                                    public final void u(ze zeVar2, int i92) {
                                        byte b42 = b4;
                                        daa daaVar2 = daaVar;
                                        switch (b42) {
                                            case 0:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    daaVar2.dismiss();
                                                    T22.presentFragment(new q2f(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                                final byte b5 = 2;
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), new re() { // from class: aaa
                                    @Override // re
                                    public final void u(ze zeVar2, int i92) {
                                        byte b42 = b5;
                                        daa daaVar2 = daaVar;
                                        switch (b42) {
                                            case 0:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    daaVar2.dismiss();
                                                    T22.presentFragment(new q2f(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            } else {
                                TextView textView4 = new TextView(daaVar.d2);
                                cke.X(textView4, i9, null);
                                textView4.setTextSize(1, 16.0f);
                                g59.p(textView4, (ki6.a0 ? i2 : 3) | 48, null, 2131751221);
                                linearLayout.addView(textView4, nqh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                                final byte b6 = 3;
                                alertDialog$Builder2.g(ki6.M0(2131747396, null), new re() { // from class: aaa
                                    @Override // re
                                    public final void u(ze zeVar2, int i92) {
                                        byte b42 = b6;
                                        daa daaVar2 = daaVar;
                                        switch (b42) {
                                            case 0:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                            case 1:
                                                e T22 = LaunchActivity.T();
                                                if (T22 != null) {
                                                    daaVar2.dismiss();
                                                    T22.presentFragment(new q2f(6, null));
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                            default:
                                                daaVar2.b2.setLoading(false);
                                                break;
                                        }
                                    }
                                });
                            }
                            alertDialog$Builder2.o();
                            break;
                        }
                    }
                } else if (y2cVar != null) {
                    xe xeVar = daaVar.T1;
                    if (xeVar != null) {
                        xeVar.run();
                    }
                    daaVar.dismiss();
                    twoStepVerificationActivity.B0();
                    twoStepVerificationActivity.finishFragment();
                    break;
                }
                break;
            case 4:
                vfa vfaVar = (vfa) this.b;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                String str4 = (String) this.f;
                ArrayList arrayList12 = (ArrayList) this.c;
                fcb fcbVar = (fcb) this.h;
                qfa qfaVar = new qfa(vfaVar);
                qfaVar.f = str2;
                qfaVar.e = str3;
                qfaVar.g = str4;
                HashMap hashMap = new HashMap();
                int size = arrayList12.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ofa ofaVar = (ofa) arrayList12.get(i10);
                    File file = new File(ofaVar.a);
                    if (file.exists()) {
                        long length = file.length();
                        if (length != 0) {
                            qfaVar.h += length;
                            qfaVar.d.add(ofaVar);
                            qfaVar.a.put(ofaVar.a, ofaVar);
                            hashMap.put(ofaVar.a, qfaVar);
                        }
                    }
                    if (i10 == 0) {
                        nm.h3(new i7a(fcbVar, (byte) 9));
                        break;
                    }
                }
                nm.h3(new ml7(vfaVar, qfaVar, hashMap, str3, fcbVar, (byte) 24));
                break;
            case 5:
                vfa vfaVar2 = (vfa) this.b;
                TLRPC.TL_photo tL_photo = (TLRPC.TL_photo) this.c;
                xa7 xa7Var2 = (xa7) this.d;
                File file2 = (File) this.e;
                hfa hfaVar = (hfa) this.f;
                String str5 = (String) this.h;
                if (tL_photo != null) {
                    TLRPC.Message message = xa7Var2.k;
                    message.media.photo = tL_photo;
                    message.attachPath = file2.toString();
                    ArrayList arrayList13 = new ArrayList();
                    arrayList13.add(xa7Var2.k);
                    vfaVar2.getMessagesStorage().o1(arrayList13, false, true, false, 0, false, xa7Var2.r1 ? 1 : 0, 0L);
                    vfaVar2.getNotificationCenter().k(51, xa7Var2.k);
                    hfaVar.g = (TLRPC.PhotoSize) h50.g(1, tL_photo.sizes);
                    hfaVar.h = tL_photo;
                    hfaVar.l = null;
                    if (hfaVar.e == 4) {
                        hfaVar.p = true;
                        vfaVar2.L(hfaVar, hfaVar.x.indexOf(xa7Var2));
                        break;
                    } else {
                        vfaVar2.L(hfaVar, -1);
                        break;
                    }
                } else {
                    if (y21.a) {
                        StringBuilder p = vs8.p("can't load image ", str5, " to file ");
                        p.append(file2.toString());
                        tg4.d(p.toString());
                    }
                    hfaVar.c();
                    break;
                }
            case 6:
                vfa vfaVar3 = (vfa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.InputMedia inputMedia = (TLRPC.InputMedia) this.d;
                hfa hfaVar2 = (hfa) this.e;
                String str6 = (String) this.f;
                xa7 xa7Var3 = (xa7) this.h;
                if (tLObject2 instanceof TLRPC.TL_messageMediaPhoto) {
                    TLRPC.Photo photo = ((TLRPC.TL_messageMediaPhoto) tLObject2).photo;
                    f6c f6cVar = new f6c((byte) 0);
                    f6cVar.id = photo.id;
                    f6cVar.access_hash = photo.access_hash;
                    f6cVar.file_reference = photo.file_reference;
                    if (inputMedia instanceof TLRPC.TL_inputMediaUploadedDocument) {
                        inputMedia.flags |= 64;
                        inputMedia.video_cover = f6cVar;
                    } else if (inputMedia instanceof TLRPC.TL_inputMediaDocument) {
                        inputMedia.flags |= 8;
                        inputMedia.video_cover = f6cVar;
                    }
                    hfaVar2.j = null;
                    hfaVar2.i = null;
                    HashMap hashMap2 = hfaVar2.E;
                    if (hashMap2 != null) {
                        hashMap2.remove(str6 + "_ct");
                    }
                    int indexOf = hfaVar2.x.indexOf(xa7Var3);
                    ArrayList arrayList14 = hfaVar2.A;
                    if (arrayList14 != null && indexOf >= 0 && indexOf < arrayList14.size()) {
                        TLRPC.InputMedia inputMedia2 = (TLRPC.InputMedia) hfaVar2.A.get(indexOf);
                        if (inputMedia2 instanceof TLRPC.TL_inputMediaUploadedDocument) {
                            inputMedia2.flags |= 64;
                            inputMedia2.video_cover = f6cVar;
                        }
                    }
                    HashMap hashMap3 = hfaVar2.E;
                    if (hashMap3 != null) {
                        if (hashMap3.containsKey(str6 + "_t")) {
                            photoSize = (TLRPC.PhotoSize) hfaVar2.E.get(str6 + "_t");
                        }
                    }
                    hfaVar2.g = photoSize;
                    if (inputMedia.thumb == null && photoSize != null && photoSize.location != null) {
                        hfaVar2.p = true;
                        vfaVar3.L(hfaVar2, indexOf);
                        break;
                    } else {
                        vfaVar3.s0(hfaVar2, false);
                        break;
                    }
                } else {
                    hfaVar2.c();
                    break;
                }
            case 7:
                final c3b c3bVar = (c3b) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                final CharSequence charSequence = (CharSequence) this.d;
                final TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                final u4c u4cVar = (u4c) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                c3bVar.getClass();
                if (tLObject3 instanceof yed) {
                    final yed yedVar = (yed) tLObject3;
                    ArrayList<mac> arrayList15 = yedVar.invoice.prices;
                    int size2 = arrayList15.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        mac macVar = arrayList15.get(i11);
                        i11++;
                        j += macVar.amount;
                    }
                    LinearLayout linearLayout4 = new LinearLayout(c3bVar.getContext());
                    linearLayout4.setOrientation(1);
                    linearLayout4.setPadding(nm.M(23.0f), 0, nm.M(23.0f), 0);
                    TextView b7 = c0i.b(c3bVar.getContext(), 16.0f, aje.d5, false, null);
                    b7.setText(ki6.M0(2131749918, null));
                    linearLayout4.addView(b7, nqh.k(0.0f, 0.0f, 0.0f, 16.0f, -1, -2));
                    nee neeVar = new nee(c3bVar.getContext(), c3bVar.K0);
                    lee b8 = neeVar.b(charSequence);
                    b8.setFilled(true);
                    vxa vxaVar = (vxa) b8.getChildAt(0);
                    vxaVar.setTextSize(1, 12.0f);
                    vxaVar.setGravity(17);
                    linearLayout4.addView(neeVar, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(0, c3bVar.K0, c3bVar.getContext());
                    alertDialog$Builder3.a.V = ki6.M0(2131749917, null);
                    alertDialog$Builder3.n(linearLayout4);
                    alertDialog$Builder3.g(ki6.M0(2131752532, null), null);
                    final long j3 = j;
                    alertDialog$Builder3.j(s7b.b1(ki6.a0(null, null, 2131749919, Integer.valueOf((int) j))), new re() { // from class: o0b
                        @Override // re
                        public final void u(ze zeVar2, int i12) {
                            c3b c3bVar2 = c3b.this;
                            c3bVar2.getClass();
                            d21 h = zeVar2.h(-1, true, true);
                            h.d();
                            z6e z6eVar = new z6e();
                            z6eVar.form_id = yedVar.form_id;
                            z6eVar.invoice = u4cVar;
                            ConnectionsManager.getInstance(c3bVar2.a).sendRequest(z6eVar, new yk3(c3bVar2, h, zeVar2, tL_starGiftUnique, j3, charSequence));
                        }
                    });
                    alertDialog$Builder3.o();
                    break;
                } else if (tL_error2 != null) {
                    c3bVar.i().g0(tL_error2, false);
                    break;
                }
                break;
            case 8:
                c3b c3bVar2 = (c3b) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                z35[] z35VarArr = (z35[]) this.d;
                Long l = (Long) this.e;
                xna xnaVar = (xna) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.h;
                if (tLObject4 instanceof vid) {
                    vid vidVar = (vid) tLObject4;
                    gj7.w1(c3bVar2.a).q4(vidVar.users, false);
                    gj7.w1(c3bVar2.a).j4(vidVar.chats, false);
                    rzc rzcVar = vidVar.full_user;
                    if (rzcVar != null && (lybVar = rzcVar.disallowed_stargifts) != null && lybVar.disallow_unique_stargifts) {
                        h50.w(ki6.a0(null, null, 2131743191, fj3.s(l.longValue())), new u41(z35VarArr[0].c, c3bVar2.K0), R.raw.error, 36);
                        break;
                    } else {
                        xnaVar.run();
                        break;
                    }
                } else {
                    n41 Z = c3bVar2.i().Z(tL_error3);
                    Z.u = true;
                    Z.j();
                    break;
                }
                break;
            case 9:
                o5b o5bVar = (o5b) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                xa7 xa7Var4 = (xa7) this.d;
                n4c n4cVar = (n4c) this.e;
                ep1 ep1Var = (ep1) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.h;
                if (tLObject5 instanceof bfd) {
                    o5bVar.X(xa7Var4, n4cVar, (bfd) tLObject5, ep1Var, null);
                } else {
                    o5b.c(tL_error4 == null ? "NO_PAYMENT_FORM" : tL_error4.text);
                }
                ep1Var.run();
                break;
            case 10:
                o5b o5bVar2 = (o5b) this.b;
                List list = (List) this.c;
                jg2 jg2Var = (jg2) this.d;
                t8c t8cVar = (t8c) this.e;
                fk0 fk0Var = (fk0) this.f;
                Activity activity2 = (Activity) this.h;
                if (list.isEmpty()) {
                    nm.h3(new e4b(jg2Var, null == true ? 1 : 0));
                    break;
                } else {
                    ix8 ix8Var = (ix8) list.get(0);
                    if (ix8Var.a() == null) {
                        nm.h3(new e4b(jg2Var, b2));
                        break;
                    } else {
                        r4e r4eVar = new r4e();
                        r4eVar.purpose = t8cVar;
                        ConnectionsManager.getInstance(o5bVar2.a).sendRequest(r4eVar, new ip0(ix8Var, fk0Var, (w7f) jg2Var, activity2, (m8c) t8cVar, list, (byte) 5));
                        break;
                    }
                }
            case 11:
                o5b o5bVar3 = (o5b) this.b;
                boolean[] zArr = (boolean[]) this.c;
                xa7 xa7Var5 = (xa7) this.d;
                l4c l4cVar = (l4c) this.e;
                bfd bfdVar = (bfd) this.f;
                d8f d8fVar = (d8f) this.h;
                zArr[0] = true;
                o5bVar3.Y(xa7Var5, l4cVar, bfdVar, new z72(d8fVar, b));
                break;
            case 12:
                o5b o5bVar4 = (o5b) this.b;
                Runnable runnable = (Runnable) this.c;
                xa7 xa7Var6 = (xa7) this.d;
                l4c l4cVar2 = (l4c) this.e;
                bfd bfdVar2 = (bfd) this.f;
                d8f d8fVar2 = (d8f) this.h;
                if (o5bVar4.e) {
                    o5bVar4.X(xa7Var6, l4cVar2, bfdVar2, runnable, d8fVar2);
                    break;
                } else {
                    o5b.c("NO_BALANCE");
                    runnable.run();
                    break;
                }
            case 13:
                e5b e5bVar = (e5b) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                iqc iqcVar = (iqc) this.d;
                f5b f5bVar = (f5b) this.e;
                d8f d8fVar3 = (d8f) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.h;
                long j4 = e5bVar.b;
                int i12 = e5bVar.a;
                HashMap hashMap4 = e5bVar.h;
                ArrayList arrayList16 = e5bVar.e;
                e5bVar.k = false;
                if (tLObject6 instanceof iqc) {
                    iqc iqcVar2 = (iqc) tLObject6;
                    arrayList16.remove(iqcVar);
                    arrayList16.add(iqcVar2);
                    hashMap4.remove(-1);
                    int i13 = iqcVar2.collection_id;
                    f5bVar.d = i13;
                    hashMap4.put(Integer.valueOf(i13), f5bVar);
                    e5bVar.j();
                    yv7.f(i12).k(yv7.N3, Long.valueOf(j4), e5bVar);
                    d8fVar3.a(iqcVar2);
                    break;
                } else {
                    if (tL_error5 != null && (T = LaunchActivity.T()) != null) {
                        u41.b0(T).g0(tL_error5, false);
                    }
                    arrayList16.remove(iqcVar);
                    hashMap4.remove(-1);
                    e5bVar.j();
                    yv7.f(i12).k(yv7.N3, Long.valueOf(j4), e5bVar);
                    break;
                }
                break;
            case 14:
                tcb tcbVar = (tcb) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                TextView textView5 = (TextView) this.e;
                TextView textView6 = (TextView) this.f;
                int[] iArr = (int[]) this.h;
                if (!(tLObject7 instanceof jhd) || (str = ((jhd) tLObject7).short_name) == null) {
                    b2 = 0;
                } else {
                    editTextBoldCursor.setText(str);
                    editTextBoldCursor.setSelection(0, editTextBoldCursor.length());
                    tcbVar.A0(textView5, editTextBoldCursor.getText().toString(), true);
                }
                textView6.setVisibility(0);
                editTextBoldCursor.setPadding(textView6.getMeasuredWidth(), nm.M(4.0f), 0, 0);
                if (b2 == 0) {
                    editTextBoldCursor.setText("");
                }
                iArr[0] = 2;
                break;
            case 15:
                wdb wdbVar = (wdb) this.b;
                ArrayList arrayList17 = (ArrayList) this.c;
                ArrayList arrayList18 = (ArrayList) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                ArrayList arrayList20 = (ArrayList) this.f;
                HashSet hashSet = (HashSet) this.h;
                StringBuilder sb = new StringBuilder("StoriesList ");
                sb.append((int) wdbVar.e);
                sb.append("{");
                sb.append(wdbVar.d);
                sb.append("} preloadCache {");
                sb.append(deb.k0(arrayList17));
                g59.r("}", sb);
                ArrayList arrayList21 = wdbVar.g;
                arrayList21.clear();
                arrayList21.addAll(arrayList18);
                wdbVar.t = false;
                int i14 = wdbVar.c;
                gj7.w1(i14).q4(arrayList19, true);
                gj7.w1(i14).j4(arrayList20, true);
                if (wdbVar.v) {
                    wdbVar.v = false;
                    wdbVar.y = null;
                    wdbVar.j();
                    break;
                } else {
                    wdbVar.m.addAll(hashSet);
                    wdbVar.k.clear();
                    for (int i15 = 0; i15 < arrayList17.size(); i15++) {
                        wdbVar.t((xa7) arrayList17.get(i15), true);
                    }
                    wdbVar.d(false);
                    vdb vdbVar = wdbVar.y;
                    if (vdbVar != null) {
                        vdbVar.a(0);
                        wdbVar.y = null;
                    }
                    yv7.f(i14).k(yv7.G5, wdbVar);
                    break;
                }
            case 16:
                ((VideoSource) this.b).lambda$adaptOutputFormat$0((VideoSource.AspectRatio) this.c, (Integer) this.d, (VideoSource.AspectRatio) this.e, (Integer) this.f, (Integer) this.h);
                break;
            case 17:
                ((WalletEngine2) this.b).lambda$prepareTonConnectTransferPair$8((byte[]) this.c, (rc5) this.d, (String) this.e, (rc5) this.f, (w7f) this.h);
                break;
            case 18:
                ((WalletEngine2) this.b).lambda$prepareSendNFT$29((String) this.c, (String) this.d, (String) this.e, (byte[]) this.f, (w7f) this.h);
                break;
            default:
                int[] iArr2 = (int[]) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                gj7 gj7Var = (gj7) this.d;
                qzc[] qzcVarArr = (qzc[]) this.e;
                iuf iufVar = (iuf) this.f;
                m62 m62Var = (m62) this.h;
                iArr2[0] = 0;
                if (tLObject8 instanceof l7d) {
                    l7d l7dVar = (l7d) tLObject8;
                    gj7Var.q4(l7dVar.users, false);
                    gj7Var.j4(l7dVar.chats, false);
                    qzc b22 = gj7Var.b2(Long.valueOf(fj3.n(l7dVar.peer)));
                    qzcVarArr[0] = b22;
                    if (b22 != null) {
                        iufVar.run();
                        break;
                    }
                }
                m62Var.a(null);
                break;
        }
    }

    public /* synthetic */ p1a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
