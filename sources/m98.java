// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.widget.ImageView;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m98(nn8 nn8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 13;
        this.b = nn8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:251:0x07e0, code lost:
    
        if (r10 != 2) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x07ea, code lost:
    
        if (r10 == 3) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x07f0, code lost:
    
        if (r1.Q == 2) goto L229;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:210:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x082c  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x084d A[LOOP:4: B:274:0x0848->B:276:0x084d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0857 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0804  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        EditTextBoldCursor[] editTextBoldCursorArr;
        int i4;
        TLRPC.TL_availableReaction tL_availableReaction;
        boolean[] zArr;
        float f;
        ImageReceiver imageReceiver;
        TLRPC.TL_availableReaction tL_availableReaction2;
        pn pnVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        r6 = null;
        r6 = null;
        gx1 gx1Var = null;
        char c = 1;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                uab uabVar = (uab) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                String str = (String) this.d;
                e T = LaunchActivity.T();
                x51 x51Var = uabVar != null ? (x51) uabVar.run() : null;
                if (x51Var == null) {
                    x51Var = T != null ? x51.b0(T) : x51.Y();
                }
                TLRPC.Document document3 = starGift.getDocument();
                q51 q = document3 != null ? x51Var.q(document3, str) : x51Var.Q(R.raw.contact_check, 36, str);
                q.u = true;
                q.j();
                break;
            case 1:
                ((ga8) this.b).p0((TLObject) this.d, (TLRPC.TL_error) this.c);
                break;
            case 2:
                rh8 rh8Var = (rh8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                rh8Var.I1();
                if (tL_error == null) {
                    kic kicVar = (kic) tLObject;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rh8Var.getParentActivity());
                    alertDialog$Builder.a.X = qo6.a0("RestoreEmailSent", null, 2131745641, kicVar.email_pattern);
                    alertDialog$Builder.a.V = qo6.M0(2131745639, null);
                    alertDialog$Builder.j(qo6.M0(2131747396, null), new tt6(rh8Var, kicVar, (byte) 20));
                    Dialog showDialog = rh8Var.showDialog(alertDialog$Builder.a);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    rh8Var.X1(qo6.M0(R.string.AppName, null), qo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? qo6.G(intValue, "Seconds", new Object[0]) : qo6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    rh8Var.X1(qo6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
            case 3:
                ((us4) this.b).X(((TLRPC.TL_error) this.c).text, (String) this.d);
                break;
            case 4:
                hh8 hh8Var = (hh8) this.b;
                byte[] bArr = (byte[]) this.c;
                String str2 = (String) this.d;
                SecureRandom secureRandom = Utilities.b;
                rh8 rh8Var2 = hh8Var.e;
                secureRandom.setSeed(rh8Var2.N.secure_random);
                dvc dvcVar = new dvc();
                TL_account.Password password = rh8Var2.N;
                n6c n6cVar = password.current_algo;
                if (n6cVar instanceof o6c) {
                    dvcVar.password = c6h.d(bArr, password.srp_id, password.srp_B, (o6c) n6cVar);
                }
                dvcVar.new_settings = new TL_account.passwordInputSettings();
                byte[] r1 = rh8.r1();
                rh8Var2.g1 = r1;
                rh8Var2.f1 = Utilities.g(Utilities.o(32L, r1));
                w7c w7cVar = rh8Var2.N.new_secure_algo;
                if (w7cVar instanceof x7c) {
                    x7c x7cVar = (x7c) w7cVar;
                    byte[] m = Utilities.m(an.k1(str2), x7cVar.salt);
                    rh8Var2.i1 = m;
                    byte[] bArr2 = new byte[32];
                    System.arraycopy(m, 0, bArr2, 0, 32);
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(rh8Var2.i1, 32, bArr3, 0, 16);
                    byte[] bArr4 = rh8Var2.g1;
                    Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
                    dvcVar.new_settings.new_secure_settings = new g8c();
                    TL_account.passwordInputSettings passwordinputsettings = dvcVar.new_settings;
                    g8c g8cVar = passwordinputsettings.new_secure_settings;
                    g8cVar.secure_algo = x7cVar;
                    g8cVar.secure_secret = rh8Var2.g1;
                    g8cVar.secure_secret_id = rh8Var2.f1;
                    passwordinputsettings.flags |= 4;
                }
                i = ((e) rh8Var2).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(dvcVar, new eh8(hh8Var, objArr == true ? 1 : 0));
                break;
            case 5:
                nh8 nh8Var = (nh8) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                ovc ovcVar = (ovc) this.d;
                int i5 = nh8Var.P;
                rh8 rh8Var3 = nh8Var.U;
                rh8Var3.I1();
                nh8Var.N = false;
                if (tL_error2 == null) {
                    nh8Var.r();
                    nh8Var.q();
                    rh8Var3.F1.c(rh8Var3.I, (String) rh8Var3.w1.get("phone"), null, null, null, null, null, null, null, null, new hg8(rh8Var3, (byte) 6), null);
                    break;
                } else {
                    nh8Var.O = tL_error2.text;
                    if (i5 == 3) {
                        int i6 = nh8Var.Q;
                        i2 = 4;
                        if (i6 != 4) {
                        }
                        nh8Var.p();
                        if (i5 == 2) {
                            an.D3(true);
                            e38.e().a(nh8Var, e38.p4);
                        } else if (i5 == 3) {
                            an.C3(true);
                            e38.e().a(nh8Var, e38.q4);
                        }
                        nh8Var.M = true;
                        if (i5 != 3) {
                            i4 = ((e) rh8Var3).currentAccount;
                            dl.c0(i4, tL_error2, rh8Var3, ovcVar, new Object[0]);
                        }
                        rh8Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                            i3 = 0;
                            while (true) {
                                editTextBoldCursorArr = nh8Var.d;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    editTextBoldCursorArr[0].requestFocus();
                                    break;
                                } else {
                                    editTextBoldCursorArr[i3].setText("");
                                    i3++;
                                }
                            }
                        } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                            nh8Var.c(true);
                            rh8Var3.V1(null, 0, true);
                            break;
                        }
                    } else {
                        i2 = 4;
                    }
                    if (i5 == 2) {
                        int i7 = nh8Var.Q;
                        if (i7 != i2) {
                        }
                        nh8Var.p();
                        if (i5 == 2) {
                        }
                        nh8Var.M = true;
                        if (i5 != 3) {
                        }
                        rh8Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        i3 = 0;
                        while (true) {
                            editTextBoldCursorArr = nh8Var.d;
                            if (i3 >= editTextBoldCursorArr.length) {
                            }
                            editTextBoldCursorArr[i3].setText("");
                            i3++;
                        }
                    }
                    if (i5 == i2) {
                        break;
                    }
                    if (i5 == 2) {
                    }
                    nh8Var.M = true;
                    if (i5 != 3) {
                    }
                    rh8Var3.Y1(true, false);
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    i3 = 0;
                    while (true) {
                        editTextBoldCursorArr = nh8Var.d;
                        if (i3 >= editTextBoldCursorArr.length) {
                        }
                        editTextBoldCursorArr[i3].setText("");
                        i3++;
                    }
                }
                break;
            case 6:
                p pVar = (p) this.b;
                TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = (TLRPC.TL_payments_validatedRequestedInfo) this.c;
                y18 y18Var = (y18) this.d;
                pVar.getClass();
                pVar.I0 = tL_payments_validatedRequestedInfo;
                y18Var.run();
                pVar.R0(false);
                pVar.V0(true, false);
                break;
            case 7:
                ((p) this.b).H0((TLRPC.TL_error) this.c, (TLMethod) this.d);
                break;
            case 8:
                ((p) this.b).C0((TLRPC.TL_error) this.c, (yed) this.d);
                break;
            case 9:
                ((p) this.b).u0((TL_account.Password) this.c, (byte[]) this.d);
                break;
            case 10:
                lm8 lm8Var = (lm8) this.b;
                jm9 jm9Var = (jm9) this.c;
                View view = (View) this.d;
                fn8 fn8Var = lm8Var.a;
                fn8Var.Y2 = true;
                en8 en8Var = fn8Var.s1;
                ImageReceiver imageReceiver2 = fn8Var.P2;
                boolean[] zArr2 = {false};
                rpb rpbVar = fn8Var.i0;
                rpbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new om(rpbVar, (byte) 2)).setDuration(150L).start();
                int M = an.M(8.0f);
                rpb rpbVar2 = new rpb(fn8Var.getContext(), fn8Var.b1);
                fn8Var.i0 = rpbVar2;
                rpbVar2.setPadding(M, M, M, M);
                fn8Var.h0.addView(fn8Var.i0, tzg.e(40, 40, 3));
                pn pnVar2 = fn8Var.S2;
                if (pnVar2 != null) {
                    pnVar2.o(fn8Var);
                    fn8Var.S2 = null;
                }
                rn rnVar = fn8Var.Q2;
                if (rnVar != null) {
                    rnVar.d(fn8Var);
                    fn8Var.Q2 = null;
                }
                fn8Var.T2 = false;
                if (jm9Var.g != 0) {
                    fn8Var.T2 = true;
                    pn pnVar3 = new pn(2, fn8Var.g2, jm9Var.g);
                    fn8Var.S2 = pnVar3;
                    pnVar3.b(fn8Var);
                } else if (jm9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(fn8Var.g2).r.get(jm9Var.f)) != null) {
                    fn8Var.R2.X(null, null, oz5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document4 = tL_availableReaction.around_animation;
                    String a = fm9.a();
                    oz5 b = oz5.b(document4);
                    zArr = zArr2;
                    f = 0.0f;
                    imageReceiver2.c0(b, a, null, null, null, 0);
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().J(0, false, true);
                    }
                    fn8Var.i0.setReaction(jm9Var);
                    if (fn8Var.h1) {
                        TL_stories.StoryItem storyItem2 = en8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = en8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            storyViews.reactions_count++;
                            mm9.b(null, storyItem3.sent_reaction, storyViews);
                            fn8Var.c1(true);
                        }
                    }
                    if (jm9Var.g != 0 && (pnVar = fn8Var.i0.f) != null) {
                        rn a2 = rn.a(pnVar, false, true);
                        fn8Var.Q2 = a2;
                        a2.f(fn8Var);
                    }
                    fn8Var.w1.i0(fn8Var.f1, en8Var.a, jm9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    fn8Var.getLocationInWindow(iArr2);
                    fn8Var.a3 = iArr[0] - iArr2[0];
                    fn8Var.b3 = iArr[1] - iArr2[1];
                    fn8Var.c3 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    fn8Var.Z2 = f;
                    fn8Var.invalidate();
                    rpb rpbVar3 = fn8Var.i0;
                    rpbVar3.setAllowDrawReaction(false);
                    imageReceiver = rpbVar3.e;
                    if (jm9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) q57.e0(mfe.w0).r.get(jm9Var.f)) != null) {
                        imageReceiver.c0(oz5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.L(0);
                    }
                    ofFloat.addUpdateListener(new gm(lm8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(lm8Var, zArr, rpbVar3, (byte) 10));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    fn8Var.Q0(false);
                    break;
                }
                zArr = zArr2;
                f = 0.0f;
                fn8Var.i0.setReaction(jm9Var);
                if (fn8Var.h1) {
                }
                if (jm9Var.g != 0) {
                    rn a22 = rn.a(pnVar, false, true);
                    fn8Var.Q2 = a22;
                    a22.f(fn8Var);
                }
                fn8Var.w1.i0(fn8Var.f1, en8Var.a, jm9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                fn8Var.getLocationInWindow(iArr22);
                fn8Var.a3 = iArr3[0] - iArr22[0];
                fn8Var.b3 = iArr3[1] - iArr22[1];
                fn8Var.c3 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                fn8Var.Z2 = f;
                fn8Var.invalidate();
                rpb rpbVar32 = fn8Var.i0;
                rpbVar32.setAllowDrawReaction(false);
                imageReceiver = rpbVar32.e;
                if (jm9Var.g == 0) {
                    imageReceiver.c0(oz5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver.L(0);
                }
                ofFloat2.addUpdateListener(new gm(lm8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(lm8Var, zArr, rpbVar32, (byte) 10));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                fn8Var.Q0(false);
                break;
            case 11:
                zob zobVar = (zob) this.b;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.c;
                qhe qheVar = (qhe) this.d;
                for (int i8 = 0; i8 < zobVar.i.size(); i8++) {
                    vh7 vh7Var = (vh7) zobVar.i.get(i8);
                    if (vh7Var != null && (storyItem = vh7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        qheVar.a(document2);
                        break;
                    }
                }
                qheVar.a(null);
                break;
            case 12:
                an8 an8Var = (an8) this.b;
                ua3 ua3Var = (ua3) this.c;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.d;
                fn8 fn8Var2 = an8Var.x;
                dl.P(fn8Var2.getContext(), null, ua3Var, new fl8((Object) an8Var, (Object) storyItem5, (Object) ua3Var, (byte) (c == true ? 1 : 0)));
                an8 an8Var2 = fn8Var2.X0;
                if (an8Var2 != null) {
                    an8Var2.a();
                    break;
                }
                break;
            case 13:
                nn8 nn8Var = (nn8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error3 == null) {
                    nn8Var.q1 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull P0 = kq7.w1(nn8Var.a).P0(nn8Var.o1);
                    if (P0 != null) {
                        P0.exported_invite = nn8Var.q1;
                    }
                    nn8Var.n1.setLink(nn8Var.q1.link);
                }
                nn8Var.p1 = false;
                break;
            case 14:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                qq8 qq8Var = (qq8) this.d;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.E4.e0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.l2(true, true);
                an.r(qq8Var);
                an.i3(qq8Var, 800L);
                break;
            case 15:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                qz5 qz5Var = (qz5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                qz5Var.a();
                if (str3.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = (byte) 2;
                    photoViewer2.z4 = str3;
                    break;
                }
                break;
            case 16:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                kr8 kr8Var = (kr8) this.d;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                if (!zArr3[0]) {
                    ImageView imageView = photoViewer3.A3;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    SurfaceView surfaceView = photoViewer3.G2;
                    if (surfaceView != null) {
                        surfaceView.setVisibility(4);
                    }
                    zArr3[0] = true;
                    kr8Var.run();
                    break;
                }
                break;
            case 17:
                jt8 jt8Var = (jt8) this.b;
                jt8 jt8Var2 = (jt8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = jt8Var.d;
                if (photoViewer4.H != null && jt8Var2 == photoViewer4.H8) {
                    photoViewer4.H8 = null;
                    photoViewer4.A8 = iArr4[5];
                    photoViewer4.s8 = iArr4[4];
                    photoViewer4.t8 = iArr4[7];
                    float f2 = photoViewer4.q8 / 8;
                    PhotoViewer photoViewer5 = jt8Var.d;
                    photoViewer4.B8 = (long) ((f2 * photoViewer5.s8) / 1000.0f);
                    boolean z = photoViewer5.u8;
                    PhotoViewer photoViewer6 = jt8Var.d;
                    if (z) {
                        photoViewer6.l8 = iArr4[8];
                        photoViewer6.T2();
                        if (jt8Var.d.i8 > jt8Var.d.j8 - 1) {
                            PhotoViewer photoViewer7 = jt8Var.d;
                            photoViewer7.i8 = photoViewer7.j8 - 1;
                        }
                        PhotoViewer photoViewer8 = jt8Var.d;
                        if (!photoViewer8.L4) {
                            mje mjeVar = photoViewer8.n1;
                            boolean z2 = photoViewer8.j8 > 1;
                            PhotoViewer photoViewer9 = jt8Var.d;
                            mjeVar.a(Math.min(photoViewer9.o8, jt8Var.d.p8), z2, photoViewer9.r);
                        }
                        if (a41.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(jt8Var.d.j8);
                            sb.append(" w = ");
                            sb.append(jt8Var.d.m8);
                            sb.append(" h = ");
                            sb.append(jt8Var.d.n8);
                            sb.append(" r = ");
                            w50.q(jt8Var.d.l8, sb);
                        }
                        jt8Var.d.Y7.invalidate();
                    } else {
                        if (!photoViewer6.L4) {
                            photoViewer6.n1.a(Math.min(photoViewer6.o8, jt8Var.d.p8), false, photoViewer6.r);
                        }
                        jt8Var.d.j8 = 0;
                    }
                    jt8Var.d.Q2();
                    jt8Var.d.K2();
                    break;
                }
                break;
            case 18:
                pw pwVar = (pw) this.b;
                String str4 = (String) this.d;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.c;
                ht8 ht8Var = (ht8) pwVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + ht8Var.x).put("platform", "DESKTOP"))).put("videoId", ht8Var.x).toString().getBytes("UTF-8"));
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byte[] bArr5 = new byte[10240];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = inputStream.read(bArr5);
                        if (read == -1) {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            JSONObject optJSONObject2 = d6h.c(byteArrayOutputStream.toString("UTF-8")).optJSONObject("storyboards");
                            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) != null && (optString = optJSONObject.optString("spec")) != null) {
                                if (ht8Var.L == 0) {
                                    ht8Var.s = optString;
                                    break;
                                } else {
                                    ht8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr5, 0, read);
                        }
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
                break;
            case 19:
                qw8 qw8Var = (qw8) this.b;
                nme nmeVar = (nme) this.c;
                ake akeVar = (ake) this.d;
                cx4 cx4Var = qw8Var.c;
                cx4Var.getClass();
                nmeVar.t0(new pme(akeVar, cx4Var));
                break;
            case 20:
                fz8 fz8Var = (fz8) this.b;
                rx1 rx1Var = (rx1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                vh7 vh7Var2 = fz8Var.L;
                byte[] bArr6 = pollAnswer.option;
                if (vh7Var2 != null && (message = vh7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    vh7.E0(message);
                    gx1Var = new gx1();
                    gx1Var.a = vh7Var2;
                    gx1Var.b = -1;
                    gx1Var.c = -1;
                    gx1Var.h = true;
                    gx1Var.e = bArr6;
                    gx1Var.f();
                }
                rx1Var.tc(vh7Var2, gx1Var);
                fz8Var.b(false);
                break;
            case 21:
                sz8 sz8Var = (sz8) this.b;
                rz8 rz8Var = (rz8) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (sz8Var.isShowing()) {
                    sz8Var.t1.remove(rz8Var);
                    if (tLObject3 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject3;
                        kq7.w1(sz8Var.a).q4(tL_messages_votesList.users, false);
                        rz8Var.b.addAll(tL_messages_votesList.votes);
                        rz8Var.c = tL_messages_votesList.next_offset;
                        sz8Var.z0(null);
                        sz8Var.l1.X(true);
                        break;
                    }
                }
                break;
            case 22:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                premiumPreviewFragment.getClass();
                if (tL_error4 != null) {
                    x51.e0(tL_error4);
                    break;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolTrue)) {
                    ayb.v(null, 2131743328, x51.b0(premiumPreviewFragment), null);
                    break;
                }
                break;
            case 23:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                HashSet hashSet = (HashSet) this.d;
                RectF rectF = ProfileActivity.o7;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    TLRPC.User user = (TLRPC.User) arrayList.get(i9);
                    if (!hashSet.contains(Long.valueOf(user.id))) {
                        TLRPC.ChatFull chatFull = profileActivity.y2;
                        if (chatFull.participants == null) {
                            chatFull.participants = new TLRPC.TL_chatParticipants();
                        }
                        if (yg2.T(profileActivity.I2)) {
                            TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant = new TLRPC.TL_chatChannelParticipant();
                            TLRPC.TL_channelParticipant tL_channelParticipant = new TLRPC.TL_channelParticipant();
                            tL_chatChannelParticipant.channelParticipant = tL_channelParticipant;
                            tL_channelParticipant.inviter_id = profileActivity.getUserConfig().e();
                            tL_chatChannelParticipant.channelParticipant.peer = new TLRPC.TL_peerUser();
                            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
                            channelParticipant.peer.user_id = user.id;
                            channelParticipant.date = profileActivity.getConnectionsManager().getCurrentTime();
                            tL_chatChannelParticipant.user_id = user.id;
                            profileActivity.y2.participants.participants.add(tL_chatChannelParticipant);
                        } else {
                            TLRPC.TL_chatParticipant tL_chatParticipant = new TLRPC.TL_chatParticipant();
                            tL_chatParticipant.user_id = user.id;
                            tL_chatParticipant.inviter_id = mfe.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.y2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.y2.participants_count++;
                        profileActivity.getMessagesController().p4(user, false, false);
                    }
                }
                profileActivity.w4(true, false);
                break;
            case 24:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str5 = (String) this.d;
                String str6 = (String) this.c;
                RectF rectF2 = ProfileActivity.o7;
                if (an.g(str5)) {
                    x51.b0(profileActivity2).i(str6).j();
                    break;
                }
                break;
            case 25:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                kt1 kt1Var = (kt1) this.c;
                rx1 rx1Var2 = (rx1) this.d;
                RectF rectF3 = ProfileActivity.o7;
                sb2 sb2Var = kt1Var.e;
                ViewGroup viewGroup = (ViewGroup) rx1Var2.fragmentView;
                RectF rectF4 = ipe.h;
                ipe.c(sb2Var, viewGroup, rectF4);
                profileActivity3.y6 = rectF4.left;
                profileActivity3.j2();
                break;
            case 26:
                x51.D((ui1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                break;
            case 27:
                uya uyaVar = (uya) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                uyaVar.M = -1;
                if (tL_error5 != null) {
                    x51.b0(eVar).g0(tL_error5, false);
                    break;
                }
                break;
            case 28:
                kb9 kb9Var = (kb9) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                r85 r85Var = (r85) this.d;
                if (!kb9Var.d && savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                    r85Var.d(false, true);
                    kb9Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved = !savedStarGift.unsaved;
                r85Var.i(savedStarGift, true, kb9Var.d);
                kb9Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                xed xedVar = new xed();
                xedVar.stargift = kb9Var.e.h(savedStarGift);
                xedVar.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(kb9Var.b).sendRequest(xedVar, null);
                break;
            default:
                kb9 kb9Var2 = (kb9) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                y66 y66Var = (y66) this.d;
                uya uyaVar2 = kb9Var2.a;
                uyaVar2.e.k(kb9Var2.e.d, savedStarGift2);
                y66Var.v();
                uyaVar2.r();
                TL_stars.TL_starGiftCollection c2 = uyaVar2.e.c(kb9Var2.e.d);
                if (c2 != null) {
                    x51.b0(uyaVar2.a).R(savedStarGift2.gift.getDocument(), an.X2(qo6.a0(null, null, 2131749914, geb.s1(savedStarGift2.gift), c2.title))).j();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ m98(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }

    public /* synthetic */ m98(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
