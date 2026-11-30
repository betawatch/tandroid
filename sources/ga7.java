// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ga7(o27 o27Var, String str, TLRPC.TL_error tL_error, TLObject tLObject, ce7 ce7Var, rg7 rg7Var) {
        this.a = (byte) 17;
        this.c = o27Var;
        this.h = str;
        this.d = tL_error;
        this.e = tLObject;
        this.b = ce7Var;
        this.f = rg7Var;
    }

    private final void a() {
        sd9 sd9Var;
        sd9 sd9Var2;
        d51 d51Var;
        xd9 xd9Var = (xd9) this.b;
        TLObject tLObject = (TLObject) this.c;
        CharSequence charSequence = (CharSequence) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        byte[] bArr = (byte[]) this.f;
        String str = (String) this.h;
        kr1 kr1Var = xd9Var.l1;
        if ((kr1Var.getCurrentView() instanceof wd9) && (d51Var = ((wd9) kr1Var.getCurrentView()).s) != null) {
            d51Var.setLoading(false);
        }
        if (tLObject == null) {
            if (tL_error != null) {
                if (!xd9Var.o1 && "MESSAGE_ID_REQUIRED".equals(tL_error.text)) {
                    long j = xd9Var.t1;
                    String charSequence2 = charSequence.toString();
                    int i = cv1.Bd;
                    e S = LaunchActivity.S();
                    if (S != null) {
                        Bundle bundle = new Bundle();
                        if (fg3.D(j)) {
                            bundle.putLong("user_id", j);
                        } else {
                            bundle.putLong("chat_id", -j);
                        }
                        bundle.putString("reportTitle", charSequence2);
                        bundle.putByteArray("reportOption", bArr);
                        bundle.putString("reportMessage", str);
                        S.presentFragment(new cv1(bundle));
                    }
                } else if ("PREMIUM_ACCOUNT_REQUIRED".equals(tL_error.text)) {
                    sd9 sd9Var3 = xd9Var.u1;
                    if (sd9Var3 != null) {
                        sd9Var3.i();
                    }
                } else if ("AD_EXPIRED".equals(tL_error.text) && (sd9Var = xd9Var.u1) != null) {
                    sd9Var.d();
                }
                xd9Var.dismiss();
                return;
            }
            return;
        }
        boolean z = tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption;
        if (!z && !(tLObject instanceof TLRPC.TL_reportResultChooseOption) && !(tLObject instanceof TLRPC.TL_reportResultAddComment)) {
            if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                ce7.s1(xd9Var.a).n0(false);
                sd9 sd9Var4 = xd9Var.u1;
                if (sd9Var4 != null) {
                    sd9Var4.f();
                    xd9Var.dismiss();
                    return;
                }
                return;
            }
            if (((tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported) || (tLObject instanceof TLRPC.TL_reportResultReported)) && (sd9Var2 = xd9Var.u1) != null) {
                sd9Var2.d();
                xd9Var.dismiss();
                return;
            }
            return;
        }
        kr1Var.F(kr1Var.b + 1);
        wd9 wd9Var = (wd9) kr1Var.getViewPages()[1];
        if (wd9Var != null) {
            hcc hccVar = wd9Var.f;
            if (tLObject instanceof TLRPC.TL_reportResultChooseOption) {
                wd9Var.b = null;
                wd9Var.c = (TLRPC.TL_reportResultChooseOption) tLObject;
                wd9Var.d = null;
                hccVar.g3.O(false);
            } else if (tLObject instanceof TLRPC.TL_reportResultAddComment) {
                wd9Var.b((TLRPC.TL_reportResultAddComment) tLObject);
            } else if (z) {
                wd9Var.b = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) tLObject;
                wd9Var.c = null;
                wd9Var.d = null;
                hccVar.g3.O(false);
            }
            if (charSequence != null) {
                jo0 jo0Var = wd9Var.h;
                ((TextView) jo0Var.b).setText(charSequence);
                ((TextView) jo0Var.b).getText();
                jo0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(120.0f), TLObject.FLAG_31));
                if (hccVar != null) {
                    hccVar.g3.O(true);
                }
            }
        }
    }

    private final void b() {
        h0a h0aVar = (h0a) this.b;
        Activity activity = (Activity) this.c;
        hd hdVar = (hd) this.d;
        TLObject tLObject = (TLObject) this.e;
        byte[] bArr = (byte[]) this.f;
        TLRPC.User user = (TLRPC.User) this.h;
        h0aVar.n = false;
        byte b = 1;
        if (!activity.isFinishing()) {
            try {
                hdVar.dismiss();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
        TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) tLObject;
        encryptedChat.user_id = encryptedChat.participant_id;
        encryptedChat.seq_in = -2;
        encryptedChat.seq_out = 1;
        encryptedChat.a_or_b = bArr;
        h0aVar.getMessagesController().f4(encryptedChat, false);
        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
        tL_dialog.id = fg3.E(encryptedChat.id);
        tL_dialog.unread_count = 0;
        tL_dialog.top_message = 0;
        tL_dialog.last_message_date = h0aVar.getConnectionsManager().getCurrentTime();
        h0aVar.getMessagesController().R.k(tL_dialog.id, tL_dialog);
        h0aVar.getMessagesController().y.add(tL_dialog);
        h0aVar.getMessagesController().h5(null);
        rg7 messagesStorage = h0aVar.getMessagesStorage();
        messagesStorage.a.c(new sz6(messagesStorage, encryptedChat, user, tL_dialog, (byte) 10));
        h0aVar.getNotificationCenter().k(ep7.r, new Object[0]);
        h0aVar.getNotificationCenter().k(ep7.a0, encryptedChat);
        Utilities.d.c(new jz9(h0aVar, b));
    }

    private final void c() {
        int i;
        final m4a m4aVar = (m4a) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP = (TLRPC.TL_inputCheckPasswordSRP) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.f;
        TLRPC.TL_channels_editCreator tL_channels_editCreator = (TLRPC.TL_channels_editCreator) this.h;
        if (tL_error == null) {
            if (tL_inputCheckPasswordSRP != null) {
                yd ydVar = m4aVar.U1;
                if (ydVar != null) {
                    ydVar.run();
                }
                m4aVar.dismiss();
                twoStepVerificationActivity.r0();
                twoStepVerificationActivity.finishFragment();
                return;
            }
            return;
        }
        if (m4aVar.e2 != null) {
            byte b = 3;
            final byte b2 = 0;
            if ("PASSWORD_HASH_INVALID".equals(tL_error.text)) {
                if (tL_inputCheckPasswordSRP == null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(m4aVar.e2);
                    String M0 = sc6.M0(fd2.V(m4aVar.S1) ? 2131751279 : 2131751272, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = gl.T2(sc6.a0(null, null, 2131751249, m4aVar.S1.title, cec.k(user, true)));
                    alertDialog$Builder.j(sc6.M0(2131751253, null), new kz9(m4aVar, user, b));
                    alertDialog$Builder.g(sc6.M0(2131752562, null), new ed() { // from class: d4a
                        @Override // ed
                        public final void w(hd hdVar2, int i2) {
                            byte b3 = b2;
                            m4a m4aVar2 = m4aVar;
                            switch (b3) {
                                case 0:
                                    m4aVar2.c2.setLoading(false);
                                    break;
                                case 1:
                                    e S = LaunchActivity.S();
                                    if (S != null) {
                                        m4aVar2.dismiss();
                                        S.presentFragment(new gac(6, null));
                                        break;
                                    }
                                    break;
                                case 2:
                                    m4aVar2.c2.setLoading(false);
                                    break;
                                default:
                                    m4aVar2.c2.setLoading(false);
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.o();
                    return;
                }
                return;
            }
            if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
                if ("SRP_ID_INVALID".equals(tL_error.text)) {
                    ConnectionsManager.getInstance(m4aVar.a).sendRequest(new TL_account.getPassword(), new qp8(m4aVar, twoStepVerificationActivity, user, (byte) 7), 8);
                    return;
                }
                if (!tL_error.text.equals("CHANNELS_TOO_MUCH")) {
                    if (twoStepVerificationActivity != null) {
                        twoStepVerificationActivity.r0();
                        twoStepVerificationActivity.finishFragment();
                    }
                    e S = LaunchActivity.S();
                    if (S != null) {
                        ij.e0(tL_error, S, fd2.V(m4aVar.S1), fd2.Y(m4aVar.S1), tL_channels_editCreator);
                        return;
                    }
                    return;
                }
                if (m4aVar.e2 != null && !pdc.h(k5.a(m4aVar.a).a).p()) {
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        new o56(5, m4aVar.a, null, m4aVar.e2, S2);
                        return;
                    }
                    return;
                }
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    m4aVar.dismiss();
                    S3.presentFragment(new rzb(1));
                    return;
                }
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.r0();
            }
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(m4aVar.e2);
            alertDialog$Builder2.a.S = sc6.M0(2131751254, null);
            LinearLayout linearLayout = new LinearLayout(m4aVar.e2);
            linearLayout.setPadding(gl.M(24.0f), gl.M(2.0f), gl.M(24.0f), 0);
            linearLayout.setOrientation(1);
            alertDialog$Builder2.n(linearLayout);
            TextView textView = new TextView(m4aVar.e2);
            int i2 = pqb.j5;
            nrb.X(textView, i2, null);
            textView.setTextSize(1, 16.0f);
            textView.setGravity((sc6.a0 ? 5 : 3) | 48);
            if (fd2.V(m4aVar.S1)) {
                ck9.r(null, null, 2131751240, new Object[]{cec.k(user, true)}, textView);
            } else {
                ck9.r(null, null, 2131751258, new Object[]{cec.k(user, true)}, textView);
            }
            linearLayout.addView(textView, que.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(m4aVar.e2);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView = new ImageView(m4aVar.e2);
            imageView.setImageResource(R.drawable.list_circle);
            imageView.setPadding(sc6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), sc6.a0 ? 0 : gl.M(11.0f), 0);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            nrb.s(imageView, i2, null, mode);
            TextView textView2 = new TextView(m4aVar.e2);
            nrb.X(textView2, i2, null);
            textView2.setTextSize(1, 16.0f);
            textView2.setGravity((sc6.a0 ? 5 : 3) | 48);
            textView2.setText(gl.T2(sc6.M0(2131751257, null)));
            if (sc6.a0) {
                linearLayout2.addView(textView2, que.o(-1, -2));
                linearLayout2.addView(imageView, que.r(-2, -2, 5));
            } else {
                linearLayout2.addView(imageView, que.o(-2, -2));
                linearLayout2.addView(textView2, que.o(-1, -2));
            }
            LinearLayout linearLayout3 = new LinearLayout(m4aVar.e2);
            linearLayout3.setOrientation(0);
            linearLayout.addView(linearLayout3, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            ImageView imageView2 = new ImageView(m4aVar.e2);
            imageView2.setImageResource(R.drawable.list_circle);
            imageView2.setPadding(sc6.a0 ? gl.M(11.0f) : 0, gl.M(9.0f), sc6.a0 ? 0 : gl.M(11.0f), 0);
            nrb.s(imageView2, i2, null, mode);
            TextView textView3 = new TextView(m4aVar.e2);
            nrb.X(textView3, i2, null);
            textView3.setTextSize(1, 16.0f);
            textView3.setGravity((sc6.a0 ? 5 : 3) | 48);
            textView3.setText(gl.T2(sc6.M0(2131751256, null)));
            if (sc6.a0) {
                linearLayout3.addView(textView3, que.o(-1, -2));
                i = 5;
                linearLayout3.addView(imageView2, que.r(-2, -2, 5));
            } else {
                i = 5;
                linearLayout3.addView(imageView2, que.o(-2, -2));
                linearLayout3.addView(textView3, que.o(-1, -2));
            }
            if ("PASSWORD_MISSING".equals(tL_error.text)) {
                final byte b3 = 1;
                alertDialog$Builder2.j(sc6.M0(2131751248, null), new ed() { // from class: d4a
                    @Override // ed
                    public final void w(hd hdVar2, int i22) {
                        byte b32 = b3;
                        m4a m4aVar2 = m4aVar;
                        switch (b32) {
                            case 0:
                                m4aVar2.c2.setLoading(false);
                                break;
                            case 1:
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    m4aVar2.dismiss();
                                    S4.presentFragment(new gac(6, null));
                                    break;
                                }
                                break;
                            case 2:
                                m4aVar2.c2.setLoading(false);
                                break;
                            default:
                                m4aVar2.c2.setLoading(false);
                                break;
                        }
                    }
                });
                final byte b4 = 2;
                alertDialog$Builder2.g(sc6.M0(2131752562, null), new ed() { // from class: d4a
                    @Override // ed
                    public final void w(hd hdVar2, int i22) {
                        byte b32 = b4;
                        m4a m4aVar2 = m4aVar;
                        switch (b32) {
                            case 0:
                                m4aVar2.c2.setLoading(false);
                                break;
                            case 1:
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    m4aVar2.dismiss();
                                    S4.presentFragment(new gac(6, null));
                                    break;
                                }
                                break;
                            case 2:
                                m4aVar2.c2.setLoading(false);
                                break;
                            default:
                                m4aVar2.c2.setLoading(false);
                                break;
                        }
                    }
                });
            } else {
                TextView textView4 = new TextView(m4aVar.e2);
                nrb.X(textView4, i2, null);
                textView4.setTextSize(1, 16.0f);
                ck9.q(textView4, (sc6.a0 ? i : 3) | 48, null, 2131751255);
                linearLayout.addView(textView4, que.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
                final byte b5 = 3;
                alertDialog$Builder2.g(sc6.M0(2131747550, null), new ed() { // from class: d4a
                    @Override // ed
                    public final void w(hd hdVar2, int i22) {
                        byte b32 = b5;
                        m4a m4aVar2 = m4aVar;
                        switch (b32) {
                            case 0:
                                m4aVar2.c2.setLoading(false);
                                break;
                            case 1:
                                e S4 = LaunchActivity.S();
                                if (S4 != null) {
                                    m4aVar2.dismiss();
                                    S4.presentFragment(new gac(6, null));
                                    break;
                                }
                                break;
                            case 2:
                                m4aVar2.c2.setLoading(false);
                                break;
                            default:
                                m4aVar2.c2.setLoading(false);
                                break;
                        }
                    }
                });
            }
            alertDialog$Builder2.o();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:303:0x087d, code lost:
    
        if (r8.creator == false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x0879, code lost:
    
        if ((r10 instanceof org.telegram.tgnet.TLRPC.TL_chatParticipantCreator) == false) goto L272;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x04c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        nqb nqbVar;
        HashMap<String, String> hashMap;
        int i;
        String str;
        TLRPC.ChatParticipants chatParticipants;
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        byte b = 6;
        int i2 = 33;
        float f = 200.0f;
        long j2 = 0;
        byte b2 = 2;
        Uri uri = null;
        r12 = null;
        TLRPC.User user = null;
        uri = null;
        uri = null;
        uri = null;
        byte b3 = 0;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ce7 ce7Var = (ce7) this.b;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) this.c;
                TLRPC.TL_wallPaperSettings tL_wallPaperSettings = (TLRPC.TL_wallPaperSettings) this.d;
                jqb jqbVar = (jqb) this.e;
                File file = (File) this.f;
                String str2 = (String) this.h;
                if (ce7Var.J2 == null || ce7Var.K2.s == null || wallPaper == null) {
                    return;
                }
                wallPaper.settings = tL_wallPaperSettings;
                wallPaper.flags |= 4;
                jqbVar.c = wallPaper.slug;
                oqb oqbVar = jqbVar.p;
                if (oqbVar != null && ((nqbVar = jqbVar.q) != null ? nqbVar.y == jqbVar : oqbVar.j0 == jqbVar)) {
                    jqbVar.c();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(wallPaper);
                ce7Var.getMessagesStorage().q1(2, arrayList);
                TLRPC.PhotoSize x = tc4.x(wallPaper.document.thumbs, ep7.q5, false, null, false);
                if (x != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(x.location.volume_id);
                    sb.append("_");
                    ho5.z().O(Utilities.a(file.getAbsolutePath()) + "@100_100", ck9.l(sb, x.location.local_id, "@100_100"), io5.c(x, wallPaper.document));
                }
                ep7.e().k(ep7.i4, wallPaper.slug);
                ArrayList arrayList2 = ce7Var.K2.s;
                if (arrayList2 == null || jqbVar.n == 0) {
                    return;
                }
                arrayList2.add(Integer.valueOf(jf2.e(ce7Var.currentAccount).s(jqbVar.n, str2, jqbVar, null, null)));
                return;
            case 1:
                long j3 = 0;
                eaa eaaVar = (eaa) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                ArrayList arrayList6 = (ArrayList) this.f;
                ArrayList arrayList7 = (ArrayList) this.h;
                boolean z4 = true;
                eaaVar.getMessagesController().j4(arrayList3, true);
                eaaVar.getMessagesController().c4(arrayList4, true);
                eaaVar.getMessagesController().g4(arrayList5);
                int size = arrayList6.size();
                int i4 = 0;
                while (i4 < size) {
                    y57 y57Var = new y57(eaaVar.currentAccount, (TLRPC.Message) arrayList6.get(i4), false, z4);
                    long c1 = y57Var.c1();
                    if (c1 != j3 && (hashMap = y57Var.k.params) != null && !hashMap.containsKey("final") && (i4 == size - 1 || ((TLRPC.Message) arrayList6.get(i4 + 1)).grouped_id != c1)) {
                        y57Var.k.params.put("final", "1");
                    }
                    eaaVar.j0(j3, y57Var, true);
                    i4++;
                    z4 = true;
                    j3 = 0;
                }
                if (arrayList7 != null) {
                    for (int i5 = 0; i5 < arrayList7.size(); i5++) {
                        y57 y57Var2 = new y57(eaaVar.currentAccount, (TLRPC.Message) arrayList7.get(i5), false, true);
                        y57Var2.r1 = true;
                        eaaVar.j0(0L, y57Var2, true);
                    }
                    return;
                }
                return;
            case 2:
                ((di0) this.b).l((Activity) this.c, (k5) this.d, (TLRPC.InputStorePaymentPurpose) this.e, (List) this.f, (bnd) this.h, true);
                return;
            case 3:
                rv0 rv0Var = (rv0) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str3 = (String) this.h;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                String str4 = (String) this.f;
                kqb kqbVar = rv0Var.e;
                if (tLObject == null) {
                    if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            new e31(rv0Var, kqbVar).I(R.raw.error, sc6.M0(2131753113, null), gl.M2(pqb.v0(pqb.xj, kqbVar), sc6.a0(null, null, 2131753115, str4))).j();
                            return;
                        } else {
                            new e31(rv0Var, kqbVar).g0(tL_error, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject instanceof TLRPC.TL_urlAuthResultRequest) {
                    ps7.b(false, rv0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject, null, null, null, false, rv0Var);
                    return;
                } else if (tLObject instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ps7.b(false, rv0Var.N, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject, null, null, null, false, rv0Var);
                    return;
                } else {
                    if (tLObject instanceof TLRPC.TL_urlAuthResultDefault) {
                        ij.m0(rv0Var.getContext(), str3, false, true, true, false, 0L, null, null, null);
                        return;
                    }
                    return;
                }
            case 4:
                rv0 rv0Var2 = (rv0) this.b;
                File file2 = (File) this.f;
                hd hdVar = (hd) this.c;
                String str5 = (String) this.h;
                String str6 = (String) this.d;
                String str7 = (String) this.e;
                if (file2 == null) {
                    hdVar.b(500L);
                    return;
                } else {
                    int[] iArr = new int[11];
                    Utilities.e.c(new ht6(file2, iArr, new zb7((Object) rv0Var2, (Object) iArr, (Object) file2, (Object) hdVar, (Object) str5, (Object) str6, (Object) str7, (byte) 4), (byte) 28));
                    return;
                }
            case 5:
                TLObject tLObject2 = (TLObject) this.b;
                String[] strArr = (String[]) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                s76 s76Var = (s76) this.e;
                nx0 nx0Var = (nx0) this.f;
                kqb kqbVar2 = (kqb) this.h;
                if (tLObject2 instanceof TL_phone.exportedGroupCallInvite) {
                    String str8 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                    strArr[0] = str8;
                    if (str8.startsWith("https://")) {
                        str8 = str8.substring(8);
                    }
                    String str9 = str8;
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(220L);
                    AtomicBoolean atomicBoolean = new AtomicBoolean();
                    duration.addUpdateListener(new r81(frameLayout, atomicBoolean, s76Var, str9, (byte) 0));
                    duration.addListener(new c91(atomicBoolean, s76Var, str9));
                    duration.start();
                    new e31(nx0Var.F, kqbVar2).I(R.raw.linkbroken, sc6.M0(2131749221, null), sc6.M0(2131749222, null)).j();
                    return;
                }
                return;
            case 6:
                yf1 yf1Var = (yf1) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                ArrayList arrayList10 = (ArrayList) this.f;
                ff1 ff1Var = (ff1) this.h;
                TLRPC.Chat chat = yf1Var.f;
                yf1Var.a0 = channelParticipant;
                if (channelParticipant != null) {
                    if (channelParticipant.peer instanceof TLRPC.TL_peerUser) {
                        if (!fd2.T(chat)) {
                            TLRPC.ChatFull N0 = yf1Var.getMessagesController().N0(chat.id);
                            if (N0 != null && (chatParticipants = N0.participants) != null) {
                                int size2 = chatParticipants.participants.size();
                                while (b3 < size2) {
                                    TLRPC.ChatParticipant chatParticipant = N0.participants.participants.get(b3);
                                    i = i2;
                                    if (chatParticipant.user_id == channelParticipant.peer.user_id) {
                                        if (!(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                            break;
                                        }
                                    } else {
                                        i2 = i;
                                        b3++;
                                    }
                                }
                            }
                        } else {
                            ce7 messagesController = yf1Var.getMessagesController();
                            long j4 = channelParticipant.peer.user_id;
                            ej6 ej6Var = (ej6) messagesController.q1.f(chat.id);
                            TLRPC.ChannelParticipant channelParticipant2 = ej6Var == null ? null : (TLRPC.ChannelParticipant) ej6Var.f(j4);
                            if (channelParticipant2 != null && ((channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator) || channelParticipant2.admin_rights.manage_call)) {
                                i = 33;
                                break;
                            }
                        }
                    }
                    i = i2;
                    if (fd2.x(chat, channelParticipant, 6) || fd2.x(chat, channelParticipant, 7)) {
                        str = null;
                        b00.s(null, 2131745782, arrayList8, R.drawable.msg_block2, arrayList9);
                        arrayList10.add(Integer.valueOf(i));
                    } else {
                        str = null;
                    }
                    b00.s(str, 2131753714, arrayList8, R.drawable.msg_block, arrayList9);
                    arrayList10.add(35);
                }
                ff1Var.run();
                return;
            case 7:
                cv1 cv1Var = (cv1) this.b;
                eq1 eq1Var = (eq1) this.c;
                ec2 ec2Var = (ec2) this.d;
                String str10 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.e;
                CharacterStyle characterStyle = (CharacterStyle) this.f;
                eq1Var.c(false);
                gv5 L = gv5.L(cv1Var, ec2Var);
                ww9 ww9Var = new ww9(cv1Var.getParentActivity(), cv1Var.Ca);
                L.p = new fm1(ww9Var, b3);
                L.b(R.drawable.msg_copy, sc6.M0(2131751723, null), new om1(cv1Var, ww9Var, str10, (byte) 2), false);
                if (tLObject3 instanceof TLRPC.TL_payments_bankCardData) {
                    TLRPC.TL_payments_bankCardData tL_payments_bankCardData = (TLRPC.TL_payments_bankCardData) tLObject3;
                    ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList11 = tL_payments_bankCardData.open_urls;
                    int size3 = arrayList11.size();
                    int i6 = 0;
                    while (i6 < size3) {
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl = arrayList11.get(i6);
                        i6++;
                        TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl2 = tL_bankCardOpenUrl;
                        L.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl2.name, new lj1(cv1Var, tL_bankCardOpenUrl2, (byte) 9), false);
                        f = f;
                    }
                    float f2 = f;
                    if (!TextUtils.isEmpty(tL_payments_bankCardData.title)) {
                        L.k();
                        L.p(13, gl.M(f2), tL_payments_bankCardData.title);
                    }
                }
                ww9Var.e(L);
                ww9Var.f(ec2Var, characterStyle, null, false);
                cv1Var.showDialog(ww9Var);
                return;
            case 8:
                c cVar = (c) this.b;
                eqc eqcVar = (eqc) this.c;
                FrameLayout frameLayout2 = (FrameLayout) this.d;
                hy1 hy1Var = (hy1) this.e;
                RectF rectF = (RectF) this.f;
                ak9 ak9Var = (ak9) this.h;
                cVar.getClass();
                eqcVar.getLocationInWindow(new int[2]);
                frameLayout2.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hy1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r0[0]) - r2[0]);
                layoutParams.topMargin = Math.round((rectF.top + r0[1]) - r2[1]);
                hy1Var.setLayoutParams(layoutParams);
                hy1Var.post(new tb7((Object) cVar, (Object) frameLayout2, (Object) hy1Var, (Object) ak9Var, (Object) eqcVar, (byte) 20));
                return;
            case 9:
                final vy4 vy4Var = (vy4) this.b;
                hd hdVar2 = (hd) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                s87 s87Var = (s87) this.e;
                final gfc gfcVar = (gfc) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                hdVar2.dismiss();
                if (tLObject4 instanceof TL_stars.checkCanSendGiftResultOk) {
                    s87Var.run();
                    return;
                }
                if (!(tLObject4 instanceof TL_stars.checkCanSendGiftResultFail)) {
                    if (tL_error2 != null) {
                        new e31(vy4Var.c, vy4Var.J0).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, vy4Var.J0, vy4Var.getContext());
                alertDialog$Builder.a.S = sc6.M0(2131749689, null);
                alertDialog$Builder.a.U = y57.h0(((TL_stars.checkCanSendGiftResultFail) tLObject4).reason, false);
                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                final hd o = alertDialog$Builder.o();
                final dv3 dv3Var = o.n;
                if (dv3Var != null) {
                    dv3Var.setOnLinkPressListener(new r76() { // from class: ey4
                        @Override // r76
                        public final void a(ClickableSpan clickableSpan) {
                            o.dismiss();
                            gfc gfcVar2 = gfcVar;
                            if (gfcVar2 != null) {
                                gfcVar2.a(Boolean.FALSE);
                            }
                            vy4.this.dismiss();
                            clickableSpan.onClick(dv3Var);
                        }
                    });
                    return;
                }
                return;
            case 10:
                x55 x55Var = (x55) this.b;
                String str11 = (String) this.h;
                byte[] bArr = (byte[]) this.c;
                s45 s45Var = (s45) this.d;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
                u55 u55Var = (u55) this.f;
                org.telegram.ui.Wallet.c cVar2 = x55Var.b;
                if (!TextUtils.equals(str11, cVar2.x()) || !Arrays.equals(bArr, cVar2.D())) {
                    s45Var.a("Wallet or TON Connect session changed. Open the request again.");
                    return;
                }
                TL_wallet.tonConnectCloseSession tonconnectclosesession = new TL_wallet.tonConnectCloseSession();
                tonconnectclosesession.session_id = tonconnectsession.id;
                tonconnectclosesession.body = u55Var.c;
                x55Var.f.sendRequestTyped(tonconnectclosesession, new hc((byte) 0), new vu4(s45Var, b));
                return;
            case 11:
                x55 x55Var2 = (x55) this.b;
                String str12 = (String) this.h;
                gfc gfcVar2 = (gfc) this.c;
                t55 t55Var = (t55) this.d;
                z35 z35Var = (z35) this.e;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.f;
                if (str12 != null) {
                    gfcVar2.a(str12);
                    return;
                } else if (!x55Var2.A(t55Var) || x55Var2.i(t55Var)) {
                    gfcVar2.a("Request expired or wallet changed");
                    return;
                } else {
                    x55Var2.f.sendRequestTyped(sendtransfer, new hc((byte) 0), new rm1(x55Var2, gfcVar2, t55Var, z35Var, sendtransfer, (byte) 6));
                    return;
                }
            case 12:
                x55 x55Var3 = (x55) this.b;
                String str13 = (String) this.h;
                byte[] bArr2 = (byte[]) this.c;
                u55 u55Var2 = (u55) this.d;
                byte[] bArr3 = u55Var2.b;
                ze2 ze2Var = (ze2) this.e;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) this.f;
                org.telegram.ui.Wallet.c cVar3 = x55Var3.b;
                if (!TextUtils.equals(str13, cVar3.x()) || !Arrays.equals(bArr2, cVar3.D())) {
                    Arrays.fill(bArr3, (byte) 0);
                    ze2Var.a(null, "Wallet changed. Open the request again.");
                    return;
                }
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = new TL_wallet.inputTonConnectOauthSession();
                inputtonconnectoauthsession.session_id = tonconnectsession2.id;
                inputtonconnectoauthsession.challenge_answer = bArr3;
                inputtonconnectoauthsession.body = u55Var2.c;
                inputtonconnectoauthsession.proof = u55Var2.d;
                ze2Var.a(inputtonconnectoauthsession, null);
                return;
            case 13:
                x55 x55Var4 = (x55) this.b;
                t55 t55Var2 = (t55) this.c;
                z35 z35Var2 = (z35) this.d;
                s45 s45Var2 = (s45) this.e;
                JSONObject jSONObject = (JSONObject) this.f;
                String str14 = (String) this.h;
                if (!x55Var4.A(t55Var2) || x55Var4.i(t55Var2)) {
                    x55Var4.y(t55Var2, z35Var2, null, 0, "Request expired or wallet changed", s45Var2);
                    return;
                } else {
                    x55Var4.y(t55Var2, z35Var2, jSONObject, jSONObject != null ? -1 : 0, str14, s45Var2);
                    return;
                }
            case 14:
                k65 k65Var = (k65) this.b;
                int[] iArr2 = (int[]) this.c;
                TextView textView = (TextView) this.d;
                co1 co1Var = (co1) this.e;
                org.telegram.ui.Wallet.c cVar4 = (org.telegram.ui.Wallet.c) this.f;
                w55 w55Var = (w55) this.h;
                if (k65Var.e || k65Var.d) {
                    return;
                }
                iArr2[0] = 0;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                spannableStringBuilder.setSpan(new cc6(gl.M(80.0f), textView), 0, spannableStringBuilder.length(), 33);
                textView.setText(sc6.V(null, null, 2131742762, spannableStringBuilder));
                co1Var.run();
                WalletEngine2 walletEngine2 = cVar4.b;
                if (walletEngine2 != null) {
                    walletEngine2.previewTonConnect(w55Var, new x45((Object) k65Var, (Object) iArr2, (Object) cVar4, (Object) textView, (Object) w55Var, (Object) co1Var, (byte) 4));
                    return;
                }
                iArr2[0] = 3;
                textView.setText(sc6.M0(2131742609, null));
                co1Var.run();
                return;
            case 15:
                zd6 zd6Var = (zd6) this.b;
                String str15 = (String) this.h;
                String str16 = (String) this.c;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue = (TLRPC.TL_messageMediaVenue) this.d;
                TLRPC.TL_messageMediaVenue tL_messageMediaVenue2 = (TLRPC.TL_messageMediaVenue) this.e;
                Location location = (Location) this.f;
                me6.R.remove(zd6Var);
                zd6Var.K(str15, str16, tL_messageMediaVenue, tL_messageMediaVenue2, location);
                return;
            case 16:
                File file3 = (File) this.f;
                File file4 = (File) this.b;
                boolean[] zArr = (boolean[]) this.c;
                gfc gfcVar3 = (gfc) this.d;
                hd hdVar3 = (hd) this.e;
                boolean[] zArr2 = (boolean[]) this.h;
                String[] strArr2 = MediaController.W1;
                try {
                } catch (Exception e) {
                    e = e;
                    z = true;
                }
                try {
                } catch (Exception e2) {
                    e = e2;
                    z2 = false;
                    yc4.g(e, z);
                    z3 = z2;
                    if (z3) {
                    }
                    if (hdVar3 != null) {
                    }
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    String q0 = gl.q0(0, "jpg");
                    ContentValues contentValues = new ContentValues();
                    Uri contentUri = MediaStore.Images.Media.getContentUri("external_primary");
                    z = true;
                    contentValues.put("relative_path", new File(Environment.DIRECTORY_PICTURES, "Telegram") + File.separator);
                    contentValues.put("_display_name", q0);
                    contentValues.put("mime_type", "image/jpeg");
                    contentValues.put("mime_type", "image/jpeg");
                    Uri insert = a.b.getContentResolver().insert(contentUri, contentValues);
                    if (insert != null) {
                        OutputStream openOutputStream = a.b.getContentResolver().openOutputStream(insert);
                        if (openOutputStream != null) {
                            try {
                                MediaController.N0(file3, file4, openOutputStream, zArr);
                                z2 = !zArr[0];
                            } finally {
                            }
                        } else {
                            z2 = false;
                        }
                        if (openOutputStream != null) {
                            try {
                                openOutputStream.close();
                            } catch (Exception e3) {
                                e = e3;
                                yc4.g(e, z);
                                z3 = z2;
                                if (z3) {
                                }
                                if (hdVar3 != null) {
                                }
                            }
                        }
                        if (z2) {
                            uri = insert;
                        } else {
                            try {
                                a.b.getContentResolver().delete(insert, null, null);
                            } catch (Exception unused) {
                            }
                        }
                        z3 = z2;
                        if (z3 && gfcVar3 != null) {
                            gl.d3(new po6(gfcVar3, uri, b3));
                        }
                        if (hdVar3 != null) {
                            gl.d3(new no6(hdVar3, zArr2, (byte) 2));
                            return;
                        }
                        return;
                    }
                } else {
                    z = true;
                    File file5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Telegram");
                    file5.mkdirs();
                    File file6 = new File(file5, gl.q0(0, "jpg"));
                    if (!file6.exists()) {
                        file6.createNewFile();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file6);
                    try {
                        MediaController.N0(file3, file4, fileOutputStream, zArr);
                        fileOutputStream.close();
                        if (zArr[0]) {
                            file6.delete();
                        } else {
                            gl.d(file6.getAbsoluteFile());
                            uri = Uri.fromFile(file6);
                            z3 = true;
                            if (z3) {
                                gl.d3(new po6(gfcVar3, uri, b3));
                            }
                            if (hdVar3 != null) {
                            }
                        }
                    } finally {
                    }
                }
                z3 = false;
                if (z3) {
                }
                if (hdVar3 != null) {
                }
            case 17:
                o27 o27Var = (o27) this.c;
                String str17 = (String) this.h;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                ce7 ce7Var2 = (ce7) this.b;
                rg7 rg7Var = (rg7) this.f;
                v27 v27Var = o27Var.e;
                String str18 = v27Var.r0;
                if (str18 == null || !str18.equals(str17)) {
                    return;
                }
                if (tL_error3 == null) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject5;
                    if (!tL_contacts_resolvedPeer.users.isEmpty()) {
                        TLRPC.User user2 = tL_contacts_resolvedPeer.users.get(0);
                        ce7Var2.i4(user2, false, false);
                        rg7Var.n1(tL_contacts_resolvedPeer.users, null, true, true);
                        user = user2;
                    }
                }
                v27Var.R(user);
                v27Var.u0 = 0;
                return;
            case 18:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                Context context = (Context) this.c;
                kqb kqbVar3 = (kqb) this.d;
                d51 d51Var = (d51) this.e;
                r61 r61Var = (r61) this.f;
                Runnable runnable = (Runnable) this.h;
                if (tL_error4 != null) {
                    new e31(p11.a(context), kqbVar3).g0(tL_error4, false);
                    return;
                }
                d51Var.setLoading(false);
                r61Var.dismiss();
                ks2.v(null, 2131746674, new e31(p11.a(context), kqbVar3), R.raw.chats_infotip, 36);
                runnable.run();
                return;
            case 19:
                ce7 ce7Var3 = (ce7) this.b;
                hd hdVar4 = (hd) this.c;
                fq1 fq1Var = (fq1) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                e eVar = (e) this.f;
                Bundle bundle = (Bundle) this.h;
                if (hdVar4 != null) {
                    try {
                        hdVar4.dismiss();
                    } catch (Exception e4) {
                        yc4.g(e4, true);
                    }
                }
                if (fq1Var != null) {
                    fq1Var.c(false);
                }
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject6;
                ce7Var3.j4(messages_messages.users, false);
                ce7Var3.c4(messages_messages.chats, false);
                ce7Var3.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                eVar.presentFragment(new cv1(bundle), true);
                return;
            case 20:
                go7 go7Var = (go7) this.b;
                gv5 gv5Var = (gv5) this.c;
                y57 y57Var3 = (y57) this.d;
                String str19 = (String) this.h;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) this.e;
                ww9 ww9Var2 = (ww9) this.f;
                gv5Var.y0 = true;
                if (!TextUtils.isEmpty(y57Var3.z)) {
                    str19 = y57Var3.z.toString();
                } else if (!TextUtils.isEmpty(y57Var3.v)) {
                    str19 = y57Var3.v.toString();
                }
                String str20 = str19;
                gl.G(go7Var.a.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str20.length() > 21 ? str20.substring(0, 21).concat("...") : str20, str20, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                ww9Var2.dismiss();
                return;
            case 21:
                go7 go7Var2 = (go7) this.b;
                dt1 dt1Var = (dt1) this.c;
                s76 s76Var2 = (s76) this.d;
                String str21 = (String) this.h;
                TLObject tLObject7 = (TLObject) this.e;
                CharacterStyle characterStyle2 = (CharacterStyle) this.f;
                dt1Var.c(false);
                zn7 zn7Var = go7Var2.a;
                if (zn7Var.getParentActivity() != null) {
                    gv5 L2 = gv5.L(zn7Var, s76Var2);
                    ww9 e5 = go7Var2.e(L2);
                    L2.b(R.drawable.msg_copy, sc6.M0(2131751723, null), new do7(go7Var2, e5, str21, b2), false);
                    if (tLObject7 instanceof TLRPC.TL_payments_bankCardData) {
                        TLRPC.TL_payments_bankCardData tL_payments_bankCardData2 = (TLRPC.TL_payments_bankCardData) tLObject7;
                        ArrayList<TLRPC.TL_bankCardOpenUrl> arrayList12 = tL_payments_bankCardData2.open_urls;
                        int size4 = arrayList12.size();
                        int i7 = 0;
                        while (i7 < size4) {
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl3 = arrayList12.get(i7);
                            i7++;
                            TLRPC.TL_bankCardOpenUrl tL_bankCardOpenUrl4 = tL_bankCardOpenUrl3;
                            L2.b(R.drawable.msg_payment_card, tL_bankCardOpenUrl4.name, new an7(go7Var2, tL_bankCardOpenUrl4, (byte) 5), false);
                        }
                        if (!TextUtils.isEmpty(tL_payments_bankCardData2.title)) {
                            L2.k();
                            L2.p(13, gl.M(200.0f), tL_payments_bankCardData2.title);
                        }
                    }
                    go7Var2.h(e5, L2, s76Var2, characterStyle2, null);
                    return;
                }
                return;
            case 22:
                ((z28) this.b).x1((TLRPC.TL_error) this.c, (String) this.h, (h28) this.d, (TLObject) this.e, (TL_account.sendVerifyPhoneCode) this.f);
                return;
            case 23:
                a();
                return;
            case 24:
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.b;
                Context context2 = (Context) this.c;
                kqb kqbVar4 = (kqb) this.d;
                byte[] bArr4 = (byte[]) this.e;
                e eVar2 = (e) this.f;
                ep9 ep9Var = (ep9) this.h;
                xd9 xd9Var = new xd9(context2, kqbVar4, 0L, bArr4);
                xd9Var.J0(tL_channels_sponsoredMessageReportResultChooseOption);
                xd9Var.u1 = new hba(eVar2, context2, kqbVar4, ep9Var);
                xd9Var.show();
                return;
            case 25:
                wv9 wv9Var = (wv9) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                ArrayList arrayList16 = (ArrayList) this.f;
                uv9 uv9Var = (uv9) this.h;
                wv9Var.k = false;
                wv9Var.l = true;
                int i8 = wv9Var.a;
                ce7.s1(i8).j4(arrayList13, true);
                ce7.s1(i8).c4(arrayList14, true);
                vl.g(i8).d(arrayList15);
                ArrayList arrayList17 = wv9Var.c;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                wv9Var.l();
                if (wv9Var.m) {
                    return;
                }
                uv9Var.run();
                return;
            case 26:
                wv9 wv9Var2 = (wv9) this.b;
                ArrayList arrayList18 = (ArrayList) this.c;
                ArrayList arrayList19 = (ArrayList) this.d;
                ArrayList arrayList20 = (ArrayList) this.e;
                ArrayList arrayList21 = (ArrayList) this.f;
                ej6 ej6Var2 = (ej6) this.h;
                ArrayList arrayList22 = wv9Var2.c;
                ArrayList arrayList23 = wv9Var2.i;
                int i9 = wv9Var2.a;
                ce7.s1(i9).j4(arrayList18, true);
                ce7.s1(i9).c4(arrayList19, true);
                vl.g(i9).d(arrayList20);
                for (int i10 = 0; i10 < arrayList21.size(); i10++) {
                    wv9Var2.i(((Long) arrayList21.get(i10)).longValue());
                }
                for (int i11 = 0; i11 < ej6Var2.m(); i11++) {
                    long j5 = ej6Var2.j(i11);
                    y57 y57Var4 = new y57(wv9Var2.a, (TLRPC.Message) ej6Var2.n(i11), null, null, null, null, null, false, false, 0L, false, false, true, 0);
                    for (int i12 = 0; i12 < arrayList23.size(); i12++) {
                        vv9 vv9Var = (vv9) arrayList23.get(i12);
                        if (vv9Var.a == j5) {
                            vv9Var.c = y57Var4.e1();
                            vv9Var.d = y57Var4;
                        }
                    }
                    for (int i13 = 0; i13 < arrayList22.size(); i13++) {
                        vv9 vv9Var2 = (vv9) arrayList22.get(i13);
                        if (vv9Var2.a == j5) {
                            vv9Var2.c = y57Var4.e1();
                            vv9Var2.d = y57Var4;
                        }
                    }
                }
                wv9Var2.k();
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                eaa eaaVar2 = (eaa) this.b;
                String str22 = (String) this.h;
                String str23 = (String) this.c;
                String str24 = (String) this.d;
                ArrayList arrayList24 = (ArrayList) this.e;
                t6b t6bVar = (t6b) this.f;
                z9a z9aVar = new z9a(eaaVar2);
                z9aVar.f = str22;
                z9aVar.e = str23;
                z9aVar.g = str24;
                HashMap hashMap2 = new HashMap();
                int size5 = arrayList24.size();
                while (i3 < size5) {
                    w9a w9aVar = (w9a) arrayList24.get(i3);
                    File file7 = new File(w9aVar.a);
                    if (file7.exists()) {
                        long length = file7.length();
                        if (length != j2) {
                            j = j2;
                            z9aVar.h += length;
                            z9aVar.d.add(w9aVar);
                            z9aVar.a.put(w9aVar.a, w9aVar);
                            hashMap2.put(w9aVar.a, z9aVar);
                            i3++;
                            j2 = j;
                        }
                    }
                    j = j2;
                    if (i3 == 0) {
                        gl.d3(new jz9(t6bVar, (byte) 15));
                        return;
                    } else {
                        i3++;
                        j2 = j;
                    }
                }
                gl.d3(new xq7((Object) eaaVar2, (Object) z9aVar, (Object) hashMap2, (Object) str23, (Object) t6bVar, (byte) 22));
                return;
        }
    }

    public /* synthetic */ ga7(rv0 rv0Var, File file, hd hdVar, String str, String str2, String str3) {
        this.a = (byte) 4;
        this.b = rv0Var;
        this.f = file;
        this.c = hdVar;
        this.h = str;
        this.d = str2;
        this.e = str3;
    }

    public /* synthetic */ ga7(z28 z28Var, TLRPC.TL_error tL_error, String str, h28 h28Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        this.a = (byte) 22;
        this.b = z28Var;
        this.c = tL_error;
        this.h = str;
        this.d = h28Var;
        this.e = tLObject;
        this.f = sendverifyphonecode;
    }

    public /* synthetic */ ga7(File file, File file2, boolean[] zArr, gfc gfcVar, hd hdVar, boolean[] zArr2) {
        this.a = (byte) 16;
        this.f = file;
        this.b = file2;
        this.c = zArr;
        this.d = gfcVar;
        this.e = hdVar;
        this.h = zArr2;
    }

    public /* synthetic */ ga7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }

    public /* synthetic */ ga7(Object obj, Object obj2, Object obj3, String str, TLObject tLObject, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = str;
        this.e = tLObject;
        this.f = obj4;
    }

    public /* synthetic */ ga7(Object obj, String str, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.h = str;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
