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
import org.telegram.tlgen.TLMethod_account_updatePasswordSettings;
import org.telegram.tlgen.TLMethod_account_verifyPhone;
import org.telegram.tlgen.TLMethod_payments_saveStarGift;
import org.telegram.tlgen.TLMethod_payments_sendPaymentForm;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r98(rn8 rn8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 13;
        this.b = rn8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    /* JADX WARN: Code restructure failed: missing block: B:251:0x07e1, code lost:
    
        if (r10 != 2) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x07eb, code lost:
    
        if (r10 == 3) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x07f1, code lost:
    
        if (r1.Q == 2) goto L229;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:210:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x084e A[LOOP:4: B:274:0x0849->B:276:0x084e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0858 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0805  */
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
        rn rnVar;
        TL_stories.StoryItem storyItem;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        TLRPC.Document document2;
        JSONObject optJSONObject;
        String optString;
        TLRPC.Message message;
        r6 = null;
        r6 = null;
        nx1 nx1Var = null;
        char c = 1;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                cbb cbbVar = (cbb) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                String str = (String) this.d;
                e T = LaunchActivity.T();
                d61 d61Var = cbbVar != null ? (d61) cbbVar.run() : null;
                if (d61Var == null) {
                    d61Var = T != null ? d61.b0(T) : d61.Y();
                }
                TLRPC.Document document3 = starGift.getDocument();
                w51 q = document3 != null ? d61Var.q(document3, str) : d61Var.Q(R.raw.contact_check, 36, str);
                q.u = true;
                q.j();
                break;
            case 1:
                ((la8) this.b).o0((TLObject) this.d, (TLRPC.TL_error) this.c);
                break;
            case 2:
                wh8 wh8Var = (wh8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                wh8Var.I1();
                if (tL_error == null) {
                    TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wh8Var.getParentActivity());
                    alertDialog$Builder.a.X = xo6.a0("RestoreEmailSent", null, 2131745638, tL_auth_passwordRecovery.email_pattern);
                    alertDialog$Builder.a.V = xo6.M0(2131745636, null);
                    alertDialog$Builder.j(xo6.M0(2131747393, null), new wu6(wh8Var, tL_auth_passwordRecovery, (byte) 19));
                    Dialog showDialog = wh8Var.showDialog(alertDialog$Builder.a);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        break;
                    }
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    wh8Var.X1(xo6.M0(R.string.AppName, null), xo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? xo6.G(intValue, "Seconds", new Object[0]) : xo6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    wh8Var.X1(xo6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
            case 3:
                ((ct4) this.b).g0(((TLRPC.TL_error) this.c).text, (String) this.d);
                break;
            case 4:
                mh8 mh8Var = (mh8) this.b;
                byte[] bArr = (byte[]) this.c;
                String str2 = (String) this.d;
                SecureRandom secureRandom = Utilities.b;
                wh8 wh8Var2 = mh8Var.e;
                secureRandom.setSeed(wh8Var2.N.secure_random);
                TLMethod_account_updatePasswordSettings tLMethod_account_updatePasswordSettings = new TLMethod_account_updatePasswordSettings();
                TL_account.Password password = wh8Var2.N;
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    tLMethod_account_updatePasswordSettings.password = eaa.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                }
                tLMethod_account_updatePasswordSettings.new_settings = new TL_account.passwordInputSettings();
                byte[] r1 = wh8.r1();
                wh8Var2.g1 = r1;
                wh8Var2.f1 = Utilities.g(Utilities.o(32L, r1));
                TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = wh8Var2.N.new_secure_algo;
                if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                    TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                    byte[] m = Utilities.m(cn.k1(str2), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                    wh8Var2.i1 = m;
                    byte[] bArr2 = new byte[32];
                    System.arraycopy(m, 0, bArr2, 0, 32);
                    byte[] bArr3 = new byte[16];
                    System.arraycopy(wh8Var2.i1, 32, bArr3, 0, 16);
                    byte[] bArr4 = wh8Var2.g1;
                    Utilities.b(bArr4, bArr2, bArr3, 0, bArr4.length, 0, 1);
                    tLMethod_account_updatePasswordSettings.new_settings.new_secure_settings = new TLRPC.TL_secureSecretSettings();
                    TL_account.passwordInputSettings passwordinputsettings = tLMethod_account_updatePasswordSettings.new_settings;
                    TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordinputsettings.new_secure_settings;
                    tL_secureSecretSettings.secure_algo = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000;
                    tL_secureSecretSettings.secure_secret = wh8Var2.g1;
                    tL_secureSecretSettings.secure_secret_id = wh8Var2.f1;
                    passwordinputsettings.flags |= 4;
                }
                i = ((e) wh8Var2).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_updatePasswordSettings, new jh8(mh8Var, objArr == true ? 1 : 0));
                break;
            case 5:
                sh8 sh8Var = (sh8) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLMethod_account_verifyPhone tLMethod_account_verifyPhone = (TLMethod_account_verifyPhone) this.d;
                int i5 = sh8Var.P;
                wh8 wh8Var3 = sh8Var.U;
                wh8Var3.I1();
                sh8Var.N = false;
                if (tL_error2 == null) {
                    sh8Var.r();
                    sh8Var.q();
                    wh8Var3.F1.c(wh8Var3.I, (String) wh8Var3.w1.get("phone"), null, null, null, null, null, null, null, null, new mg8(wh8Var3, (byte) 6), null);
                    break;
                } else {
                    sh8Var.O = tL_error2.text;
                    if (i5 == 3) {
                        int i6 = sh8Var.Q;
                        i2 = 4;
                        if (i6 != 4) {
                        }
                        sh8Var.p();
                        if (i5 == 2) {
                            cn.C3(true);
                            j38.e().a(sh8Var, j38.p4);
                        } else if (i5 == 3) {
                            cn.B3(true);
                            j38.e().a(sh8Var, j38.q4);
                        }
                        sh8Var.M = true;
                        if (i5 != 3) {
                            i4 = ((e) wh8Var3).currentAccount;
                            el.c0(i4, tL_error2, wh8Var3, tLMethod_account_verifyPhone, new Object[0]);
                        }
                        wh8Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY") || tL_error2.text.contains("PHONE_CODE_INVALID")) {
                            i3 = 0;
                            while (true) {
                                editTextBoldCursorArr = sh8Var.d;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    editTextBoldCursorArr[0].requestFocus();
                                    break;
                                } else {
                                    editTextBoldCursorArr[i3].setText("");
                                    i3++;
                                }
                            }
                        } else if (tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                            sh8Var.c(true);
                            wh8Var3.V1(null, 0, true);
                            break;
                        }
                    } else {
                        i2 = 4;
                    }
                    if (i5 == 2) {
                        int i7 = sh8Var.Q;
                        if (i7 != i2) {
                        }
                        sh8Var.p();
                        if (i5 == 2) {
                        }
                        sh8Var.M = true;
                        if (i5 != 3) {
                        }
                        wh8Var3.Y1(true, false);
                        if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                        }
                        i3 = 0;
                        while (true) {
                            editTextBoldCursorArr = sh8Var.d;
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
                    sh8Var.M = true;
                    if (i5 != 3) {
                    }
                    wh8Var3.Y1(true, false);
                    if (!tL_error2.text.contains("PHONE_CODE_EMPTY")) {
                    }
                    i3 = 0;
                    while (true) {
                        editTextBoldCursorArr = sh8Var.d;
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
                d28 d28Var = (d28) this.d;
                pVar.getClass();
                pVar.I0 = tL_payments_validatedRequestedInfo;
                d28Var.run();
                pVar.R0(false);
                pVar.V0(true, false);
                break;
            case 7:
                ((p) this.b).H0((TLRPC.TL_error) this.c, (TLMethod) this.d);
                break;
            case 8:
                ((p) this.b).C0((TLRPC.TL_error) this.c, (TLMethod_payments_sendPaymentForm) this.d);
                break;
            case 9:
                ((p) this.b).t0((TL_account.Password) this.c, (byte[]) this.d);
                break;
            case 10:
                pm8 pm8Var = (pm8) this.b;
                pm9 pm9Var = (pm9) this.c;
                View view = (View) this.d;
                jn8 jn8Var = pm8Var.a;
                jn8Var.Y2 = true;
                in8 in8Var = jn8Var.s1;
                ImageReceiver imageReceiver2 = jn8Var.P2;
                boolean[] zArr2 = {false};
                ypb ypbVar = jn8Var.i0;
                ypbVar.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setListener(new qm(ypbVar, (byte) 2)).setDuration(150L).start();
                int M = cn.M(8.0f);
                ypb ypbVar2 = new ypb(jn8Var.getContext(), jn8Var.b1);
                jn8Var.i0 = ypbVar2;
                ypbVar2.setPadding(M, M, M, M);
                jn8Var.h0.addView(jn8Var.i0, mgf.e(40, 40, 3));
                rn rnVar2 = jn8Var.S2;
                if (rnVar2 != null) {
                    rnVar2.o(jn8Var);
                    jn8Var.S2 = null;
                }
                tn tnVar = jn8Var.Q2;
                if (tnVar != null) {
                    tnVar.d(jn8Var);
                    jn8Var.Q2 = null;
                }
                jn8Var.T2 = false;
                if (pm9Var.g != 0) {
                    jn8Var.T2 = true;
                    rn rnVar3 = new rn(2, jn8Var.g2, pm9Var.g);
                    jn8Var.S2 = rnVar3;
                    rnVar3.b(jn8Var);
                } else if (pm9Var.f != null && (tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(jn8Var.g2).r.get(pm9Var.f)) != null) {
                    jn8Var.R2.X(null, null, xz5.b(tL_availableReaction.select_animation), "60_60", null, null, null, 0L, null, null, 0);
                    TLRPC.Document document4 = tL_availableReaction.around_animation;
                    String a = lm9.a();
                    xz5 b = xz5.b(document4);
                    zArr = zArr2;
                    f = 0.0f;
                    imageReceiver2.c0(b, a, null, null, null, 0);
                    if (imageReceiver2.x() != null) {
                        imageReceiver2.x().J(0, false, true);
                    }
                    jn8Var.i0.setReaction(pm9Var);
                    if (jn8Var.h1) {
                        TL_stories.StoryItem storyItem2 = in8Var.a;
                        if (storyItem2.sent_reaction == null) {
                            if (storyItem2.views == null) {
                                storyItem2.views = new TL_stories.TL_storyViews();
                            }
                            TL_stories.StoryItem storyItem3 = in8Var.a;
                            TL_stories.StoryViews storyViews = storyItem3.views;
                            storyViews.reactions_count++;
                            sm9.b(null, storyItem3.sent_reaction, storyViews);
                            jn8Var.c1(true);
                        }
                    }
                    if (pm9Var.g != 0 && (rnVar = jn8Var.i0.f) != null) {
                        tn a2 = tn.a(rnVar, false, true);
                        jn8Var.Q2 = a2;
                        a2.f(jn8Var);
                    }
                    jn8Var.w1.i0(jn8Var.f1, in8Var.a, pm9Var);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int[] iArr2 = new int[2];
                    jn8Var.getLocationInWindow(iArr2);
                    jn8Var.a3 = iArr[0] - iArr2[0];
                    jn8Var.b3 = iArr[1] - iArr2[1];
                    jn8Var.c3 = view.getMeasuredHeight();
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    jn8Var.Z2 = f;
                    jn8Var.invalidate();
                    ypb ypbVar3 = jn8Var.i0;
                    ypbVar3.setAllowDrawReaction(false);
                    imageReceiver = ypbVar3.e;
                    if (pm9Var.g == 0 && (tL_availableReaction2 = (TLRPC.TL_availableReaction) x57.e0(hwc.w0).r.get(pm9Var.f)) != null) {
                        imageReceiver.c0(xz5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                        imageReceiver.L(0);
                    }
                    ofFloat.addUpdateListener(new im(pm8Var, ofFloat, zArr, (byte) 4));
                    ofFloat.addListener(new k8(pm8Var, zArr, ypbVar3, (byte) 10));
                    ofFloat.setDuration(220L);
                    ofFloat.start();
                    jn8Var.Q0(false);
                    break;
                }
                zArr = zArr2;
                f = 0.0f;
                jn8Var.i0.setReaction(pm9Var);
                if (jn8Var.h1) {
                }
                if (pm9Var.g != 0) {
                    tn a22 = tn.a(rnVar, false, true);
                    jn8Var.Q2 = a22;
                    a22.f(jn8Var);
                }
                jn8Var.w1.i0(jn8Var.f1, in8Var.a, pm9Var);
                int[] iArr3 = new int[2];
                view.getLocationInWindow(iArr3);
                int[] iArr22 = new int[2];
                jn8Var.getLocationInWindow(iArr22);
                jn8Var.a3 = iArr3[0] - iArr22[0];
                jn8Var.b3 = iArr3[1] - iArr22[1];
                jn8Var.c3 = view.getMeasuredHeight();
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                jn8Var.Z2 = f;
                jn8Var.invalidate();
                ypb ypbVar32 = jn8Var.i0;
                ypbVar32.setAllowDrawReaction(false);
                imageReceiver = ypbVar32.e;
                if (pm9Var.g == 0) {
                    imageReceiver.c0(xz5.b(tL_availableReaction2.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction2, 1);
                    imageReceiver.L(0);
                }
                ofFloat2.addUpdateListener(new im(pm8Var, ofFloat2, zArr, (byte) 4));
                ofFloat2.addListener(new k8(pm8Var, zArr, ypbVar32, (byte) 10));
                ofFloat2.setDuration(220L);
                ofFloat2.start();
                jn8Var.Q0(false);
                break;
            case 11:
                gpb gpbVar = (gpb) this.b;
                TL_stories.StoryItem storyItem4 = (TL_stories.StoryItem) this.c;
                kyc kycVar = (kyc) this.d;
                for (int i8 = 0; i8 < gpbVar.i.size(); i8++) {
                    fi7 fi7Var = (fi7) gpbVar.i.get(i8);
                    if (fi7Var != null && (storyItem = fi7Var.l) != null && (messageMedia = storyItem.media) != null && (document = storyItem4.media.document) != null && (document2 = messageMedia.document) != null && document2.id == document.id) {
                        kycVar.a(document2);
                        break;
                    }
                }
                kycVar.a(null);
                break;
            case 12:
                en8 en8Var = (en8) this.b;
                cb3 cb3Var = (cb3) this.c;
                TL_stories.StoryItem storyItem5 = (TL_stories.StoryItem) this.d;
                jn8 jn8Var2 = en8Var.x;
                el.P(jn8Var2.getContext(), null, cb3Var, new kl8((Object) en8Var, (Object) storyItem5, (Object) cb3Var, (byte) (c == true ? 1 : 0)));
                en8 en8Var2 = jn8Var2.X0;
                if (en8Var2 != null) {
                    en8Var2.a();
                    break;
                }
                break;
            case 13:
                rn8 rn8Var = (rn8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error3 == null) {
                    rn8Var.q1 = (TLRPC.TL_chatInviteExported) tLObject2;
                    TLRPC.ChatFull O0 = pq7.v1(rn8Var.a).O0(rn8Var.o1);
                    if (O0 != null) {
                        O0.exported_invite = rn8Var.q1;
                    }
                    rn8Var.n1.setLink(rn8Var.q1.link);
                }
                rn8Var.p1 = false;
                break;
            case 14:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                vq8 vq8Var = (vq8) this.d;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.E4.e0(bitmap);
                photoViewer.v5.setUndoCutState(true);
                photoViewer.l2(true, true);
                cn.r(vq8Var);
                cn.h3(vq8Var, 800L);
                break;
            case 15:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                zz5 zz5Var = (zz5) this.c;
                String str3 = (String) this.d;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                zz5Var.a();
                if (str3.equals(photoViewer2.E4.U)) {
                    photoViewer2.y4 = (byte) 2;
                    photoViewer2.z4 = str3;
                    break;
                }
                break;
            case 16:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                pr8 pr8Var = (pr8) this.d;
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
                    pr8Var.run();
                    break;
                }
                break;
            case 17:
                nt8 nt8Var = (nt8) this.b;
                nt8 nt8Var2 = (nt8) this.c;
                int[] iArr4 = (int[]) this.d;
                PhotoViewer photoViewer4 = nt8Var.d;
                if (photoViewer4.H != null && nt8Var2 == photoViewer4.H8) {
                    photoViewer4.H8 = null;
                    photoViewer4.A8 = iArr4[5];
                    photoViewer4.s8 = iArr4[4];
                    photoViewer4.t8 = iArr4[7];
                    float f2 = photoViewer4.q8 / 8;
                    PhotoViewer photoViewer5 = nt8Var.d;
                    photoViewer4.B8 = (long) ((f2 * photoViewer5.s8) / 1000.0f);
                    boolean z = photoViewer5.u8;
                    PhotoViewer photoViewer6 = nt8Var.d;
                    if (z) {
                        photoViewer6.l8 = iArr4[8];
                        photoViewer6.T2();
                        if (nt8Var.d.i8 > nt8Var.d.j8 - 1) {
                            PhotoViewer photoViewer7 = nt8Var.d;
                            photoViewer7.i8 = photoViewer7.j8 - 1;
                        }
                        PhotoViewer photoViewer8 = nt8Var.d;
                        if (!photoViewer8.L4) {
                            h0d h0dVar = photoViewer8.n1;
                            boolean z2 = photoViewer8.j8 > 1;
                            PhotoViewer photoViewer9 = nt8Var.d;
                            h0dVar.a(Math.min(photoViewer9.o8, nt8Var.d.p8), z2, photoViewer9.r);
                        }
                        if (g41.a) {
                            StringBuilder sb = new StringBuilder("compressionsCount = ");
                            sb.append(nt8Var.d.j8);
                            sb.append(" w = ");
                            sb.append(nt8Var.d.m8);
                            sb.append(" h = ");
                            sb.append(nt8Var.d.n8);
                            sb.append(" r = ");
                            y50.q(nt8Var.d.l8, sb);
                        }
                        nt8Var.d.Y7.invalidate();
                    } else {
                        if (!photoViewer6.L4) {
                            photoViewer6.n1.a(Math.min(photoViewer6.o8, nt8Var.d.p8), false, photoViewer6.r);
                        }
                        nt8Var.d.j8 = 0;
                    }
                    nt8Var.d.Q2();
                    nt8Var.d.K2();
                    break;
                }
                break;
            case 18:
                rw rwVar = (rw) this.b;
                String str4 = (String) this.d;
                WebResourceRequest webResourceRequest = (WebResourceRequest) this.c;
                lt8 lt8Var = (lt8) rwVar.b;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str4).openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    for (Map.Entry<String, String> entry : webResourceRequest.getRequestHeaders().entrySet()) {
                        httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                    }
                    httpURLConnection.setDoOutput(true);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(new JSONObject().put("context", new JSONObject().put("client", new JSONObject().put("userAgent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/105.0.0.0 Safari/537.36,gzip(gfe)").put("clientName", "WEB").put("clientVersion", webResourceRequest.getRequestHeaders().get("X-Youtube-Client-Version")).put("osName", "Windows").put("osVersion", "10.0").put("originalUrl", "https://www.youtube.com/watch?v=" + lt8Var.x).put("platform", "DESKTOP"))).put("videoId", lt8Var.x).toString().getBytes("UTF-8"));
                    outputStream.close();
                    InputStream inputStream = httpURLConnection.getResponseCode() == 200 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                    byte[] bArr5 = new byte[10240];
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        int read = inputStream.read(bArr5);
                        if (read == -1) {
                            byteArrayOutputStream.close();
                            inputStream.close();
                            JSONObject optJSONObject2 = new JSONObject(byteArrayOutputStream.toString("UTF-8")).optJSONObject("storyboards");
                            if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("playerStoryboardSpecRenderer")) != null && (optString = optJSONObject.optString("spec")) != null) {
                                if (lt8Var.L == 0) {
                                    lt8Var.s = optString;
                                    break;
                                } else {
                                    lt8Var.g(optString);
                                    break;
                                }
                            }
                        } else {
                            byteArrayOutputStream.write(bArr5, 0, read);
                        }
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
                break;
            case 19:
                vw8 vw8Var = (vw8) this.b;
                h3d h3dVar = (h3d) this.c;
                v0d v0dVar = (v0d) this.d;
                ix4 ix4Var = vw8Var.c;
                ix4Var.getClass();
                h3dVar.l0(new j3d(v0dVar, ix4Var));
                break;
            case 20:
                kz8 kz8Var = (kz8) this.b;
                yx1 yx1Var = (yx1) this.c;
                TLRPC.PollAnswer pollAnswer = (TLRPC.PollAnswer) this.d;
                fi7 fi7Var2 = kz8Var.L;
                byte[] bArr6 = pollAnswer.option;
                if (fi7Var2 != null && (message = fi7Var2.k) != null && (message.media instanceof TLRPC.TL_messageMediaPoll)) {
                    fi7.E0(message);
                    nx1Var = new nx1();
                    nx1Var.a = fi7Var2;
                    nx1Var.b = -1;
                    nx1Var.c = -1;
                    nx1Var.h = true;
                    nx1Var.e = bArr6;
                    nx1Var.f();
                }
                yx1Var.pc(fi7Var2, nx1Var);
                kz8Var.b(false);
                break;
            case 21:
                wz8 wz8Var = (wz8) this.b;
                vz8 vz8Var = (vz8) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                if (wz8Var.isShowing()) {
                    wz8Var.t1.remove(vz8Var);
                    if (tLObject3 != null) {
                        TLRPC.TL_messages_votesList tL_messages_votesList = (TLRPC.TL_messages_votesList) tLObject3;
                        pq7.v1(wz8Var.a).o4(tL_messages_votesList.users, false);
                        vz8Var.b.addAll(tL_messages_votesList.votes);
                        vz8Var.c = tL_messages_votesList.next_offset;
                        wz8Var.z0(null);
                        wz8Var.l1.X(true);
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
                    d61.e0(tL_error4);
                    break;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolTrue)) {
                    xyb.v(null, 2131743325, d61.b0(premiumPreviewFragment), null);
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
                        if (hh2.T(profileActivity.I2)) {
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
                            tL_chatParticipant.inviter_id = hwc.h(profileActivity.getAccountInstance().a).n;
                            profileActivity.y2.participants.participants.add(tL_chatParticipant);
                        }
                        profileActivity.y2.participants_count++;
                        profileActivity.getMessagesController().n4(user, false, false);
                    }
                }
                profileActivity.w4(true, false);
                break;
            case 24:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str5 = (String) this.d;
                String str6 = (String) this.c;
                RectF rectF2 = ProfileActivity.o7;
                if (cn.g(str5)) {
                    d61.b0(profileActivity2).i(str6).j();
                    break;
                }
                break;
            case 25:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                qt1 qt1Var = (qt1) this.c;
                yx1 yx1Var2 = (yx1) this.d;
                RectF rectF3 = ProfileActivity.o7;
                ac2 ac2Var = qt1Var.e;
                ViewGroup viewGroup = (ViewGroup) yx1Var2.fragmentView;
                RectF rectF4 = c6d.h;
                c6d.c(ac2Var, viewGroup, rectF4);
                profileActivity3.y6 = rectF4.left;
                profileActivity3.j2();
                break;
            case 26:
                d61.D((aj1) this.b, (TLRPC.User) this.c, ((TLRPC.Chat) this.d).title).j();
                break;
            case 27:
                dza dzaVar = (dza) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                e eVar = (e) this.d;
                dzaVar.M = -1;
                if (tL_error5 != null) {
                    d61.b0(eVar).g0(tL_error5, false);
                    break;
                }
                break;
            case 28:
                ob9 ob9Var = (ob9) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                w85 w85Var = (w85) this.d;
                if (!ob9Var.d && savedStarGift.pinned_to_top && !savedStarGift.unsaved) {
                    w85Var.d(false, true);
                    ob9Var.e.r(savedStarGift, false, false);
                }
                savedStarGift.unsaved = !savedStarGift.unsaved;
                w85Var.i(savedStarGift, true, ob9Var.d);
                ob9Var.a.e.n(savedStarGift, savedStarGift.unsaved);
                TLMethod_payments_saveStarGift tLMethod_payments_saveStarGift = new TLMethod_payments_saveStarGift();
                tLMethod_payments_saveStarGift.stargift = ob9Var.e.h(savedStarGift);
                tLMethod_payments_saveStarGift.unsave = savedStarGift.unsaved;
                ConnectionsManager.getInstance(ob9Var.b).sendRequest(tLMethod_payments_saveStarGift, null);
                break;
            default:
                ob9 ob9Var2 = (ob9) this.b;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.c;
                g76 g76Var = (g76) this.d;
                dza dzaVar2 = ob9Var2.a;
                dzaVar2.e.k(ob9Var2.e.d, savedStarGift2);
                g76Var.v();
                dzaVar2.r();
                TL_stars.TL_starGiftCollection c2 = dzaVar2.e.c(ob9Var2.e.d);
                if (c2 != null) {
                    d61.b0(dzaVar2.a).R(savedStarGift2.gift.getDocument(), cn.W2(xo6.a0(null, null, 2131749915, meb.s1(savedStarGift2.gift), c2.title))).j();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ r98(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }

    public /* synthetic */ r98(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
